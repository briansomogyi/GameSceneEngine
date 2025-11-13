package game;

import java.util.List;
import java.util.ArrayList;

public class GroupBuilder {
    private Position position = new Position(0, 0);
    private String description = "Unnamed Group";
    private final List<IGameObject> members = new ArrayList<>();

    public GroupBuilder position(int x, int y) {
        this.position = new Position(x, y);
        return this;
    }

    public GroupBuilder description(String description) {
        this.description = description;
        return this;
    }

    public GroupBuilder addMember(IGameObject member) {
        this.members.add(member);
        return this;
    }

    public Group build() {
        return new Group(position, description, members);
    }
}