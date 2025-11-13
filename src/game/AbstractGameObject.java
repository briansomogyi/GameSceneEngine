package game;

public abstract class AbstractGameObject implements IGameObject {
    private final Position position;
    private final Size size;
    private final String description;

    protected AbstractGameObject(Position position, Size size, String description) {
        this.position = position;
        this.size = size;
        this.description = description;
    }

    @Override
    public Position getPosition() {
        return position;
    }

    @Override
    public Size getSize() {
        return size;
    }

    @Override
    public String getDescription() {
        return description;
    }

    @Override
    public void internalSetPosition(int x, int y) {
        this.position.setX(x);
        this.position.setY(y);
    }
}