public class GameController {

    private Player playerX;
    private Player playerO;
    private Player currentPlayer;

    private TTTBoard board;

    public GameController(TTTBoard board) {

        this.board = board;

        playerX = new Player("Player X", 'X');
        playerO = new Player("Player O", 'O');

        currentPlayer = playerX;
    }

    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    public void switchPlayer() {
        if (currentPlayer == playerX) {
            currentPlayer = playerO;
        } else {
            currentPlayer = playerX;
        }
    }
}
