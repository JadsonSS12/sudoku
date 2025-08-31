
package com.example.sudoku.ui;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class SudokuCell extends JTextField {
    private final int row;
    private final int col;
    private boolean fixed;
    private Integer expected;
    private Integer value;

    public SudokuCell(int row, int col) {
        super("");
        this.row = row;
        this.col = col;
        setHorizontalAlignment(JTextField.CENTER);
        setFont(getFont().deriveFont(Font.BOLD, 20f));
        setPreferredSize(new Dimension(48, 48));
        setBorder(new LineBorder(Color.GRAY, 1));
        setToolTipText("[" + col + "," + row + "]");
        addKeyListener(new KeyAdapter() {
            @Override public void keyTyped(KeyEvent e) {
                char ch = e.getKeyChar();
                if (ch == KeyEvent.VK_BACK_SPACE || ch == KeyEvent.VK_DELETE) return;
                if (ch < '1' || ch > '9') {
                    e.consume();
                }
            }
            @Override public void keyReleased(KeyEvent e) {
                if (fixed) return;
                String t = getText().trim();
                if (t.isEmpty()) {
                    value = null;
                } else {
                    try { value = Integer.parseInt(t.substring(t.length()-1)); }
                    catch (Exception ex) { value = null; }
                }
                updateErrorState();
                firePropertyChange("cellValueChanged", 0, 1);
            }
        });
    }

    private void updateErrorState() {
        boolean error = (value != null && expected != null && !value.equals(expected));
        setForeground(error ? Color.RED : Color.BLACK);
    }

    public void setFixed(boolean fixed) {
        this.fixed = fixed;
        setEditable(!fixed);
        setBackground(fixed ? new Color(235,235,235) : Color.WHITE);
    }

    public void setExpected(Integer expected) {
        this.expected = expected;
        updateErrorState();
    }

    public void setValue(Integer v) {
        this.value = v;
        setText(v == null ? "" : String.valueOf(v));
        updateErrorState();
    }

    public Integer getValue() { return value; }
    public Integer getExpected() { return expected; }
    public boolean isFixed() { return fixed; }
    public int getRow() { return row; }
    public int getCol() { return col; }
}
