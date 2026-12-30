import java.util.ArrayDeque;

public class ScriptedPlayer extends Player {
    private ArrayDeque<Integer> moves;

    public ScriptedPlayer(String name, char symbol, int... moves) {
        super(name, symbol);
        this.moves = new ArrayDeque<>();
        for (int move : moves) {
            this.moves.addLast(move);
        }
    }

    @Override
    public int chooseBox(Board board) {
        return moves.removeFirst();
    }
}
