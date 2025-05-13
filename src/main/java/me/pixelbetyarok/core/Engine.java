package me.pixelbetyarok.core;

import me.pixelbetyarok.entities.*;
import me.pixelbetyarok.entities.animal.*;
import me.pixelbetyarok.ui.CursorOption;
import me.pixelbetyarok.ui.GameMenuController;
import me.pixelbetyarok.world.Map;
import me.pixelbetyarok.world.Nature;
import me.pixelbetyarok.world.Point;
import me.pixelbetyarok.world.Tile;
import java.util.HashMap;

import java.io.Serial;
import java.io.Serializable;
import java.util.*;

/**
 * The core engine of the safari park simulation game.
 * This singleton class manages the entire game state including map, entities, time progression,
 * visitor satisfaction, game rules, and win/lose conditions.
 * <p>
 * The Engine is responsible for:
 * <ul>
 *   <li>Managing all game entities (animals, rangers, poachers, tourists, jeeps)</li>
 *   <li>Handling game time progression and associated events</li>
 *   <li>Processing player actions like buying land, animals, or infrastructure</li>
 *   <li>Tracking game objectives and determining win/lose conditions</li>
 *   <li>Calculating and updating visitor satisfaction</li>
 *   <li>Managing the park's financial resources</li>
 * </ul>
 * </p>
 */
public class Engine implements Serializable {

    // region fields
    @Serial
    private static final long serialVersionUID = 1L;
    public static final int WIDTH = 1280;
    public static final int HEIGHT = 720;
    public static final int MAP_WIDTH = 32;
    public static final int MAP_HEIGHT = 18;
    public static final int MINIMAP_WIDTH = 356;
    public static final int MINIMAP_HEIGHT = 202;
    // region fields
    private String gameName;
    private int entranceFee;
    private double time;
    private int visitors;
    private ArrayList<Ranger> rangers;
    private ArrayList<Poacher> poachers;
    private ArrayList<Jeep> jeeps;
    private LinkedList<Tourist> tourists;
    private ArrayList<Group> groups;
    private HashSet<Group> removedGroups;
    private HashSet<Animal> removedAnimals;
    private HashSet<Ranger> removedRangers;
    private Integer timeWin;
    private GameSpeed speed;
    private Map map;
    private Difficulty DIFFICULTY;
    private Money money;
    private long seed;
    private Tile entrance;
    private Tile exit;
    private boolean hasValidPaths;
    private double satisfaction;
    private LinkedList<Integer> lastFifty;
    private ArrayList<ArrayList<Point>> validPaths;
    private int jeepAmount;

    private int winningMonths = 0;
    private boolean winLevelsKeptIndex = true;
    private int herbivores = 0;
    private int carnivores = 0;
    private boolean herbivoresChanged = false;
    private boolean carnivoresChanged = false;
    private boolean moneychanged = false;
    private GameResult gameResult;

    /** Win conditions for different game aspects */
    private static final HashMap<String, Integer> winConditions = new HashMap<>() {
        {
            put("visitors", 80);
            put("herbivores", 20);
            put("carnivores", 20);
            put("money", 50000);
        }
    };
    
    /** Required months to maintain win conditions based on difficulty */
    private static final HashMap<Difficulty, Integer> difficultyWinTimes = new HashMap<>() {
        {
            put(Difficulty.EASY, 3);
            put(Difficulty.MEDIUM, 6);
            put(Difficulty.HARD, 12);
            put(null, 0);
        }
    };

    // endregion

    /**
     * Private constructor for the Engine singleton.
     * Initializes the game world with the given random seed.
     * 
     * @param seed The random seed used for map generation and RNG
     */
    private Engine(long seed) {
        this.seed = seed;
        map = MapGenerator.generateMap(seed, MAP_WIDTH, MAP_HEIGHT);
        this.DIFFICULTY = null;
        rangers = new ArrayList<>();
        poachers = new ArrayList<>();
        groups = new ArrayList<>();
        jeeps = new ArrayList<>();
        validPaths = new ArrayList<>();
        tourists = new LinkedList<>();
        removedAnimals = new HashSet<>();
        removedRangers = new HashSet<>();
        removedGroups = new HashSet<>();
        speed = GameSpeed.HOUR;
        satisfaction = 0.5;
        lastFifty = new LinkedList<>();
        for (int i = 0; i < 50; i++) {
            lastFifty.add(50);
        }
        entranceFee = 50;
        entrance = map.getEntrance();
        exit = map.getExit();
        jeepAmount = 0;
    }

