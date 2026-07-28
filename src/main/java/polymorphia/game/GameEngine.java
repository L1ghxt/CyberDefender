package polymorphia.game;

import polymorphia.map.Node;

public class GameEngine {

    private GameState state;
    private AttackSpawner spawner;

    public GameEngine(GameState state, AttackSpawner spawner) {
        this.state = state;
        this.spawner = spawner;
    }

    public void update() {
        // Spawn attacks (currently does nothing)
        spawner.spawn(state);

        // Simple update: infected nodes spread damage
        for (Node node : state.getMap().getNodes()) {
            if (node.isInfected()) {
                node.spreadToNeighbors();
            }
        }
    }
}