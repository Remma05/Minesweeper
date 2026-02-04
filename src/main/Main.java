package main;

import javax.swing.*;
import java.awt.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Board board = new Board();

        JFrame frame = new JFrame();

        frame.getContentPane().setBackground(Color.black);

        frame.setMinimumSize(new Dimension(1000, 1000));
        frame.setLayout(new GridBagLayout());
        frame.setLocationRelativeTo(null);


        Count count = new Count(board);

        frame.add(board);
        frame.add(count);

        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
