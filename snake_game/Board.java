public class Board {
    private final int width;
    private final int height;

    public Board(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public boolean isInside(Position p) {
        return p.getRow() >= 0 && p.getRow() < height
            && p.getCol() >= 0 && p.getCol() < width;
    }

    public int getWidth() { return width; }
    public int getHeight() { return height; }
}