package game;

import java.util.List;

public class Group extends AbstractGameObject {
    private final List<IGameObject> members;

    Group(Position position, String description, List<IGameObject> members) {
        super(position, null, description); // Size is dynamic
        this.members = members;
    }

    @Override
    public List<IGameObject> getChildren() {
        return members;
    }

    @Override
    public Size getSize() {
        if (members.isEmpty()) {
            return new Size(0, 0);
        }

        int minX = Integer.MAX_VALUE;
        int minY = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE;
        int maxY = Integer.MIN_VALUE;

        for (IGameObject member : members) {
            Position pos = member.getPosition();
            Size size = member.getSize();
            minX = Math.min(minX, pos.getX());
            minY = Math.min(minY, pos.getY());
            maxX = Math.max(maxX, pos.getX() + size.getWidth());
            maxY = Math.max(maxY, pos.getY() + size.getLength());
        }
        return new Size(maxX - minX, maxY - minY);
    }

    @Override
    public void render() {
        System.out.printf("Group: %s at (ref: %s), Bounding Size: %s. Members:%n", getDescription(), getPosition(), getSize());
        for (IGameObject member : members) {
            System.out.print("  > ");
            member.render();
        }
    }
}