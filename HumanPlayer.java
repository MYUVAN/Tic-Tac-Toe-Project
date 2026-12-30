import java.util.Scanner;

public class HumanPlayer extends Player {
    private Scanner input;

    public HumanPlayer(String name, char symbol, Scanner input) {
        super(name, symbol);
        this.input = input;
    }

    @Override
    public int chooseBox(Board board) throws InvalidMoveException {
        if (!input.hasNextLine()) {
            throw new IllegalStateException("Game stopped");
        }
        try {
            return Integer.parseInt(input.nextLine().trim());
        } catch (NumberFormatException exception) {
            throw new InvalidMoveException("Please type a number");
        }
    }
}
