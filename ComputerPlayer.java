import java.util.List;
import java.util.Random;

public class ComputerPlayer extends Player {
    private Random random;

    public ComputerPlayer(String name, char symbol) {
        super(name, symbol);
        random = new Random();
    }

    @Override
    public int chooseBox(Board board) {
        List<Integer> freeBoxes = board.getFreeBoxes();
        return freeBoxes.get(random.nextInt(freeBoxes.size()));
    }
}
