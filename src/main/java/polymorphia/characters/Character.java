package polymorphia.characters;

import org.slf4j.Logger;
import polymorphia.Die;
import polymorphia.RandomDie;
import polymorphia.artifacts.Food;
import polymorphia.maze.Room;

public class Character {
    static Logger logger = org.slf4j.LoggerFactory.getLogger(Character.class);

    static final Double HEALTH_LOST_IN_FIGHT_REGARDLESS_OF_OUTCOME = 0.5;
    public static final Double HEALTH_LOST_IN_MOVING_ROOMS = 0.25;

    protected String name;
    private Double health;
    private PlayStrategy playStrategy;
    private final boolean isAdventurer;
    private final boolean isCreature;

    Die die;

    private Room currentLocation;

    public Room getCurrentLocation() {
        return currentLocation;
    }

    public Character(String name, Double health, PlayStrategy playStrategy) {
        this(name, health, RandomDie.sixSided(), playStrategy);
    }

    public Character(String name, Double initialHealth, Die die, PlayStrategy playStrategy) {
        this.name = name;
        this.health = initialHealth;
        this.die = die;
        this.playStrategy = playStrategy;

        this.isAdventurer = playStrategy instanceof AdventurerPlayStrategy
                || playStrategy instanceof KnightPlayStrategy
                || playStrategy instanceof GluttonPlayStrategy
                || playStrategy instanceof CowardPlayStrategy;

        this.isCreature = playStrategy instanceof CreaturePlayStrategy
                || playStrategy instanceof DemonPlayStrategy;
    }

    public void enterRoom(Room room) {
        if (getCurrentLocation() != null) {
            if (getCurrentLocation().equals(room)) {
                return;
            }
            getCurrentLocation().remove(this);
        }
        this.currentLocation = room;
    }

    public String toString() {
        String formattedHealth = String.format("%.2f", getHealth());
        return getName() + "(" + formattedHealth + ")";
    }

    void loseHealth(Double healthPoints) {
        if (health <= 0) {
            return;
        }     // already dead, probably called for mandatory health loss for having a fight

        health -= healthPoints;
        if (health <= 0) {
            logger.info(name + " just died!");
        }
    }

    void gainHealth(Double healthPoints) {
        health += healthPoints;
    }

    public Double getHealth() {
        return health;
    }

    public String getName() {
        return name;
    }

    public Boolean isAlive() {
        return getHealth() > 0;
    }

    void loseFightDamage(double fightDamage) {
        loseHealth(fightDamage);
    }

    public Boolean isAdventurer() {
        return isAdventurer;
    }

    public Boolean isCreature() {
        return isCreature;
    }

    public void fight(Character foe) {
        Integer adventurerRoll = getRoll();
        Integer creatureRoll = foe.getRoll();
        logger.info(getName() + " is fighting " + foe);

        logger.info(getName() + " rolled " + adventurerRoll);
        logger.info(foe + " rolled " + creatureRoll);

        if (adventurerRoll > creatureRoll) {
            foe.loseFightDamage(adventurerRoll - creatureRoll);
        } else if (creatureRoll > adventurerRoll) {
            loseFightDamage(creatureRoll - adventurerRoll);
        }

        loseHealth(Character.HEALTH_LOST_IN_FIGHT_REGARDLESS_OF_OUTCOME);
        foe.loseHealth(Character.HEALTH_LOST_IN_FIGHT_REGARDLESS_OF_OUTCOME);
    }

    private Integer getRoll() {
        return die.roll();
    }

    public void doAction() {
        playStrategy.doAction(this);
    }

//    public void setPlayStrategy(PlayStrategy playStrategy) {
//        this.playStrategy = playStrategy;
//    }

    public void move(Room destinationRoom) {
        assert getCurrentLocation().hasNeighbor(destinationRoom);
        logger.info(getName() + " moved from " + getCurrentLocation().getName() + " to " + destinationRoom.getName());
        destinationRoom.enter(this);
        loseHealth(HEALTH_LOST_IN_MOVING_ROOMS);
    }

    public void setDie(Die die) {
        this.die = die;
    }

    public void eat(Food food) {
        this.gainHealth(food.healthValue());
    }
}
