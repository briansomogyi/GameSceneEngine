package game;

import java.util.List;

public interface IGameObject {
    Position getPosition();

    Size getSize();

    String getDescription();

    void render();

    void internalSetPosition(int x, int y);

    default List<IGameObject> getChildren() {
        return List.of();
    }
}