import javax.swing.*;
import java.awt.*;

public class Main {
    private static char player = 'X';
    private static JButton[][] buttons = new JButton[3][3];

    public static void main(String[] args) {
        JFrame frame = new JFrame("Tic Tac Toe");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridLayout(3, 3));

        // Create 3x3 grid of buttons
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                JButton button = new JButton("");
                button.setFont(new Font("Arial", Font.BOLD, 40));

                final int r = row, c = col;
                button.addActionListener(e -> {
                    if (button.getText().equals("")) {
                        button.setText(String.valueOf(player));
                        if (haveWon(player)) {
                            JOptionPane.showMessageDialog(frame, "Player " + player + " wins!");
                            resetBoard();
                        } else {
                            player = (player == 'X') ? 'O' : 'X';
                        }
                    }
                });

                buttons[row][col] = button;
                frame.add(button);
            }
        }

        frame.setSize(300, 300);
        frame.setVisible(true);
    }

    private static boolean haveWon(char p) {
        // rows & cols
        for (int i = 0; i < 3; i++) {
            if (buttons[i][0].getText().equals(String.valueOf(p)) &&
                    buttons[i][1].getText().equals(String.valueOf(p)) &&
                    buttons[i][2].getText().equals(String.valueOf(p))) 
                return true;

            if (buttons[0][i].getText().equals(String.valueOf(p)) &&
                    buttons[1][i].getText().equals(String.valueOf(p)) &&
                    buttons[2][i].getText().equals(String.valueOf(p))) 
                return true;
        }
        // diagonals
        if (buttons[0][0].getText().equals(String.valueOf(p)) &&
                buttons[1][1].getText().equals(String.valueOf(p)) &&
                buttons[2][2].getText().equals(String.valueOf(p))) 
            return true;

        if (buttons[0][2].getText().equals(String.valueOf(p)) &&
                buttons[1][1].getText().equals(String.valueOf(p)) &&
                buttons[2][0].getText().equals(String.valueOf(p))) 
            return true;

        return false;
    }

    private static void resetBoard() {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                buttons[r][c].setText("");
            }
        }
        player = 'X';
    }
}