    private static Engine instance;

    /**
     * Creates the Engine singleton instance with specified parameters.
     * This must be called before getInstance() to initialize the game.
     * 
     * @param gameName The name of the game/save
     * @param difficulty The difficulty level for the game
     * @param seed The random seed for map generation and RNG
     */
    public static void createInstance(String gameName, Difficulty difficulty, long seed) {
        instance = new Engine(seed);
        instance.DIFFICULTY = difficulty;
        instance.gameName = gameName;
        instance.money = new Money(12500 - 1250 * difficulty.getModifier());
    }

    /**
     * Gets the singleton instance of the Engine.
     * 
     * @return The Engine instance
     * @throws IllegalStateException if the engine hasn't been created yet
     */
    public static Engine getInstance() {
        if (instance == null)
            throw new IllegalStateException("Engine has not been created");
        return instance;
    }

    /**
     * Sets the engine instance after deserialization.
     * Used when loading a saved game.
     * 
     * @param instance The deserialized Engine instance
     */
    public static void setDeserializedInstance(Engine instance) {
        Engine.instance = instance;
    }

    /**
     * Initializes the views of all entities after deserialization.
     * This must be called after loading a saved game to recreate
     * the visual components of all game elements.
     */
    public void initViewAfterDeserialization() {
        for (ArrayList<Tile> row : map.getTiles()) {
            for (Tile tile : row) {
                tile.updateView("");
            }
        }
        for (Group group : groups) {
            for (Animal animal : group.getAnimals()) {
                animal.createView();
                GameMenuController.getInstance().getEntityPane().getChildren().add(animal.getView());
            }
        }
        for (Poacher poacher : poachers) {
            poacher.createView();
            GameMenuController.getInstance().getEntityPane().getChildren().add(poacher.getView());
        }
        for (Ranger ranger : rangers) {
            ranger.createView();
            GameMenuController.getInstance().getEntityPane().getChildren().add(ranger.getView());
        }
        for (Jeep jeep : jeeps) {
            jeep.createView();
            GameMenuController.getInstance().getEntityPane().getChildren().add(jeep.getView());
        }
    }

    /**
     * Changes the nature type of a tile and updates the player's money accordingly.
     * This method is called when the player places grass, bushes, trees, water, or roads.
     * After placement, it also checks if valid paths still exist from entrance to exit.
     *
     * @param tile The tile to modify
     * @param nature The new nature type to place on the tile
     */
    public void buyLand(Tile tile, Nature nature) {
        if (tile.getNature() != nature && tile != entrance && tile != exit) {
            switch (nature) {
                case Nature.GRASS -> {
                    if (money.moreThanOrEqual(300)) {
                        tile.setNature(Nature.GRASS);
                        money.changeMoney(-300);
                    }
                }
                case Nature.BUSH -> {
                    if (money.moreThanOrEqual(450)) {
                        tile.setNature(Nature.BUSH);
                        money.changeMoney(-450);
                    }
                }
                case Nature.TREE -> {
                    if (money.moreThanOrEqual(600)) {
                        tile.setNature(Nature.TREE);
                        money.changeMoney(-600);
                    }
                }
                case Nature.ROAD -> {
                    if (money.moreThanOrEqual(100)) {
                        tile.setNature(Nature.ROAD);
                        money.changeMoney(-100);
                    }
                }
                case Nature.WATER -> {
                    if (money.moreThanOrEqual(500)) {
                        tile.setNature(Nature.WATER);
                        money.changeMoney(-500);
                    }
                }
                case Nature.EMPTY -> tile.setNature(Nature.EMPTY);
            }

        }
        validPaths = checkForValidPaths(entrance);
        getInstance().hasValidPaths = !getInstance().getValidPaths().isEmpty();
        if (!hasValidPaths) {
            for (Jeep jeep : jeeps) {
                jeep.handleSatisfactions();

                despawn(jeep);
            }
            jeeps = new ArrayList<>();
        }
    }

