package game.factories;

import game.Building;
import game.Position;
import game.Size;

public class AsianSceneFactory implements ISceneFactory {
    @Override
    public Building createHouse(Position position, Size size) {
        return new Building.BuildingBuilder().position(position).size(size).description("Asian House").materials("Bamboo and specific roof").build();
    }
}