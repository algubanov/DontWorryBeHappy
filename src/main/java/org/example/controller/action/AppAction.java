package org.example.controller.action;

import java.awt.*;

public interface AppAction {
    void mousePressed(Point point);
    void mouseDragged (Point point);

    boolean mouseReleased(Point point);
    void execute();
    void unexecute();
}
