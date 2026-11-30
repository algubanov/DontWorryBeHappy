package org.example.controller.state;

import org.example.controller.action.AppAction;

import java.util.LinkedList;

public class StateEnableUndoEnableRedo extends UndoRedoState {

    protected StateEnableUndoEnableRedo(LinkedList<AppAction> undoActivityList, LinkedList<AppAction> redoActivity) {
        super(undoActivityList, redoActivity);
    }

    @Override
    public UndoRedoState undo() {
        //TODO: Определить
        LinkedList<AppAction> undoActivityList = getUndoActivityList();
        LinkedList<AppAction> redoActivityList = getRedoActivityList();
        AppAction action = undoActivityList.pollLast();
        if (action != null) {
            redoActivityList.add(action);
            action.unexecute();
        }
        if (undoActivityList.size() == 0) {
            return new StateDisableUndoEnableRedo(getUndoActivityList(), getRedoActivityList());
        } else return this;
    }

    @Override
    public UndoRedoState redo() {
        LinkedList<AppAction> undoActivitiList = getUndoActivityList();
        LinkedList<AppAction> redoActivitiList = getRedoActivityList();

        AppAction action = redoActivitiList.pollLast();

        if (action != null) {
            undoActivitiList.add(action);
            action.execute();
        }
        if (redoActivitiList.isEmpty()) {
            return new StateEnableUndoEnableRedo(undoActivitiList, redoActivitiList);
        }
        return this;
    }
}
