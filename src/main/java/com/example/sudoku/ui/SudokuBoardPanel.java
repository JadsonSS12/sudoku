
package com.example.sudoku.ui;

import javax.swing.*;
import javax.swing.border.MatteBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class SudokuBoardPanel extends JPanel {
    private final SudokuCell[][] cells = new SudokuCell[9][9];

    public SudokuBoardPanel() {
        setLayout(new GridLayout(9,9,0,0));
        for (int r=0;r<9;r++) {
            for (int c=0;c<9;c++) {
                SudokuCell cell = new SudokuCell(r,c);
                int top = (r%3==0)?2:1;
                int left = (c%3==0)?2:1;
                int bottom = (r==8)?2:((r%3==2)?2:1);
                int right = (c==8)?2:((c%3==2)?2:1);
                cell.setBorder(new MatteBorder(top,left,bottom,right, Color.DARK_GRAY));
                add(cell);
                cells[r][c] = cell;
            }
        }
    }

    public SudokuCell getCell(int row, int col) { return cells[row][col]; }

    public void forEachCell(java.util.function.Consumer<SudokuCell> consumer) {
        for (int r=0;r<9;r++) for (int c=0;c<9;c++) consumer.accept(cells[r][c]);
    }

    public boolean isSolved() {
        for (int r=0;r<9;r++) for (int c=0;c<9;c++) {
            SudokuCell cell = cells[r][c];
            if (cell.getExpected()==null) return false;
            if (cell.getValue()==null || !cell.getValue().equals(cell.getExpected())) return false;
        }
        return true;
    }
}
