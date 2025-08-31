
package com.example.sudoku.ui;

import javax.swing.*;
import java.lang.reflect.*;
import java.util.*;

@SuppressWarnings("unchecked")
public class BackendAdapter {
    private final boolean backendAvailable;
    private Class<?> spaceClass;
    private Class<?> boardClass;

    public BackendAdapter() {
        boolean ok;
        try {
            spaceClass = Class.forName("br.com.dio.model.Space");
            boardClass = Class.forName("br.com.dio.model.Board");
            ok = true;
        } catch (Throwable t) {
            ok = false;
        }
        backendAvailable = ok;
    }

    public boolean isBackendAvailable() { return backendAvailable; }

    public Object newSpace(int expected, boolean fixed) {
        if (!backendAvailable) return null;
        try {
            Constructor<?> c = spaceClass.getDeclaredConstructor(int.class, boolean.class);
            c.setAccessible(true);
            return c.newInstance(expected, fixed);
        } catch (Throwable t) {
            JOptionPane.showMessageDialog(null, "Falha criando Space do backend: " + t, "Erro", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }

    public Object newBoard(java.util.List<java.util.List<Object>> columns) {
        if (!backendAvailable) return null;
        try {
            Constructor<?> c = boardClass.getDeclaredConstructor(List.class);
            c.setAccessible(true);
            return c.newInstance(columns);
        } catch (Throwable t) {
            JOptionPane.showMessageDialog(null, "Falha criando Board do backend: " + t, "Erro", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }

    public Integer getSpaceActual(Object space) {
        if (!backendAvailable) return null;
        try {
            Method m = spaceClass.getDeclaredMethod("getActual");
            Object r = m.invoke(space);
            return (Integer) r;
        } catch (Throwable t) { return null; }
    }

    public Integer getSpaceExpected(Object space) {
        if (!backendAvailable) return null;
        try {
            Method m = spaceClass.getDeclaredMethod("getExpected");
            Object r = m.invoke(space);
            return (Integer) r;
        } catch (Throwable t) { return null; }
    }

    public boolean isSpaceFixed(Object space) {
        if (!backendAvailable) return false;
        try {
            Method m = spaceClass.getDeclaredMethod("isFixed");
            Object r = m.invoke(space);
            return (Boolean) r;
        } catch (Throwable t) { return false; }
    }

    public void setSpaceActual(Object space, Integer value) {
        if (!backendAvailable) return;
        try {
            Method m = spaceClass.getDeclaredMethod("setActual", Integer.class);
            m.invoke(space, value);
        } catch (Throwable t) { /* ignore */ }
    }

    public void clearSpace(Object space) {
        if (!backendAvailable) return;
        try {
            Method m = spaceClass.getDeclaredMethod("clearSpace");
            m.invoke(space);
        } catch (Throwable t) { /* ignore */ }
    }

    public void boardReset(Object board) {
        if (!backendAvailable) return;
        try {
            Method m = boardClass.getDeclaredMethod("reset");
            m.invoke(board);
        } catch (Throwable t) { /* ignore */ }
    }

    public boolean boardFinished(Object board) {
        if (!backendAvailable) return false;
        try {
            Method m = boardClass.getDeclaredMethod("gameIsFinished");
            Object r = m.invoke(board);
            return (Boolean) r;
        } catch (Throwable t) { return false; }
    }
}