    /**
     * Finds all valid paths from the entrance to the exit using depth-first search.
     * A valid path consists of connected road tiles from entrance to exit.
     *
     * @param startpos The starting tile (typically the entrance)
     * @return A list of valid paths, where each path is a list of points
     */
    public static ArrayList<ArrayList<Point>> checkForValidPaths(Tile startpos) {
        ArrayList<ArrayList<Point>> validPaths = new ArrayList<>();
        boolean[][] visited = new boolean[MAP_WIDTH][MAP_HEIGHT];

        ArrayList<ArrayList<Tile>> map = getInstance().getMap().getTiles();
        ArrayList<Point> currentPath = new ArrayList<>();
        dfs(map, startpos.getPosX(), startpos.getPosY(), visited, currentPath, validPaths);
        return validPaths;
    }

    /**
     * Recursive helper method for depth-first search to find valid paths.
     * 
     * @param map The game map
     * @param x The current x-coordinate
     * @param y The current y-coordinate
     * @param visited Tracks which tiles have been visited
     * @param currentPath The current path being built
     * @param validPaths Collection of all valid paths found
     */
    private static void dfs(ArrayList<ArrayList<Tile>> map, int x, int y, boolean[][] visited,
            ArrayList<Point> currentPath, ArrayList<ArrayList<Point>> validPaths) {
        // Corrected boundary checks to use map dimensions
        if (y < 0 || y >= map.size() || x < 0 || x >= map.get(y).size() || visited[x][y]
                || map.get(y).get(x).getNature() != Nature.ROAD) {
            return;
        }
        currentPath.add(new Point(x, y));
        visited[x][y] = true;

        if (x == Engine.getInstance().getMap().getExit().getPosX()
                && y == Engine.getInstance().getMap().getExit().getPosY()) {
            validPaths.add(new ArrayList<>(currentPath));
        } else {
            dfs(map, x + 1, y, visited, currentPath, validPaths);
            dfs(map, x - 1, y, visited, currentPath, validPaths);
            dfs(map, x, y - 1, visited, currentPath, validPaths);
            dfs(map, x, y + 1, visited, currentPath, validPaths);
        }

        currentPath.removeLast();
        visited[x][y] = false;

    }

    // region functions
    /**
     * Checks if the game has ended and determines the result.
     * The game ends with a loss if the player runs out of money or animals,
     * or with a win if the winning conditions have been maintained for the required time.
     *
     * @param difficulty The current game difficulty
     * @return The game result (WIN, LOSE, or null if the game hasn't ended)
     */
    public GameResult gameOverCondition(Difficulty difficulty) {
        if (gameResult != null)
            return gameResult;
        if ((money.getMoney() <= 0 || (herbivores == 0 && carnivores == 0))
                && herbivoresChanged && carnivoresChanged && moneychanged) {
            gameResult = GameResult.LOSE;
        } else if (winningMonths >= difficultyWinTimes.get(difficulty)) {
            gameResult = GameResult.WIN;
        }
        return gameResult;
    }

    /**
     * Tracks the number of consecutive months that winning conditions have been maintained.
     * This method checks if all conditions (minimum money, visitors, herbivores, and carnivores)
     * have been met and increments the win counter if they have. If any condition is not met,
     * the counter resets to zero.
     *
     * @param herbivores Current herbivore count
     * @param carnivores Current carnivore count
     * @param oldCalendar The calendar before the time update
     * @param newCalendar The calendar after the time update
     */
    public void winningMonthCounter(int herbivores, int carnivores, GregorianCalendar oldCalendar,
            GregorianCalendar newCalendar) {
        winLevelsKeptIndex = winLevelsKeptIndex && money.getMoney() >= winConditions.get("money") &&
                visitors >= winConditions.get("visitors") && herbivores >= winConditions.get("herbivores") &&
                carnivores >= winConditions.get("carnivores");
        if (oldCalendar.get(Calendar.DAY_OF_YEAR) != newCalendar.get(Calendar.DAY_OF_YEAR)) {
            if (winLevelsKeptIndex) {
                winningMonths++;
            } else {
                winningMonths = 0;
                winLevelsKeptIndex = true;
            }
        }
    }

