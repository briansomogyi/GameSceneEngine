package game;

import java.util.List;

public class Character extends AbstractGameObject {
    private final int age;
    private final List<String> abilities;

    Character(Position position, Size size, String description, int age, List<String> abilities) {
        super(position, size, description);
        this.age = age;
        this.abilities = abilities;
    }

    @Override
    public void render() {
        System.out.printf("Character: %s (Age: %d) at %s, Size: %s, Abilities: %s%n", getDescription(), getAge(), getPosition(), getSize(), getAbilities());
    }

    public int getAge() {
        return age;
    }

    public List<String> getAbilities() {
        return abilities;
    }
}