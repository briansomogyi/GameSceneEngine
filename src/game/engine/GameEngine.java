package game.engine;

import game.*;

import java.util.List;
import java.util.ArrayList;

public class GameEngine {
    private static GameEngine instance;
    private final int boardWidth;
    private final int boardLength;
    private final List<IGameObject> allGameObjects;

    private GameEngine(int boardWidth, int boardLength) {
        this.boardWidth = boardWidth;
        this.boardLength = boardLength;
        this.allGameObjects = new ArrayList<>();
    }

    public static void initialize(int boardWidth, int boardLength) {
        if (instance == null) {
            instance = new GameEngine(boardWidth, boardLength);
        }
    }

    public static GameEngine getInstance() {
        if (instance == null) {
            throw new IllegalStateException("GameEngine must be initialized first.");
        }
        return instance;
    }

    public static void shutdown() {
        instance = null;
    }

    public int getBoardWidth() {
        return boardWidth;
    }

    public int getBoardLength() {
        return boardLength;
    }

    public void addObject(IGameObject object) {
        if (object instanceof Group) {
            System.out.println("Info: Groups are logical entities. Adding its members to the world.");
            for (IGameObject child : object.getChildren()) {
                addObject(child);
            }
        } else {
            allGameObjects.add(object);
        }
    }

    public void moveObject(IGameObject object, int newX, int newY) throws InvalidMoveException {
        if (object instanceof Group) {
            moveGroup((Group) object, newX, newY);
        } else {
            moveSingleObject(object, newX, newY);
        }
    }

    private void moveSingleObject(IGameObject object, int newX, int newY) throws InvalidMoveException {
        if (!isPositionValid(object, newX, newY)) {
            throw new InvalidMoveException(String.format("Cannot move %s to %s: Invalid position or collision.", object.getDescription(), new Position(newX, newY)));
        }
        object.internalSetPosition(newX, newY);
    }

    private void moveGroup(Group group, int newX, int newY) throws InvalidMoveException {
        int deltaX = newX - group.getPosition().getX();
        int deltaY = newY - group.getPosition().getY();

        List<MoveCommand> plannedMoves = new ArrayList<>();

        for (IGameObject member : group.getChildren()) {
            int newMemberX = member.getPosition().getX() + deltaX;
            int newMemberY = member.getPosition().getY() + deltaY;

            if (!isPositionValid(member, newMemberX, newMemberY)) {
                throw new InvalidMoveException(String.format("Group move for %s FAILED: Member %s would collide at %s.", group.getDescription(), member.getDescription(), new Position(newMemberX, newMemberY)));
            }
            plannedMoves.add(new MoveCommand(member, newMemberX, newMemberY));
        }

        for (MoveCommand move : plannedMoves) {
            move.execute();
        }
        group.internalSetPosition(newX, newY);
    }

    private boolean isPositionValid(IGameObject objectToMove, int newX, int newY) {
        Size size = objectToMove.getSize();

        if (newX < 0 || newY < 0 || (newX + size.getWidth()) > boardWidth || (newY + size.getLength()) > boardLength) {
            return false;
        }

        for (IGameObject obj : allGameObjects) {
            if (obj == objectToMove) {
                continue;
            }

            if (obj instanceof Building) {
                if (checkOverlap(new Position(newX, newY), size, obj.getPosition(), obj.getSize())) {
                    return false;
                }
            }
        }
        return true;
    }

    private boolean checkOverlap(Position posA, Size sizeA, Position posB, Size sizeB) {
        return posA.getX() < posB.getX() + sizeB.getWidth() && posA.getX() + sizeA.getWidth() > posB.getX() && posA.getY() < posB.getY() + sizeB.getLength() && posA.getY() + sizeA.getLength() > posB.getY();
    }

    public void render() {
        System.out.println("==================================================");
        System.out.println("           GAME STATE RENDER (Board: " + boardWidth + "x" + boardLength + ")");
        System.out.println("==================================================");
        for (IGameObject obj : allGameObjects) {
            obj.render();
        }
        System.out.println("================== END RENDER ==================");
        System.out.println();
    }
}