    /**
     * Counts the number of animals of a specific type in the park.
     *
     * @param animalType The class of animal to count
     * @return The number of animals of that type
     */
    public int animalTypeCount(Class<? extends Animal> animalType) {
        int count = 0;
        for (Group group : groups) {
            if (group.getAnimalType().equals(animalType)) {
                count += group.getAnimals().size();
            }
        }
        return count;
    }

    // endregion

    // region Getters and Setters
    public ArrayList<Poacher> getPoachers() {
        return poachers;
    }

    public void addPoacher(Poacher poacher) {
        poachers.add(poacher);
    }

    public boolean removePoacher(Poacher poacher) {
        return poachers.remove(poacher);
    }

    public ArrayList<Ranger> getRangers() {
        return rangers;
    }

    public void addRanger(Ranger ranger) {
        rangers.add(ranger);
    }

    public boolean removeRanger(Ranger ranger) {
        return rangers.remove(ranger);
    }

    public String getGameName() {
        return gameName;
    }

    public Money getMoney() {
        return money;
    }

    // gameover/win screenre ha ki akarjuk irni?
    public double getTime() {
        return time;
    }

    public int getVisitors() {
        return visitors;
    }

    public void addVisitor() {
        this.visitors++;
    }

    public void removeVisitor() {
        this.visitors--;
    }

    public Difficulty getDifficulty() {
        return DIFFICULTY;
    }

    public void setSpeed(GameSpeed speed) {
        this.speed = speed;
    }

    public Map getMap() {
        return map;
    }

    public GameSpeed getGameSpeed() {
        return speed;
    }

    public long getSeed() {
        return seed;
    }

