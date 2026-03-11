import javax.swing.*;
import java.awt.*;

public class Game extends JFrame {

    private TTTBoard board;
    private GameController controller;

    private TTTTileButton[][] buttons;

    public Game() {

        board = new TTTBoard();
        controller = new GameController(board);

        buttons = new TTTTileButton[3][3];

        setTitle("Tic Tac Toe");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(3, 3));

        initializeBoard();

        setVisible(true);
    }

    private void initializeBoard() {

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {

                TTTTileButton button = new TTTTileButton(i, j);
                button.addActionListener(e -> {

                    int row = button.getRow();
                    int col = button.getCol();

                    char symbol = controller.getCurrentPlayer().getSymbol();

                    if(board.makeMove(row, col, symbol)) {

                        button.setText(String.valueOf(symbol));

                        // WIN
                        if(board.checkWin(symbol)) {

                            JOptionPane.showMessageDialog(this,
                                    controller.getCurrentPlayer().getName() + " wins!");

                            resetGame();
                            return;
                        }

                        // DRAW
                        if(board.checkDraw()) {

                            JOptionPane.showMessageDialog(this,"Draw!");

                            resetGame();
                            return;
                        }

                        controller.switchPlayer();
                    }

                });
                buttons[i][j] = button;
                add(button);
            }
        }
    }

    private void resetGame() {

        board.resetBoard();

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                buttons[i][j].setText("");
            }
        }
    }
}
