package polymorphia.stepdefs;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import polymorphia.FixedDie;
import polymorphia.characters.Character;
import polymorphia.characters.CharacterFactory;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CharacterStepDefs {
    CharacterFactory characterFactory = new CharacterFactory();
    Map<String, Character> characters = new HashMap<>();

    @Given("an adventurer {string} with health {double}")
    public void anAdventurerWithHealth(String name, double initialHealth) {
        characters.put(name, characterFactory.createKnight(name, initialHealth));
    }

    @And("a creature {string} with health {double}")
    public void aCreatureWithHealth(String name, double initialHealth) {
        characters.put(name, characterFactory.createCreature(name, initialHealth));
    }

    @When("this fight occurs:")
    public void thisFightOccurs(List<Map<String, String>> fightData) {
        List<Character> fighters = new ArrayList<>();
        for (int i = 0; i <= 1; i++) {
            Character fighter = characters.get(fightData.get(i).get("foe"));
            int rollValue = Integer.parseInt(fightData.get(i).get("roll"));
            fighter.setDie(new FixedDie(rollValue));
            fighters.add(fighter);
        }
        fighters.getFirst().fight(fighters.getLast());
    }

    @Then("{string} has health {double}")
    public void hasHealth(String name, double expectedHealth) {
        Character character = characters.get(name);
        System.out.println(character.getName() + " has health " + character.getHealth());
        System.out.println("Expected health: " + expectedHealth);
        assertEquals(expectedHealth, character.getHealth());
    }
}
