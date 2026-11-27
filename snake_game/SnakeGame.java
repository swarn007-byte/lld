import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class SnakeGame {
    private final Board board;
    private final Snake snake;
    private final Queue<Food> foodQueue;
    private int score;
    private GameStatus status;

    public SnakeGame(int width, int height, List<Food> foods){
        this.board = new Board(width, height);
        this.snake = new Snake(new Position(0, 0));
        this.foodQueue = new LinkedList<>(foods);
        this.score = 0;
        this.status = GameStatus.RUNNING;
    } 

    // returns updated score, game over par -1 nahi, status se handle karo
    public void move(Direction dir) {
        if (status == GameStatus.OVER) return;

        Position newHead = snake.getHead().move(dir);

        // 1. Wall hit
        if (!board.isInside(newHead)) {
            status = GameStatus.OVER;
            return;
        }

        // 2. Food check
        Food nextFood = foodQueue.peek();
        boolean willEat = nextFood != null
                && nextFood.getPosition().equals(newHead);

        // 3. Self hit -> tail wali cell allowed hai agar khana nahi kha rahe
        // (kyunki tail aage hat jayegi)
        if (snake.occupies(newHead)) {
            boolean isTail = newHead.equals(snake.getTail());
            if (!( !willEat && isTail )) {
                status = GameStatus.OVER;
                return;
            }
        }

        // 4. Move apply karo
        snake.addHead(newHead);
        if (willEat) {
            score += foodQueue.poll().getPoints(); // grow, tail mat hatao
        } else {
            snake.removeTail();
        }
    }

    public boolean isOver() { return status == GameStatus.OVER; }
    public int getScore() { return score; }
    public Snake getSnake() { return snake; }
    public Board getBoard() { return board; }
    public Food getNextFood() { return foodQueue.peek(); }

} 