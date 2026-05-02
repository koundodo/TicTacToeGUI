import javax.swing.*;
import java.awt.*;

public class TicTacToeFrame extends JFrame
{
    private TicTacToeButton[][] buttons;
    private String[][] board;
    private String currentPlayer;
    private int moveCount;
    private JButton quitButton;

    public TicTacToeFrame()
    {
        buttons = new TicTacToeButton[3][3];
        board = new String[3][3];
        currentPlayer = "X";
        moveCount = 0;

        setTitle("Tic Tac Toe");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        createBoardPanel();
        createBottomPanel();
        resetBoard();

        setSize(500,550);
        setLocationRelativeTo(null);
        setVisible(true);
    }
    private void createBoardPanel()
    {
        JPanel boardPanel = new JPanel(new GridLayout(3,3));
        for (int row = 0; row < 3; row++)
        {
            for(int col = 0; col < 3; col++)
            {
                TicTacToeButton button = new TicTacToeButton(row, col);
                button.setFont(new Font("SansSerif", Font.BOLD, 60));
                button.addActionListener(e -> handleMove((TicTacToeButton) e.getSource()));

                buttons[row][col] = button;
                boardPanel.add(button);
            }
        }
        add(boardPanel, BorderLayout.CENTER);
    }
    private void createBottomPanel()
    {
        JPanel bottomPanel = new JPanel();
        quitButton = new JButton("Quit");
        quitButton.setFont(new Font("SansSerif", Font.BOLD, 20));

        quitButton.addActionListener(e ->
        {
            JOptionPane.showMessageDialog(this, "Thanks for playing!");
            System.exit(0);
        });
        bottomPanel.add(quitButton);
        add(bottomPanel, BorderLayout.SOUTH);
    }
    private void handleMove(TicTacToeButton button)
    {
        int row = button.getRow();
        int col = button.getCol();

        if(!board[row][col].equals(""))
        {
            JOptionPane.showMessageDialog(this, "Forbidden move. This square is already filled.");
            return;
        }
        board[row][col] = currentPlayer;
        button.setText(currentPlayer);
        moveCount++;

        if(moveCount >= 5 && checkWin())
        {
            JOptionPane.showMessageDialog(this, currentPlayer + " wins!");
            promptPlayAgain();
            return;
        }

        if (moveCount >= 7 && checkTie())
        {
            JOptionPane.showMessageDialog(this, "The game is a tie!");
            promptPlayAgain();
            return;
        }
        switchPlayer();
    }
    private void switchPlayer()
    {
        if(currentPlayer.equals("X"))
        {
            currentPlayer = "O";
        }
        else
        {
            currentPlayer = "X";
        }
    }

    private boolean checkWin()
    {
        for (int row = 0; row < 3; row++)
        {
            if (!board[row][0].equals("") &&
                    board[row][0].equals(board[row][1]) &&
                    board[row][1].equals(board[row][2]))
            {
                return true;
            }
        }

        for (int col = 0; col < 3; col++)
        {
            if(!board[0][col].equals("") &&
                    board[0][col].equals(board[1][col]) &&
                    board[1][col].equals(board[2][col]))
            {
                return true;
            }
        }

        if (!board[0][0].equals("") &&
            board[0][0].equals(board[1][1]) &&
            board[1][1].equals(board[2][2]))
        {
            return true;
        }

        if (!board[0][2].equals("") &&
                board[0][2].equals(board[1][1]) &&
                board[1][1].equals(board[2][0]))
        {
            return true;
        }
        return false;
    }
    private boolean checkTie()
    {
        if (checkWin())
        {
            return false;
        }
        if (isBoardFull())
        {
            return  true;
        }
    return noWinningLinesLeft();
    }

    private boolean isBoardFull()
    {
        for (int row = 0; row < 3; row++)
        {
            for (int col = 0; col < 3; col++)
            {
                if(board[row][col].equals(""))
                {
                    return false;
                }
            }
        }
        return true;
    }
    private boolean noWinningLinesLeft()
    {
        return !hasPossibleWinningLine("X") && !hasPossibleWinningLine("O");
    }

    private boolean hasPossibleWinningLine(String player)
    {
        for (int row = 0; row < 3; row++)
        {
            if (linePossible(player, board[row][0], board[row][1], board[row][2]))
            {
                return true;
            }
        }

        for (int col = 0; col < 3; col++)
        {
            if (linePossible(player, board[0][col], board[1][col], board[2][col]))
            {
                return true;
            }
        }

        if (linePossible(player, board[0][0], board[1][1], board[2][2]))
        {
            return true;
        }
        if (linePossible(player, board[0][2], board[1][1], board[2][0]))
        {
            return true;
        }
    return false;
    }

    private boolean linePossible(String player, String a, String b, String c)
    {
        return (a.equals(player) || a.equals("")) &&
         (b.equals(player) || b.equals("")) &&
                (c.equals(player) || c.equals(""));
    }

    private void promptPlayAgain()
    {
        int choice = JOptionPane.showConfirmDialog
                (this, "Do you want to play again?",
                "Play Again", JOptionPane.YES_NO_OPTION);

        if (choice == JOptionPane.YES_OPTION)
        {
            resetBoard();
        }
        else
        {
            JOptionPane.showMessageDialog(this, "Thank you for playing.");
            System.exit(0);
        }
    }
    private void resetBoard()
    {
        for (int row = 0; row < 3; row++)
        {
            for (int col = 0; col < 3; col++)
            {
                board[row][col] = "";
                buttons[row][col].setText("");
                buttons[row][col].setEnabled(true);
            }
        }
        currentPlayer = "X";
        moveCount = 0;
    }
}
