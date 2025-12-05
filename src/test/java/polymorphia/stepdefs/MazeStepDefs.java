package polymorphia.stepdefs;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import polymorphia.artifacts.Food;
import polymorphia.artifacts.FoodFactory;
import polymorphia.characters.Character;
import polymorphia.characters.CharacterFactory;
import polymorphia.maze.Maze;
import polymorphia.maze.Room;
import polymorphia.maze.RoomFactory;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import static org.junit.jupiter.api.Assertions.*;


public class MazeStepDefs {
    private static final int DEFAULT_NUMBER_OF_ROOMS = 5;
    private static final int DEFAULT_MIN_CONNECTIONS = 2;
    private static final String BIDIRECTIONAL = "2-way";
    private final FoodFactory foodFactory = new FoodFactory();
    private final Map<String, Food> foodItems = new HashMap<>();
    CharacterFactory characterFactory = new CharacterFactory();
    RoomFactory roomFactory = new RoomFactory();
    Maze.Builder mazeBuilder = Maze.getNewBuilder(roomFactory);
    private Maze maze;
    Map<String, Character> characters = new HashMap<>();
    Map<String, Double> initialHealth = new HashMap<>();

    @Given("a maze with the following attributes:")
    public void aMazeWithTheFollowingAttributes(Map<String, Integer> mazeArgs) {
        int numRooms = DEFAULT_NUMBER_OF_ROOMS;
        int numConnections = DEFAULT_MIN_CONNECTIONS;
        for (Map.Entry<String, Integer> entry : mazeArgs.entrySet()) {
            String key = entry.getKey();
            int value = entry.getValue();
            switch (key) {
                case "number of rooms":
                    numRooms = value;
                    break;
                case "number of connections":
                    numConnections = value;
                    break;
            }
        }

        mazeBuilder.createConnectedRooms(numConnections, numRooms);
        addToRooms(mazeArgs);
    }

    private void addToRooms(Map<String, Integer> mazeArgs) {
        for (Map.Entry<String, Integer> entry : mazeArgs.entrySet()) {
            String key = entry.getKey();
            int value = entry.getValue();
            switch (key) {
                case "number of food items":
                    mazeBuilder.addFood(foodFactory.createFood(value));
                    break;
                case "number of knights":
                    mazeBuilder.addCharacters(characterFactory.createKnights(value));
                    break;
                case "number of gluttons":
                    mazeBuilder.addCharacters(characterFactory.createGluttons(value));
                    break;
                case "number of cowards":
                    mazeBuilder.addCharacters(characterFactory.createCowards(value));
                    break;
                case "number of creatures":
                    mazeBuilder.addCharacters(characterFactory.createCreatures(value));
                    break;
                case "number of demons":
                    mazeBuilder.addCharacters(characterFactory.createDemons(value));
                    break;
            }
        }
    }

    @And("^a (knight|glutton|coward|creature|demon) named (.+) in the (\\w+) room$")
    public void createCharacterAndPutInRoom(String characterType, String characterName, String roomName) {
        Character character = createCharacter(characterType, characterName);
        mazeBuilder.addToRoom(roomName, character);
    }

    private Character createCharacter(String characterType, String characterName) {
        Character character = null;
        switch (characterType) {
            case "knight":
                character = characterFactory.createKnight(characterName);
                break;
            case "glutton":
                character = characterFactory.createGlutton(characterName);
                break;
            case "coward":
                character = characterFactory.createCoward(characterName);
                break;
            case "creature":
                character = characterFactory.createCreature(characterName);
                break;
            case "demon":
                character = characterFactory.createDemon(characterName);
                break;
            default:
                System.out.println("Error -- shouldn't get here");
        }
        characters.put(characterName, character);
        assert character != null;
        initialHealth.put(characterName, character.getHealth());
        return character;
    }

    @When("{word} plays a turn")
    public void characterPlaysATurn(String characterName) {
        Character character = characters.get(characterName);
        character.doAction();
    }

    @Then("{word} room contains {word}")
    public void roomContainsCharacter(String roomName, String characterName) {
        Room room = getMaze().getRoom(roomName);
        Character character = characters.get(characterName);
        assertTrue(room.contains(character));
    }

