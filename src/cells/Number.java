package cells;

import main.Board;

import javax.imageio.ImageIO;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class Number extends Cell{

    public Number(Board board, int col, int row) {
        super(board);
        this.col = col;
        this.row = row;
        this.xPos = col * board.tileSize + board.tileSize/4;
        this.yPos = row * board.tileSize + board.tileSize*7/8;
        this.name = "Number";
        howBombs(col, row);
    }

    public void howBombs(int col, int row) {
        if (!(board.getBomb(col, row) instanceof Bomb)) {
            if (board.getBomb(col + 1, row) instanceof Bomb) {
                value++;
            }
            if (board.getBomb(col + 1, row + 1) instanceof Bomb) {
                value++;
            }
            if (board.getBomb(col, row + 1) instanceof Bomb) {
                value++;
            }
            if (board.getBomb(col - 1, row + 1) instanceof Bomb) {
                value++;
            }
            if (board.getBomb(col - 1, row) instanceof Bomb) {
                value++;
            }
            if (board.getBomb(col - 1, row - 1) instanceof Bomb) {
                value++;
            }
            if (board.getBomb(col, row - 1) instanceof Bomb) {
                value++;
            }
            if (board.getBomb(col + 1, row - 1) instanceof Bomb) {
                value++;
            }
        }
    }

    {
        try {
            AudioInputStream audio =
                    AudioSystem.getAudioInputStream(
                            ClassLoader.getSystemResourceAsStream("num.wav")
                    );
            clip = AudioSystem.getClip();
            clip.open(audio);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