    /**
     * The main game update method. Called on each game tick.
     * Updates time, processes scheduled events, updates entities,
     * and checks win/lose conditions.
     * <p>
     * This method handles various time-based events:
     * <ul>
     *   <li>Daily: Animal needs check, tourist transportation</li>
     *   <li>Weekly: Potential new tourist arrivals</li>
     *   <li>Monthly: Ranger salary payments, potential poacher spawning</li>
     *   <li>Yearly: Animal aging</li>
     * </ul>
     * It also updates all entity logic, processes removal lists, updates UI elements,
     * and tracks win condition progress.
     * </p>
     * 
     * @param tpf Time per frame in seconds
     */
    public void onUpdate(double tpf) {
        if (speed == GameSpeed.PAUSE)
            return;
        double newTime = time + tpf * speed.getModifier();
        Date oldDate = new Date((long) (time * 24 * 60 * 60 * 1000));
        Date newDate = new Date((long) (newTime * 24 * 60 * 60 * 1000));
        GregorianCalendar oldCalendar = new GregorianCalendar();
        oldCalendar.setTime(oldDate);
        GregorianCalendar newCalendar = new GregorianCalendar();
        newCalendar.setTime(newDate);

        if (oldCalendar.get(Calendar.DAY_OF_YEAR) != newCalendar.get(Calendar.DAY_OF_YEAR)) {
            for (Group group : groups) {
                for (Animal animal : group.getAnimals()) {
                    if (animal.handleNeeds())
                        continue;
                    animal.die();
                }
            }
            if (hasValidPaths && !tourists.isEmpty()) {
                if (jeepAmount > jeeps.size()) {
                    spawn("jeep", entrance.getPosX(), entrance.getPosY());
                    Jeep jeep = jeeps.getLast();
                    for (int i = 0; i < 4 && !tourists.isEmpty(); i++) {
                        jeep.addPassenger(tourists.poll());
                    }
                }
            }
        }
        if (oldCalendar.get(Calendar.WEEK_OF_YEAR) != newCalendar.get(Calendar.WEEK_OF_YEAR)) {
            if (jeepAmount > 0 && Math.random() > (1 - satisfaction) * entranceFee / 100.) {
                tourists.add(new Tourist(entranceFee));
            }
        }
        if (oldCalendar.get(Calendar.MONTH) != newCalendar.get(Calendar.MONTH)) {
            int salary = Ranger.getSalary();
            for (Ranger ranger : rangers) {
                if (!getMoney().moreThanOrEqual(salary)) {
                    removedRangers.add(ranger);
                } else {
                    getMoney().changeMoney(-salary);
                }
            }
            if (Math.random() > 0.95)
                spawn("poacher", 0, 0); // 5% chance for Poacher spawning each month.
        }
        if (oldCalendar.get(Calendar.YEAR) != newCalendar.get(Calendar.YEAR)) {
            for (Group group : groups) {
                for (Animal animal : group.getAnimals()) {
                    if (animal.increaseAge())
                        continue;
                    animal.die();
                }

            }
        }
        HashSet<Jeep> arrivedJeeps = new HashSet<>();
        for (Jeep jeep : jeeps) {
            if (jeep.onUpdate(tpf) && hasValidPaths) {
                arrivedJeeps.add(jeep);
            }
        }
        ;
        for (Jeep jeep : arrivedJeeps) {
            jeeps.remove(jeep);
            jeep.handleSatisfactions();
            despawn(jeep);
        }
        for (Group group : new ArrayList<>(groups))
            group.onUpdate(tpf);
        for (Poacher poacher : new ArrayList<>(poachers))
            poacher.onUpdate(tpf);
        for (Ranger ranger : new ArrayList<>(rangers))
            ranger.onUpdate(tpf);

        for (Animal animal : removedAnimals) {
            animal.getGroup().removeAnimal(animal);
            despawn(animal);
        }
        for (Ranger ranger : removedRangers) {
            rangers.remove(ranger);
            despawn(ranger);
        }
        groups.removeAll(removedGroups);
        removedAnimals.clear();
        removedRangers.clear();
        removedGroups.clear();
        time = newTime;
        GameMenuController.getInstance().updateTime(newCalendar);
        GameMenuController.getInstance().updateObjectives(herbivores, carnivores, winningMonths);
        carnivores = animalTypeCount(Lion.class) + animalTypeCount(Gepard.class) + animalTypeCount(Hyena.class);
        herbivores = animalTypeCount(Zebra.class) + animalTypeCount(Elephant.class) + animalTypeCount(Giraffe.class);

        carnivoresChanged = carnivores > 0 || carnivoresChanged;
        herbivoresChanged = herbivores > 0 || herbivoresChanged;
        moneychanged = moneychanged || money.getMoney() != 0;

        winningMonthCounter(herbivores, carnivores, oldCalendar, newCalendar);

        // Handle null result from gameOverCondition
        GameResult currentResult = gameOverCondition(DIFFICULTY);
        if (currentResult != null) {
            switch (currentResult) {
                case WIN:
                    // GameMenuController.getInstance().showWinScreen();
                    break;
                case LOSE:
                    // GameMenuController.getInstance().showLoseScreen();
                    break;
            }
        }
    }

    public void addToRemovedAnimals(Animal animal) {
        removedAnimals.add(animal);
    }

    /**
     * Purchases a new jeep for the safari park.
     * Jeeps allow tourists to explore the park and view animals.
     */
    public void buyJeep() {
        if (money.moreThanOrEqual(250) && jeepAmount < 15) {
            money.changeMoney(-250);
            jeepAmount++;
        }
    }

