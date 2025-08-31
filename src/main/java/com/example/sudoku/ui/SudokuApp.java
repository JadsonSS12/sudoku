
package com.example.sudoku.ui;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class SudokuApp extends JFrame {
    private final BackendAdapter backend = new BackendAdapter();
    private final SudokuBoardPanel boardPanel = new SudokuBoardPanel();
    private Object backendBoard = null;
    private Object[][] backendSpaces = new Object[9][9]; // [row][col] -> Space
    private final int[][] solution = new int[][]{
            {5,3,4,6,7,8,9,1,2},
            {6,7,2,1,9,5,3,4,8},
            {1,9,8,3,4,2,5,6,7},
            {8,5,9,7,6,1,4,2,3},
            {4,2,6,8,5,3,7,9,1},
            {7,1,3,9,2,4,8,5,6},
            {9,6,1,5,3,7,2,8,4},
            {2,8,7,4,1,9,6,3,5},
            {3,4,5,2,8,6,1,7,9},
    };
    private final int[][] givens = new int[][]{
            {1,1,1,0,1,0,0,0,0},
            {0,1,0,1,0,1,0,0,0},
            {0,0,0,0,0,0,0,1,0},
            {1,0,0,0,0,0,0,0,0},
            {0,0,1,0,1,0,0,0,1},
            {0,0,0,0,0,0,1,0,0},
            {0,0,0,0,0,0,0,0,0},
            {0,0,0,0,0,0,0,0,0},
            {0,0,0,0,0,0,0,0,0},
    };

    public SudokuApp() {
        super("Sudoku Swing UI");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        add(buildToolbar(), BorderLayout.NORTH);
        add(boardPanel, BorderLayout.CENTER);
        initGame();
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private JComponent buildToolbar() {
        JToolBar tb = new JToolBar();
        tb.setFloatable(false);
        JButton novo = new JButton("Novo Jogo");
        JButton limpar = new JButton("Limpar");
        JButton resolver = new JButton("Resolver");
        JButton verificar = new JButton("Verificar");

        novo.addActionListener(e -> initGame());
        limpar.addActionListener(e -> clearBoard());
        resolver.addActionListener(e -> fillSolution());
        verificar.addActionListener(e -> {
            boolean solved = boardPanel.isSolved();
            if (solved) JOptionPane.showMessageDialog(this, "Parabéns! Sudoku completo.");
            else JOptionPane.showMessageDialog(this, "Ainda não está completo.");
        });

        tb.add(novo); tb.add(limpar); tb.add(resolver); tb.add(verificar);
        tb.add(Box.createHorizontalStrut(20));
        tb.add(new JLabel(backend.isBackendAvailable() ? "Backend: OK" : "Backend: interno"));
        return tb;
    }

    private void initGame() {
        // Build board using backend classes if available; otherwise just configure UI cells
        if (backend.isBackendAvailable()) {
            buildBackendBoard();
        }
        for (int r=0;r<9;r++) {
            for (int c=0;c<9;c++) {
                SudokuCell cell = boardPanel.getCell(r,c);
                int exp = solution[r][c];
                boolean fixed = givens[r][c]==1;
                cell.setExpected(exp);
                cell.setFixed(fixed);
                if (fixed) cell.setValue(exp);
                else cell.setValue(null);
                // Sync to backend space if present
                if (backendBoard != null) {
                    Object space = backendSpaces[r][c];
                    if (fixed) backend.setSpaceActual(space, exp);
                    else backend.setSpaceActual(space, null);
                    cell.addPropertyChangeListener("cellValueChanged", evt -> {
                        Integer v = cell.getValue();
                        backend.setSpaceActual(space, v);
                    });
                }
            }
        }
    }

    private void buildBackendBoard() {
        // Build columns list of spaces (board expects columns->rows)
        List<List<Object>> columns = new ArrayList<>();
        backendSpaces = new Object[9][9];
        for (int col=0; col<9; col++) {
            List<Object> column = new ArrayList<>();
            for (int row=0; row<9; row++) {
                int exp = solution[row][col];
                boolean fixed = givens[row][col]==1;
                Object space = backend.newSpace(exp, fixed);
                backendSpaces[row][col] = space;
                column.add(space);
            }
            columns.add(column);
        }
        backendBoard = backend.newBoard(columns);
    }

    private void clearBoard() {
        boardPanel.forEachCell(cell -> { if (!cell.isFixed()) cell.setValue(null); });
        if (backendBoard != null) backend.boardReset(backendBoard);
    }

    private void fillSolution() {
        boardPanel.forEachCell(cell -> { if (!cell.isFixed()) cell.setValue(cell.getExpected()); });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SudokuApp::new);
    }
}
