package me.pixelbetyarok.core;

import me.pixelbetyarok.entities.animal.Animal;
import me.pixelbetyarok.entities.animal.Group;
import me.pixelbetyarok.ui.CursorOption;
import me.pixelbetyarok.ui.GameMenuController;
import com.almasb.fxgl.entity.Entity;
import me.pixelbetyarok.entities.factory.GameEntityComponent;
import me.pixelbetyarok.world.Map;
import me.pixelbetyarok.world.Nature;
import me.pixelbetyarok.world.Point;
import me.pixelbetyarok.world.Tile;
import com.almasb.fxgl.dsl.FXGL;
import java.util.*;
import static com.almasb.fxgl.dsl.FXGLForKtKt.spawn;

public class Engine {

    // region fields
    public static final int WIDTH = 1280;
    public static final int HEIGHT = 720;
    public static final int MAP_WIDTH = 32;
    public static final int MAP_HEIGHT = 18;
    public static final int MINIMAP_WIDTH = 356;
    public static final int MINIMAP_HEIGHT = 202;
    // region fields
    private String gameName;
    private int entranceFee; // TODO: implement entrance fee
    private double time;
    private int visitors;
    private ArrayList<Entity> herbivores;
    private ArrayList<Entity> carnivores;
    private ArrayList<Entity> rangers;
    private ArrayList<Entity> poachers;
    private ArrayList<Group> groups;
    private Integer timeWin;
    private GameSpeed speed;
    private Map map;
    private Difficulty DIFFICULTY;
    private Money money;
    private long seed;
    private boolean hasValidPaths;
    private ArrayList<ArrayList<Point>> validPaths;
    private int jeepAmount;

    //For further Money update, use:
        /*
        Engine.getInstance().getMoney().changeMoney(100);
        GameMenuController.instance.updateMoneyDisplay();
         */

    // endregion

    // Constructor
    private Engine(long seed) {
        this.seed = seed;
        map = MapGenerator.generateMap(seed, MAP_WIDTH, MAP_HEIGHT);
        this.DIFFICULTY = null;
        money = new Money(9876);
        huerbivores = new ArrayList<>();
        carnivores = new ArrayList<>();
        rangers = new ArrayList<>();
        poachers = new ArrayList<>();
        groups = new ArrayList<>();
        validPaths = new ArrayList<>();
        speed = GameSpeed.HOUR;
        jeepAmount = 0;
    }

    private static Engine instance;
    public static void createInstance(String gameName,Difficulty difficulty, long seed) {
        instance = new Engine(seed);
        instance.DIFFICULTY = difficulty;
        instance.gameName = gameName;
    }
    public static Engine getInstance() {
        if(instance == null)
            throw new IllegalStateException("Engine has not been created");
        return instance;
    }
    public static void setInstance(Engine instance) {
        Engine.instance = instance;
    }

