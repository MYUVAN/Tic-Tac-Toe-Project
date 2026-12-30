import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Board {
    private final Map<Integer, Character> marks;

    private static final int[][] WINNING_LINES = {
        {1, 2, 3}, {4, 5, 6}, {7, 8, 9},
        {1, 4, 7}, {2, 5, 8}, {3, 6, 9},
        {1, 5, 9}, {3, 5, 7}
    };

    public Board() {
        marks = new HashMap<>();
    }

    public boolean isFree(int box) {
        return box >= 1 && box <= 9 && !marks.containsKey(box);
    }

    public void place(int box, char symbol) throws InvalidMoveException {
        if (box < 1 || box > 9) {
            throw new InvalidMoveException("Choose 1 to 9");
        }
        if (!isFree(box)) {
            throw new InvalidMoveException("That square is taken");
        }
        marks.put(box, symbol);
    }

    public List<Integer> getFreeBoxes() {
        List<Integer> freeBoxes = new ArrayList<>();
        for (int box = 1; box <= 9; box++) {
            if (isFree(box)) {
                freeBoxes.add(box);
            }
        }
        return freeBoxes;
    }

    public boolean hasWinner(char symbol) {
        for (int[] line : WINNING_LINES) {
            if (marks.get(line[0]) != null && marks.get(line[0]) == symbol
                    && marks.get(line[1]) != null && marks.get(line[1]) == symbol
                    && marks.get(line[2]) != null && marks.get(line[2]) == symbol) {
                return true;
            }
        }
        return false;
    }

    public boolean isFull() {
        return marks.size() == 9;
    }

    public void print() {
        for (int row = 0; row < 3; row++) {
            for (int column = 1; column <= 3; column++) {
                int box = row * 3 + column;
                Character mark = marks.get(box);
                if (mark == null) {
                    System.out.print(box);
                } else {
                    System.out.print(mark);
                }
                if (column < 3) {
                    System.out.print(" | ");
                }
            }
            System.out.println();
            if (row < 2) {
                System.out.println("--+---+--");
            }
        }
    }
}
