package org.example.controller.state;

import org.example.controller.action.AppAction;

import java.util.LinkedList;

import org.example.view.menu.CommandActionListener;
public class UndoMachine {
    private UndoRedoState undoRedoState;

    private CommandActionListener undoActionListener;
    private CommandActionListener redoActionListener;
    private boolean busy;

    public UndoMachine() {
        LinkedList<AppAction> undoList = new LinkedList<>();
        LinkedList<AppAction> redoList = new LinkedList<>();
        undoRedoState = new StateDisableUndoDisableRedo(undoList, redoList);
    }

    public void executeRedo() {
        if (!busy) {
            undoRedoState = undoRedoState.redo();
        }
    }

    public void executeUndo() {
        if (!busy) {
            undoRedoState = undoRedoState.undo();
        }
    }

    public boolean isEnableUndo() {
        return !busy && !undoRedoState.getUndoActivityList().isEmpty();
    }


    public boolean isEnableRedo() {
        return !busy && !undoRedoState.getRedoActivityList().isEmpty();
    }

    public void add(AppAction action) {
        undoRedoState.clearHistory();
        undoRedoState.addAction(action);
        undoRedoState = new StateEnableUndoDisableRedo(undoRedoState.getUndoActivityList(), undoRedoState.getRedoActivityList());
        updateButtons();
    }
    public void setButtons(CommandActionListener undoActionListener, CommandActionListener redoActionListener) {
        this.undoActionListener = undoActionListener;
        this.redoActionListener = redoActionListener;

        updateButtons();
    }

    public void updateButtons() {
        if (undoActionListener != null) {
            undoActionListener.setEnabled(isEnableUndo());
        }
        if (redoActionListener != null) {
            redoActionListener.setEnabled(isEnableRedo());
        }
    }
    public  void setBusy(boolean busy) {
        this.busy = busy;
        updateButtons();
    }
}
