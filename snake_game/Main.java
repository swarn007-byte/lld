import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        List<Food> foods = Arrays.asList(
            new Food(0, 1, Food.Type.NORMAL),
            new Food(2, 2, Food.Type.NORMAL),
            new Food(5, 5, Food.Type.BONUS)
        );

        SnakeGame game = new SnakeGame(20, 15, foods);
        Scanner sc = new Scanner(System.in);

        System.out.println("===== SNAKE GAME =====");
        System.out.println("W=Up S=Down A=Left D=Right Q=Quit");

        while (!game.isOver()) {
            System.out.println("Length: " + game.getSnake().length()
                + " Score: " + game.getScore()
                + " NextFood: " + (game.getNextFood() != null ?
                    game.getNextFood().getPosition() : "none"));

            System.out.print("Move: ");
            String in = sc.nextLine().toUpperCase();
            if (in.equals("Q")) break;

            try {
                game.move(Direction.fromKey(in));
            } catch (Exception e) {
                System.out.println("Invalid! W/A/S/D use karo");
            }
        }

        System.out.println("GAME OVER! Final Score: " + game.getScore());
        sc.close();
    }
}