    /**
     * Spawns a new entity at the specified coordinates.
     * This method creates a new entity of the specified type, adds it to the
     * appropriate collection (groups, rangers, poachers, or jeeps), and adds its
     * visual representation to the game UI.
     * 
     * @param entityName The type of entity to spawn ("elephant", "lion", "zebra", "giraffe", 
     *                   "gepard", "hyena", "jeep", "ranger", or "poacher")
     * @param coordX The x-coordinate for spawning
     * @param coordY The y-coordinate for spawning
     * @return The spawned entity
     * @throws IllegalArgumentException if the entity name is unknown
     */
    public EntityLogic spawn(String entityName, int coordX, int coordY) {
        Point spawnPosition = new Point(coordX, coordY);
        EntityLogic spawnedEntity = null;
        switch (entityName) {
            case "elephant":
                spawnedEntity = new Elephant(spawnPosition);
                break;
            case "lion":
                spawnedEntity = new Lion(spawnPosition);
                break;
            case "gepard":
                spawnedEntity = new Gepard(spawnPosition);
                break;
            case "zebra":
                spawnedEntity = new Zebra(spawnPosition);
                break;
            case "giraffe":
                spawnedEntity = new Giraffe(spawnPosition);
                break;
            case "hyena":
                spawnedEntity = new Hyena(spawnPosition);
                break;
            case "jeep":
                spawnedEntity = new Jeep(spawnPosition);
                break;
            case "ranger":
                spawnedEntity = new Ranger(spawnPosition);
                break;
            case "poacher":
                spawnedEntity = new Poacher(spawnPosition);
                break;
            default:
                throw new IllegalArgumentException("Unknown entity name: " + entityName);
        }
        switch (spawnedEntity) {
            case Animal animal -> groups.add(animal.getGroup());
            case Ranger ranger -> rangers.add(ranger);
            case Poacher poacher -> poachers.add(poacher);
            case Jeep jeep -> jeeps.add(jeep);
            default -> {
            }
        }
        GameMenuController.getInstance().getEntityPane().getChildren().add(spawnedEntity.getView());
        return spawnedEntity;
    }

    /**
     * Removes an entity from the game and its visual representation.
     * 
     * @param entity The entity to despawn
     */
    public void despawn(EntityLogic entity) {
        GameMenuController.getInstance().getEntityPane().getChildren().remove(entity.getView());
    }

    /**
     * Purchases and places an entity on the specified tile.
     * This method handles the purchase of animals and rangers based on the cursor option.
     * It checks if the player has enough money, deducts the cost, and spawns the entity.
     * 
     * <p>
     * Supported entity types and costs:
     * <ul>
     *   <li>Lion - 150 money</li>
     *   <li>Hyena - 125 money</li>
     *   <li>Gepard - 100 money</li>
     *   <li>Elephant - 150 money</li>
     *   <li>Giraffe - 125 money</li>
     *   <li>Zebra - 100 money</li>
     *   <li>Ranger - 250 money</li>
     * </ul>
     * </p>
     * 
     * @param tile The tile where the entity should be placed
     * @param cursorBehaviour The type of entity to place (from CursorOption)
     */
    public void buyEntity(Tile tile, CursorOption cursorBehaviour) {
        int cost = 0;
        String entityName = "";
        int coordX = tile.getPosX();
        int coordY = tile.getPosY();
        switch (cursorBehaviour) {
            case LION -> {
                cost = 150;
                entityName = "lion";
            }
            case HYENA -> {
                cost = 125;
                entityName = "hyena";
            }
            case GEPARD -> {
                cost = 100;
                entityName = "gepard";
            }
            case ELEPHANT -> {
                cost = 150;
                entityName = "elephant";
            }
            case GIRAFFE -> {
                cost = 125;
                entityName = "giraffe";
            }
            case ZEBRA -> {
                cost = 100;
                entityName = "zebra";
            }
            case RANGER -> {
                cost = 250;
                entityName = "ranger";
            }
            default -> {
                // Handle other cases, e.g., do nothing or throw an exception
                // For now, do nothing to satisfy compiler for exhaustive switch
                return; // Or set entityName to something that spawn handles gracefully or throws
            }
        }
        if (money.moreThanOrEqual(cost)) {
            spawn(entityName, coordX, coordY);
            money.changeMoney(-cost);
        }
    }

    public void sellEntity(CursorOption cursorBehaviour) {

    }

    public ArrayList<ArrayList<Point>> getValidPaths() {
        return validPaths;
    }

    public void setEntranceFee(int value) {
        entranceFee = value;
    }

    public void removeJeep(Jeep jeep) {
        jeeps.remove(jeep);
        despawn(jeep);
    }

    public void addToRemovedGroups(Group group) {
        removedGroups.add(group);
    }

    public void addToSatisfaction(int sat) {
        lastFifty.poll();
        lastFifty.add(sat); // Changed from push(sat) to add(sat) for correct sliding window
        satisfaction = lastFifty.stream().mapToDouble(n -> n / 100.).sum();
        satisfaction /= 50.;
        GameMenuController.getInstance().updateSatisfaction(satisfaction);
    }

}
