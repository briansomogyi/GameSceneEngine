package game;

public class Size {
    private final int width;
    private final int length;

    public Size(int width, int length) {
        this.width = width;
        this.length = length;
    }

    @Override
    public String toString() {
        return "[" + width + "w, " + length + "l]";
    }

    public int getWidth() {
        return width;
    }

    public int getLength() {
        return length;
    }
}