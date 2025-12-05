package polymorphia.characters;

import polymorphia.RandomDie;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.stream.IntStream;


public class CharacterFactory {
    private static final Random random = new Random();

    public static String[] ADVENTURER_NAMES = new String[]{"Bibli"};

    public static String[] KNIGHT_NAMES = new String[]{"Sir Lancelot", "Lady Brienne", "King Arthur", "Sir Jamey", "Aragorn", "Isildur"};
    public static String[] COWARD_NAMES = new String[]{"Sir Robin", "Sir Scaredy Cat", "Lady Faints-a-lot", "Lady Runaway", "Sir Chicken", "Lady Hides-a-lot"};
    public static String[] GLUTTON_NAMES = new String[]{"Sir Eats-a-lot", "Sir Gobbles", "Lady Munches", "Lady Snacks", "Sir Nibbles", "Lady Noshes"};
    public static String[] CREATURE_NAMES = new String[]{"Dragon", "Ogre", "Orc", "Shelob", "Troll", "Evil Wizard"};
    public static String[] DEMON_NAMES = new String[]{"Satan", "Beelzebub", "Devil", "Incubus", "Lucifer", "Succubus"};

    public static Map<String, String[]> NAMES = new HashMap<>();

    static {
        NAMES.put("Adventurer", ADVENTURER_NAMES);
        NAMES.put("Knight", KNIGHT_NAMES);
        NAMES.put("Coward", COWARD_NAMES);
        NAMES.put("Glutton", GLUTTON_NAMES);
        NAMES.put("Creature", CREATURE_NAMES);
        NAMES.put("Demon", DEMON_NAMES);
    }

    static final Double DEFAULT_ADVENTURER_INITIAL_HEALTH = 4.0;
    public static final Double DEFAULT_FIGHTER_INITIAL_HEALTH = 10.0;
    static final Double DEFAULT_GLUTTON_INITIAL_HEALTH = 4.0;
    static final Double DEFAULT_COWARD_INITIAL_HEALTH = 5.0;
    static final Double DEFAULT_CREATURE_INITIAL_HEALTH = 5.0;
    static final Double DEFAULT_DEMON_INITIAL_HEALTH = 15.0;

    public Character createAdventurer(String name) {
        return createKnight(name, DEFAULT_ADVENTURER_INITIAL_HEALTH);
    }

    public Character createAdventurer(String name, Double health) {
        return new Character(name, health, RandomDie.sixSided(), new AdventurerPlayStrategy());
    }

    public Character createKnight(String name) {
        return createKnight(name, DEFAULT_FIGHTER_INITIAL_HEALTH); // huh.
    }

    public Character createKnight(String name, Double health) {
        return new Character(name, health, RandomDie.sixSided(), new KnightPlayStrategy());
    }

    public Character createGlutton(String name) {
        return createGlutton(name, DEFAULT_GLUTTON_INITIAL_HEALTH);
    }

    public Character createGlutton(String name, Double health) {
        return new Character(name, health, RandomDie.sixSided(), new GluttonPlayStrategy());
    }

    public Character createCoward(String name) {
        return createCoward(name, DEFAULT_COWARD_INITIAL_HEALTH);
    }

    public Character createCoward(String name, Double health) {
        return new Character(name, health, RandomDie.sixSided(), new CowardPlayStrategy());
    }

    public Character createCreature(String name) {
        return createCreature(name, DEFAULT_CREATURE_INITIAL_HEALTH);
    }

    public Character createCreature(String name, Double health) {
        return new Character(name, health, RandomDie.sixSided(), new CreaturePlayStrategy());
    }

    public Character createDemon(String name) {
        return new Character(name, DEFAULT_DEMON_INITIAL_HEALTH, RandomDie.sixSided(), new DemonPlayStrategy());
    }

    public List<Character> createAdventurers(int numberOfCharacters) {
        return IntStream.range(0, numberOfCharacters)
                .mapToObj(_ -> createKnight())
                .toList();
    }

    public List<Character> createKnights(int numberOfCharacters) {
        return IntStream.range(0, numberOfCharacters)
                .mapToObj(_ -> createKnight())
                .toList();
    }

    public List<Character> createCowards(int numberOfCharacters) {
        return IntStream.range(0, numberOfCharacters)
                .mapToObj(_ -> createCoward())
                .toList();
    }

    public List<Character> createGluttons(int numberOfCharacters) {
        return IntStream.range(0, numberOfCharacters)
                .mapToObj(_ -> createGlutton())
                .toList();
    }

    public List<Character> createCreatures(int numberOfCharacters) {
        return IntStream.range(0, numberOfCharacters)
                .mapToObj(_ -> createCreature())
                .toList();
    }

    public List<Character> createDemons(int numberOfCharacters) {
        return IntStream.range(0, numberOfCharacters)
                .mapToObj(_ -> createDemon())
                .toList();
    }

    public Character createAdventurer() { return createAdventurer(getRandomName("Adventurer")); }

    public Character createKnight() { return createKnight(getRandomName("Knight")); }

    private Character createCoward() {
        return createCoward(getRandomName("Coward"));
    }

    private Character createGlutton() {
        return createGlutton(getRandomName("Glutton"));
    }

    private Character createCreature() {
        return createCreature(getRandomName("Creature"));
    }

    private Character createDemon() {
        return createDemon(getRandomName("Demon"));
    }

    private String getRandomName(String characterType) {
        String[] names = NAMES.get(characterType);
        return names[random.nextInt(names.length)];
    }

}
