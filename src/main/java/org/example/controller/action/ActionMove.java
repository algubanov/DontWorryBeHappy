package org.example.controller.action;

import org.example.model.Model;
import org.example.model.MyShape;

import java.awt.*;

public class ActionMove implements AppAction {
    private final Model model;
    private MyShape movingShape;
    private Point lastPoint;
    private double total1Dx;
    private double total1Dy;

    public ActionMove(Model model) {
        this.model = model;
    }

    @Override
    public void mousePressed(Point point) {
        movingShape = model.findShape(point);
        lastPoint = point;
        total1Dx = 0;
        total1Dy = 0;
    }

    @Override
    public void mouseDragged(Point point) {
        if (movingShape != null && lastPoint != null) {
            double dx = point.getX() - lastPoint.getX();
            double dy = point.getY() - lastPoint.getY();
            model.moveShape(movingShape, dx, dy);
            total1Dx += dx;
            total1Dy += dy;
            lastPoint = point;
        }
    }

    @Override
    public boolean mouseReleased(Point point) {
        mouseDragged(point);

        return movingShape != null && (total1Dx != 0 || total1Dy != 0);
    }
    
    @Override
    public  void execute() {
        model.moveShape(movingShape, total1Dx, total1Dy);
    }

    @Override
    public  void unexecute() {
        model.moveShape(movingShape, -total1Dx, -total1Dy);
    }
}
