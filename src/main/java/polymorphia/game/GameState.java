package polymorphia.game;

import polymorphia.map.NetworkMap;

public class GameState {

    private NetworkMap map;

    public GameState(NetworkMap map) {
        this.map = map;
    }

    public NetworkMap getMap() {
        return map;
    }
}
