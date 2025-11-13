package game;

import java.util.ArrayList;
import java.util.List;

public class CharacterBuilder {
    private Position position = new Position(0, 0);
    private Size size = new Size(1, 1);
    private String description = "Unnamed";
    private int age = 20;
    private final List<String> abilities = new ArrayList<>();

    public CharacterBuilder position(int x, int y) {
        this.position = new Position(x, y);
        return this;
    }

    public CharacterBuilder size(int w, int l) {
        this.size = new Size(w, l);
        return this;
    }

    public CharacterBuilder description(String description) {
        this.description = description;
        return this;
    }

    public CharacterBuilder age(int age) {
        this.age = age;
        return this;
    }

    public CharacterBuilder ability(String ability) {
        this.abilities.add(ability);
        return this;
    }

    public Character build() {
        return new Character(position, size, description, age, abilities);
    }
}