    @Given("a fully-connected maze with the following rooms:")
    public void aFullyConnectedMazeWithTheFollowingRooms(List<String> roomNames) {
        mazeBuilder.createFullyConnectedRooms(roomNames);
    }

    @And("the {word} room contains the following food items:")
    public void roomContainsTheFollowingFoodItems(String roomName, List<Map<String, String>> foodDescriptions) {
        Room room = getMaze().getRoom(roomName);
        for (Map<String, String> foodDescription : foodDescriptions) {
            Food food = foodFactory.createFood(
                    foodDescription.get("Name"),
                    Double.parseDouble(foodDescription.get("Value")));
            room.add(food);
            foodItems.put(food.name(), food);
        }
    }

    @Then("^the (.+) room no longer contains (.+)$")
    public void roomNoLongerContainsFoodItem(String roomName, String foodName) {
        Room room = getMaze().getRoom(roomName);
        assertFalse(room.contains(foodItems.get(foodName)));
    }

    @And("{word} did not lose some health")
    public void characterDidNotLoseSomeHealth(String characterName) {
        Character character = characters.get(characterName);
        assertEquals(initialHealth.get(characterName), character.getHealth());
    }

    @And("{word} lost some health")
    public void characterLostSomeHealth(String characterName) {
        Character character = characters.get(characterName);
        assertTrue(character.getHealth() < initialHealth.get(characterName));
    }

    @And("^(.+) is now(| not) in the (.+) room$")
    public void characterIsInRoom(String characterName, String not, String roomName) {
        Character character = characters.get(characterName);
        if (not.equals(" not")) {
            assertNotEquals(roomName, character.getCurrentLocation().getName());
        } else {
            assertEquals(roomName, character.getCurrentLocation().getName());
        }
    }

    @And("{word} has gained {double} in health")
    public void characterHasGainedInHealth(String characterName, Double lostHealth) {
        Character character = characters.get(characterName);
        assertEquals(initialHealth.get(characterName) + lostHealth, character.getHealth());
    }

    @And("the {word} room has no food items")
    public void startingRoomHasNoFoodItems(String roomName) {
        Room room = getMaze().getRoom(roomName);
        assertFalse(room.hasFood());
    }

    @Given("^a (unidirectional|bidirectional), (randomly|sequentially)-distributed maze with the following attributes:$")
    public void connectedDistributedMazeWithTheFollowingAttributes(String roomConnectionType, String distributionType, Map<String, Integer> mazeArgs) {
        mazeBuilder.setConnectionDirection(Objects.equals(roomConnectionType, "bidirectional"));
        if (Objects.equals(distributionType, "randomly")) {
            mazeBuilder.distributeRandomly();
        } else {
            mazeBuilder.distributeSequentially();
        }
        aMazeWithTheFollowingAttributes(mazeArgs);
    }

    @Given("a maze with the following rooms:")
    public void aMazeWithTheFollowingRooms(List<String> roomNames) {
        mazeBuilder.createRooms(roomNames);
    }

    @And("each room is connected to {int} other rooms via {word} connections")
    public void eachRoomIsConnectedToOtherRoomsViaConnections(int numberOfConnections, String connectionType) {
        mazeBuilder.setConnectionDirection(Objects.equals(connectionType, BIDIRECTIONAL));
        mazeBuilder.connectRooms(numberOfConnections);
    }

    @And("^a (knight|glutton|coward|creature|demon) named (\\w+)$")
    public void aCharacter(String characterType, String characterName) {
        createCharacter(characterType, characterName);
    }

    @And("{word} is in the {word} room")
    public void characterIsInTheRoom(String characterName, String roomName) {
        mazeBuilder.addToRoom(roomName, characters.get(characterName));
    }

    @And("food {word} is in the {word} room")
    public void foodIsInTheRoom(String foodName, String roomName) {
        mazeBuilder.addToRoom(roomName, foodFactory.createFood(foodName));
    }

    Maze getMaze() {
        if (maze == null) {
            try {
                maze = mazeBuilder.build();
            } catch (IllegalStateException e) {
                maze = mazeBuilder
                        .add(characterFactory.createKnight())
                        .build();
            }
        }
        return maze;
    }

}
