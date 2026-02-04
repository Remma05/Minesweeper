package cells;

import main.Board;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class Flag {

    Board board;

    public static BufferedImage sheet;

    public static Image sprite;

    public static BufferedImage unSheet;

    public static Image unSprite;

    public Flag(Board board) {
        this.board = board;
        sprite = sheet.getScaledInstance(board.tileSize, board.tileSize, BufferedImage.SCALE_SMOOTH);
        unSprite = unSheet.getScaledInstance(board.tileSize, board.tileSize, BufferedImage.SCALE_SMOOTH);
    }

    static  {
        try {
            sheet = ImageIO.read(ClassLoader.getSystemResourceAsStream("flag.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    static  {
        try {
            unSheet = ImageIO.read(ClassLoader.getSystemResourceAsStream("unflag.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


}