    public void buyLand(Tile tile, Nature nature) {
        if(tile.getNature() != nature && tile != map.getEntrance() && tile != map.getExit()) {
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
        validPaths = checkForValidPaths(getMap().getEntrance());
    }

    public static ArrayList<ArrayList<Point>> checkForValidPaths(Tile startpos)
    {
        ArrayList<ArrayList<Point>> validPaths = new ArrayList<>();
        boolean[][] visited = new boolean[MAP_WIDTH][MAP_HEIGHT];

        ArrayList<ArrayList<Tile>> map = instance.getMap().getTiles();
        ArrayList<Point> currentPath = new ArrayList<>();
        dfs(map,instance.getMap().getEntrance().getPosX(),instance.getMap().getEntrance().getPosY(), visited, currentPath, validPaths);
        if(!instance.getValidPaths().isEmpty())
        {
            instance.hasValidPaths = true;
        }
        else
        {
            instance.hasValidPaths = false;
        }
        return validPaths;
    }
    private static void dfs(ArrayList<ArrayList<Tile>> map, int x, int y, boolean[][] visited, ArrayList<Point> currentPath, ArrayList<ArrayList<Point>> validPaths)
    {
        if(x < 0 || y < 0 || x >= MAP_WIDTH || y >= MAP_HEIGHT || visited[x][y] || map.get(y).get(x).getNature() != Nature.ROAD)
        {
            return;
        }
        currentPath.add(new Point(x, y));
        visited[x][y] = true;

        if(x == Engine.getInstance().getMap().getExit().getPosX() && y == Engine.getInstance().getMap().getExit().getPosY())
        {
            validPaths.add(new ArrayList<>(currentPath));
        }
        else
        {
            dfs(map,x+1,y,visited,currentPath,validPaths);
            dfs(map, x-1,y,visited,currentPath,validPaths);
            dfs(map,x,y-1,visited,currentPath,validPaths);
            dfs(map,x,y+1,visited,currentPath,validPaths);
        }

        currentPath.remove(currentPath.size()-1);
        visited[x][y] = false;

    }
    // region functions
    public int gameOverCondition() {
        return 0;
        // TODO: implement gameover/win condition
    }

    // endregion

    // region Getters and Setters

    public ArrayList<Entity> getHerbivores() { return herbivores; }

    public ArrayList<Entity> getCarnivores() { return carnivores; }

    public void addHerbivore(Entity herbivore) {
        herbivores.add(herbivore);
        groups.add(herbivore.getComponent(GameEntityComponent.class).getLogic().getGroup());
    }

    public boolean removeHerbivore(Entity herbivore) {
        return herbivores.remove(herbivore);
    }

    public void addPoacher(Entity poacher) {poachers.add(poacher);}

    public boolean removePoacher(Entity poacher) { return poachers.remove(poacher); }

    public void addRanger(Entity ranger) {rangers.add(ranger);}
    public boolean removeRanger(Entity ranger) { return rangers.remove(ranger); }
    public void addCarnivore(Entity carnivore) {
        carnivores.add(carnivore);
        groups.add(carnivore.getComponent(GameEntityComponent.class).getLogic().getGroup());
    }

    public boolean removeCarnivore(Entity carnivore) {
        return carnivores.remove(carnivore);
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

    public Difficulty getDifficulty()
    {
        return DIFFICULTY;
    }
    public void setSpeed(GameSpeed speed) {
        this.speed = speed;
    }

    public Map getMap() {
        return map;
    }

    public GameSpeed getGameSpeed() { return speed; }

    public long getSeed() {
        return seed;
    }

    public void onUpdate(double tpf)
    {
        if(speed == GameSpeed.PAUSE) return;
        double newTime = time + tpf*speed.getTimeModifier();
        Date oldDate = new Date((long) (time * 24 * 60 * 60 * 1000));
        Date newDate = new Date((long) (newTime * 24 * 60 * 60 * 1000));
        GregorianCalendar oldCalendar = new GregorianCalendar();
        oldCalendar.setTime(oldDate);
        GregorianCalendar newCalendar = new GregorianCalendar();
        newCalendar.setTime(newDate);

        HashSet<Entity> deadHerbivores = new HashSet<>();
        HashSet<Entity> deadCarnivores = new HashSet<>();


        if(oldCalendar.get(Calendar.DAY_OF_YEAR) != newCalendar.get(Calendar.DAY_OF_YEAR))
        {
            for(Entity herbivore : herbivores) if(!herbivore.getComponent(GameEntityComponent.class).getLogic().handleNeeds()) deadHerbivores.add(herbivore);
            for(Entity carnivore : carnivores) if(!carnivore.getComponent(GameEntityComponent.class).getLogic().handleNeeds()) deadCarnivores.add(carnivore);
        }
        if(oldCalendar.get(Calendar.MONTH) != newCalendar.get(Calendar.MONTH))
        {
            //TODO: Handle wages
            //TODO: Randomize chance of poacher spawning and handle its spawn here.
        }
        if(oldCalendar.get(Calendar.YEAR) != newCalendar.get(Calendar.YEAR))
        {
            for(Entity herbivore : herbivores) if(!herbivore.getComponent(GameEntityComponent.class).getLogic().increaseAge()) deadHerbivores.add(herbivore);
            for(Entity carnivore : carnivores) if(!carnivore.getComponent(GameEntityComponent.class).getLogic().increaseAge()) deadCarnivores.add(carnivore);
        }

        if(!deadHerbivores.isEmpty() || !deadCarnivores.isEmpty())
        {
            for(Entity herbivore : deadHerbivores) {
                herbivores.remove(herbivore);
                if(herbivore.getComponent(GameEntityComponent.class).getLogic() instanceof Animal)
                    ((Animal) herbivore.getComponent(GameEntityComponent.class).getLogic()).getGroup().removeAnimal((Animal) herbivore.getComponent(GameEntityComponent.class).getLogic());
                herbivore.removeFromWorld();
            }
            for(Entity carnivore : deadCarnivores) {
                carnivores.remove(carnivore);
                if(carnivore.getComponent(GameEntityComponent.class).getLogic() instanceof Animal)
                    ((Animal) carnivore.getComponent(GameEntityComponent.class).getLogic()).getGroup().removeAnimal((Animal) carnivore.getComponent(GameEntityComponent.class).getLogic());
                carnivore.removeFromWorld();
            }
        }
        for(Group group : groups)
        {
            group.onUpdate(tpf);
        }
        for(Entity poacher : poachers) poacher.getComponent(GameEntityComponent.class).getLogic().onUpdate(tpf);
        for(Entity ranger : rangers) ranger.getComponent(GameEntityComponent.class).getLogic().onUpdate(tpf);
        time = newTime;

        // TODO: Handle animal needs, entity movements, tourists spawning.
        GameMenuController.instance.updateTime(newCalendar);
    }

    public void buyJeep()
    {
     if(money.moreThanOrEqual(250) && jeepAmount < 15)
     {
         money.changeMoney(-250);
         jeepAmount++;
     }
    }

    public void buyEntity(Tile tile, CursorOption cursorBehaviour)
    {
        int cost = 0;
        String entityname = "";
        int coordX = tile.getPosX()*Tile.SIZE;
        int coordY = tile.getPosY()*Tile.SIZE;
        boolean carnivore = false, herbivore = false;
        switch(cursorBehaviour) {
            case LION -> {cost = 150; entityname = "lion"; carnivore = true;}
            case HYENA -> {cost = 125; entityname = "hyena"; carnivore = true;}
            case GEPARD -> {cost = 100; entityname = "gepard"; carnivore = true;}
            case ELEPHANT -> {cost = 150; entityname = "elephant"; herbivore = true;}
            case GIRAFFE -> {cost = 125; entityname = "giraffe"; herbivore = true;}
            case ZEBRA -> {cost = 100; entityname = "zebra"; herbivore = true;}
            case RANGER -> {cost = 250; entityname = "ranger";}
        }
        if(money.moreThanOrEqual(cost))
        {
            if(carnivore)
            {
                instance.addCarnivore(spawn(entityname,coordX,coordY));
            }
            else if(herbivore)
            {
                instance.addHerbivore(spawn(entityname,coordX,coordY));
            }
            else
            {
                instance.addRanger(spawn(entityname,coordX,coordY));
            }
            money.changeMoney(-cost);

        }
    }
    public ArrayList<ArrayList<Point>> getValidPaths()
    {
        return validPaths;
    }
}
