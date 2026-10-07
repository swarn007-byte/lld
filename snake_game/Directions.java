public enum Direction {
    UP(-1, 0), DOWN(1, 0), LEFT(0, -1), RIGHT(0, 1);

    private final int dRow;
    private final int dCol;

    Direction(int dRow, int dCol) {
        this.dRow = dRow;
        this.dCol = dCol;
    }

    public int getDRow() { return dRow; }
    public int getDCol() { return dCol; }

    // W/A/S/D ko game direction me convert karne ke liye
    public static Direction fromKey(String key) {
        return switch (key.toUpperCase()) {
            case "W" -> UP;
            case "S" -> DOWN;
            case "A" -> LEFT;
            case "D" -> RIGHT;
            default -> throw new IllegalArgumentException("Use W/A/S/D");
        };
    }
}