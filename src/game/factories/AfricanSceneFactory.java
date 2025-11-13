package game.factories;

import game.Building;
import game.Position;
import game.Size;

public class AfricanSceneFactory implements ISceneFactory {
    @Override
    public Building createHouse(Position position, Size size) {
        return new Building.BuildingBuilder().position(position).size(size).description("African House").materials("Wail/dirt and cane").build();
    }
}