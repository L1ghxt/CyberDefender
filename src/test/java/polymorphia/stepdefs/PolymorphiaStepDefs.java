package polymorphia.stepdefs;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import polymorphia.Polymorphia;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class PolymorphiaStepDefs {
    MazeStepDefs mazeStepDefs;
    Polymorphia game;

    public PolymorphiaStepDefs(MazeStepDefs mazeStepDefs) {
        this.mazeStepDefs = mazeStepDefs;
    }

    @When("the game is played in the created maze")
    public void theGameIsPlayedInTheCreatedMaze() {
        game = new Polymorphia(mazeStepDefs.getMaze());
        game.play();
    }

    @Then("all the adventurers or all of the creatures have died")
    public void allTheAdventurersOrAllOfTheCreaturesHaveDied() {
        assertTrue(!game.hasLivingAdventurers() || !game.hasLivingCreatures());
    }

    @Then("the game is over")
    public void theGameIsOver() {
        assertTrue(game.isOver());
    }

}
