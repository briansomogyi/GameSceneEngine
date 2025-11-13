package game.engine;

import game.IGameObject;

class MoveCommand {
    private final IGameObject object;
    private final int newX;
    private final int newY;

    MoveCommand(IGameObject o, int x, int y) {
        this.object = o;
        this.newX = x;
        this.newY = y;
    }

    void execute() {
        object.internalSetPosition(newX, newY);
    }
}