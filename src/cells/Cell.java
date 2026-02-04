package cells;

import main.Board;


import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.Clip;
import java.awt.*;
import java.awt.image.BufferedImage;


public class Cell {
    public Integer value = 0;
    public int col, row;
    public int xPos, yPos;
    public boolean isWall = true;
    public boolean isFlagged = false;
    public boolean trueFlag = true;

    public String name;

    Board board;

    Clip clip;

    Image sprite;

    BufferedImage sheet;

    public Flag flag;

    public Cell(Board board) {
        this.board = board;
        this.flag = new Flag(board);
    }

    public void playSound() {
        if (clip == null) return;

        clip.stop();
        clip.setFramePosition(0);
        clip.start();
    }


    public void paint(Graphics2D g2d) {
        g2d.drawImage(sprite, xPos, yPos, null);
    }
    public void paintNum(Graphics2D g2d) {
        if (value != 0) {
            switch (value) {
                case 1: g2d.setColor(new Color(0, 0, 254));
                break;
                case 2: g2d.setColor(new Color(0, 131, 0));
                break;
                case 3: g2d.setColor(new Color(254, 0, 0));
                break;
                case 4: g2d.setColor(new Color(0, 0, 132));
                break;
                case 5: g2d.setColor(new Color(132, 0, 0));
                break;
                case 6: g2d.setColor(new Color(0, 131, 133));
                break;
                case 7: g2d.setColor(new Color(134, 0, 131));
                break;
                case 8: g2d.setColor(new Color(119, 119, 119));
            }
            g2d.setFont(new Font(Font.SANS_SERIF, Font.BOLD, board.tileSize));
            g2d.drawString(value.toString(), xPos, yPos);
        }
        if (isWall) {
//            g2d.drawImage(cellSprite, col * board.tileSize, row * board.tileSize, null);
            g2d.setColor(new Color(213, 218, 220, 255));
            g2d.fillRect(col * board.tileSize, row * board.tileSize, board.tileSize, board.tileSize);
//            g2d.setStroke(new BasicStroke(board.tileSize/15));
            g2d.setColor(new Color(168, 184, 194, 176));
            g2d.drawRect(col * board.tileSize, row * board.tileSize, board.tileSize, board.tileSize);
        }
        if (isFlagged && trueFlag) {
            g2d.drawImage(Flag.sprite, col * board.tileSize, row * board.tileSize, null);
        } else if (isFlagged && !trueFlag) {
            g2d.drawImage(Flag.unSprite, col * board.tileSize, row * board.tileSize, null);
        }

    }
}
