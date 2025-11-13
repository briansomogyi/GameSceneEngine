package game.factories;

import game.Building;
import game.Position;
import game.Size;

public interface ISceneFactory {
    Building createHouse(Position position, Size size);
}