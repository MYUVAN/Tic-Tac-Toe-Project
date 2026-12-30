public class Game {
    private Board board;
    private Player first;
    private Player second;
    private Player current;

    public Game(Board board, Player first, Player second) {
        this.board = board;
        this.first = first;
        this.second = second;
        current = first;
    }

    public String play() {
        board.print();
        while (true) {
            playTurn(current);
            // A winning last move takes priority over a draw.
            if (board.hasWinner(current.getSymbol())) {
                String result = current.getSymbol() == 'X' ? "You win" : "Computer wins";
                System.out.println(result);
                return result;
            }
            if (board.isFull()) {
                System.out.println("Draw");
                return "Draw";
            }
            switchTurn();
        }
    }

    private void playTurn(Player player) {
        while (true) {
            try {
                int box = player.chooseBox(board);
                board.place(box, player.getSymbol());
                System.out.println(player.getName() + " chose " + box);
                board.print();
                return;
            } catch (InvalidMoveException exception) {
                System.out.println(exception.getMessage());
            }
        }
    }

    private void switchTurn() {
        current = current == first ? second : first;
    }
}
