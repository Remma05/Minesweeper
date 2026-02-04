package main;

import cells.*;
import cells.Number;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Board extends JPanel {
    public int cols = 20;
    public int rows = cols;

    boolean stop = false;

    boolean isFirst = true;

    int bombs = cols * rows / 8;

    public Integer flags_count = bombs;

    public int tileSize = 750 / cols;

    public Cell selectedCell;

    public String gameStatus;

    ArrayList<Bomb> bombList = new ArrayList<>();
    ArrayList<Cell> cellList = new ArrayList<>();

    Input input = new Input(this);

    public Board() {
        this.setPreferredSize(new Dimension(cols * tileSize, rows * tileSize));

        this.addMouseListener(input);
        this.addMouseMotionListener(input);

        addCells();
    }

    public void openCell(int col, int row) {
        // 1. проверка границ
        if (col < 0 || row < 0 || col >= cols || row >= rows) return;

        Cell cell = getCell(col, row);

        // 2. если уже открыта — стоп
        if (!cell.isWall) return;

        // 3. открываем
        cell.isWall = false;

        // 4. если мина — конец игры
        if (isBomb(cell)) {
            System.out.println("BOOMB");
            cell.playSound();
            gameOver();
            return;
        }

        // 5. если 0 — открыть соседей
        if (isFirst) {
            cell.playSound();
        }
        if (cell.value == 0) {
            isFirst = false;
            for (int c = -1; c <= 1; c++) {
                for (int r = -1; r <= 1; r++) {
                    if (c == 0 && r == 0) continue;
                    openCell(col + c, row + r);
                }
            }
        }
    }

    public void toggleFlag() {
        if (selectedCell == null) return;
        if (!selectedCell.isWall) return;

        if (selectedCell.isFlagged) {
            flags_count++;
        } else {
            flags_count--;
        }
        selectedCell.isFlagged = !selectedCell.isFlagged;

    }

    public void gameOver() {
        for (Cell cell : bombList) {
            if (!cell.isFlagged) {
                cell.isWall = false;
            }
        }
        for (Cell cell : cellList) {
            if (cell.isFlagged && !cell.name.equals("Bomb")) {
                cell.trueFlag = false;
            }
        }
        stop = true;
        gameStatus = "you lose";
    }

    public void gameWin() {
        int i1 = rows * cols - bombs;
        int i2 = 0;
        for (Cell cell : bombList) {
            if (!cell.isFlagged || flags_count<0) {
                return;
            }
            else gameStatus = flags_count.toString();
        }
        for (Cell cell : cellList) {

            if (!isBomb(cell) && !cell.isWall) {
                i2++;
            }
            if (i1 == i2) {
                for (Cell cell1 : bombList) {
                    cell1.isFlagged = true;
                }
            }
        }
        gameStatus = "you win";
        for (Cell cell : cellList) {
            if (!isBomb(cell)) {
                cell.isWall = false;
            }
        }
        stop = true;
    }

    public boolean isBomb(Cell cell) {
        return cell.name.equals("Bomb");
    }

    public boolean clickable(int col, int row) {
        return !getCell(col, row).isFlagged;
    }

    public void addBombs() {
        for (int i = 0; i < bombs; i++) {
            bombList.add(new Bomb(this));
        }
    }

    public void addCells() {

        addBombs();

        for (int c = 0; c < cols; c++) {
            for (int r = 0; r < rows; r++) {
                if (getBomb(c, r) != null) {
                    cellList.add(getBomb(c, r));
                } else {
                    cellList.add(new Number(this, c, r));
                }
            }
        }
    }

    public Cell getCell(int col, int row) {
        for (Cell cell : cellList) {
            if (cell.col == col && cell.row == row) {
                return cell;
            }
        }
        return null;
    }

    public Cell getBomb(int col, int row) {
        for (Cell cell : bombList) {
            if (cell.col == col && cell.row == row) {
                return cell;
            }
        }
        return null;
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;

        //Рисуем доску
        for (int c = 0; c < cols; c++) {
            for (int r = 0; r < rows; r++) {
                g2d.setColor(Color.gray);
                g2d.fillRect(c * tileSize, r * tileSize, tileSize, tileSize);
                g2d.setColor(new Color(168, 184, 194, 176));
                g2d.drawRect(c * tileSize, r * tileSize, tileSize, tileSize);
            }
        }

        //Мины
        for (Cell cell : bombList) {
            cell.paint(g2d);
        }

        for (Cell cell : cellList) {
            cell.paintNum(g2d);
        }
    }
}
