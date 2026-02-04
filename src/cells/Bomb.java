package cells;

import main.Board;

import javax.imageio.ImageIO;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.UnsupportedAudioFileException;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Random;

public class Bomb extends Cell{


    public Bomb(Board board) {
        super(board);
        do {
            this.col = new Random().nextInt(board.cols);
            this.row = new Random().nextInt(board.rows);
        } while (board.getBomb(col, row) != null);

        this.xPos = col * board.tileSize;
        this.yPos = row * board.tileSize;

        this.name = "Bomb";
        this.sprite = sheet.getScaledInstance(board.tileSize, board.tileSize, BufferedImage.SCALE_SMOOTH);
    }

    {
        try {
            sheet = ImageIO.read(ClassLoader.getSystemResourceAsStream("bomb.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    {
        try {
            AudioInputStream audio =
                    AudioSystem.getAudioInputStream(
                            ClassLoader.getSystemResourceAsStream("lose_minesweeper.wav")
                    );
            clip = AudioSystem.getClip();
            clip.open(audio);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


