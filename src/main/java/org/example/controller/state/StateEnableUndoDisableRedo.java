package org.example.controller.state;

import org.example.controller.action.AppAction;

import java.util.LinkedList;

public class StateEnableUndoDisableRedo extends UndoRedoState {

    protected StateEnableUndoDisableRedo(LinkedList<AppAction> undoActivityList, LinkedList<AppAction> redoActivity) {
        super(undoActivityList, redoActivity);
    }

    @Override
    public UndoRedoState undo() {
        LinkedList<AppAction> undoActivitiList = getUndoActivityList();
        LinkedList<AppAction> redoActivitiList = getRedoActivityList();

        AppAction action = undoActivitiList.pollLast();

        if (action != null) {
            redoActivitiList.add(action);
            action.unexecute();
        }

        if (undoActivitiList.isEmpty()) {
            return new StateDisableUndoEnableRedo(undoActivitiList, redoActivitiList);
        }

        return new StateEnableUndoEnableRedo(undoActivitiList, redoActivitiList);
    }

    @Override
    public UndoRedoState redo() {
        return this;
    }
}
