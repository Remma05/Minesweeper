package main;

import cells.Cell;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import javax.swing.SwingUtilities;


public class Input extends MouseAdapter {

    Board board;

    public Input(Board board) {
        this.board = board;
    }

    @Override
    public void mousePressed(MouseEvent e) {
        if (!board.stop) {
            int col = e.getX()/board.tileSize;
            int row = e.getY()/board.tileSize;

            Cell cellXY = board.getCell(col, row);

            if (cellXY != null) {
                board.selectedCell = cellXY;
                System.out.println("click" + col + row);
                System.out.println(board.flags_count);

            }
        }
    }

    @Override
    public void mouseReleased(MouseEvent e) {

        if (!board.stop) {
            int col = e.getX()/board.tileSize;
            int row = e.getY()/board.tileSize;

            if (SwingUtilities.isRightMouseButton(e)) {
                board.toggleFlag();
                board.gameWin();
            }

            if (SwingUtilities.isLeftMouseButton(e)) {
                if (board.clickable(col, row)) {
                    board.openCell(col, row);
                    board.isFirst = true;
                }
            }

            board.selectedCell = null;
            board.repaint();
        }

    }
}
