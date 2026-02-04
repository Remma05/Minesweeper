package main;

import javax.swing.*;
import java.awt.*;

public class Count extends JPanel {

    Board board;

    public Count(Board board) {
        this.setPreferredSize(new Dimension(200, 50));
        this.board = board;
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;

        g2d.setColor(Color.black);
        g2d.fillRect(0, 0,200, 50);

        g2d.setColor(Color.green);
        g2d.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 40));
        if (board.gameStatus == null) {
            g2d.drawString(board.flags_count.toString(), 5, 35);
        } else {
            g2d.drawString(board.gameStatus, 5, 35);
        }
        repaint();
    }
}
