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

    private static final HashMap<String, Integer> winConditions = new HashMap<>() {
        {
            put("visitors", 80);
            put("herbivores", 20);
            put("carnivores", 20);
            put("money", 50000);
        }
    };
    private static final HashMap<Difficulty, Integer> difficultyWinTimes = new HashMap<>() {
        {
            put(Difficulty.EASY, 3);
            put(Difficulty.MEDIUM, 6);
            put(Difficulty.HARD, 12);
            put(null, 0);
        }
    };

    // endregion

    // Constructor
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

    public static void createInstance(String gameName, Difficulty difficulty, long seed) {
        instance = new Engine(seed);
        instance.DIFFICULTY = difficulty;
        instance.gameName = gameName;
        instance.money = new Money(12500 - 1250 * difficulty.getModifier());
    }

    public static Engine getInstance() {
        if (instance == null)
            throw new IllegalStateException("Engine has not been created");
        return instance;
    }

    public static void setDeserializedInstance(Engine instance) {
        Engine.instance = instance;
    }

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

    public static ArrayList<ArrayList<Point>> checkForValidPaths(Tile startpos) {
        ArrayList<ArrayList<Point>> validPaths = new ArrayList<>();
        boolean[][] visited = new boolean[MAP_WIDTH][MAP_HEIGHT];

        ArrayList<ArrayList<Tile>> map = getInstance().getMap().getTiles();
        ArrayList<Point> currentPath = new ArrayList<>();
        dfs(map, startpos.getPosX(), startpos.getPosY(), visited, currentPath, validPaths);
        return validPaths;
    }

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

    public void buyJeep() {
        if (money.moreThanOrEqual(250) && jeepAmount < 15) {
            money.changeMoney(-250);
            jeepAmount++;
        }
    }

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

    public void despawn(EntityLogic entity) {
        GameMenuController.getInstance().getEntityPane().getChildren().remove(entity.getView());
    }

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
