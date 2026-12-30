import java.util.Scanner;

public class Main {
    private static void runCase(String title, String keys, int... computerMoves) {
        System.out.println(title);
        Board board = new Board();
        HumanPlayer human = new HumanPlayer("You", 'X', new Scanner(keys));
        ScriptedPlayer computer = new ScriptedPlayer("Computer", 'O', computerMoves);
        new Game(board, human, computer).play();
    }

    public static void main(String[] args) {
        runCase("1. Normal", "1\n2\n3\n", 4, 5);
        runCase("2. Normal", "1\n2\n7\n", 4, 5, 6);
        runCase("3. Normal", "1\n3\n4\n8\n9\n", 2, 5, 6, 7);
        runCase("4. Wrong", "abc\n1\n2\n3\n", 4, 5);
        runCase("5. Wrong", "5\n1\n4\n6\n", 1, 2);

        Game realGame = new Game(
                new Board(),
                new HumanPlayer("You", 'X', new Scanner(System.in)),
                new ComputerPlayer("Computer", 'O'));
        try {
            realGame.play();
        } catch (IllegalStateException exception) {
            System.out.println(exception.getMessage());
        }
    }
}
