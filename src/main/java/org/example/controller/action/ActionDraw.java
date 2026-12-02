package org.example.controller.action;

import org.example.model.Model;
import org.example.model.MyShape;
import org.example.model.factory.ShapeFactory;
import org.example.model.factory.ShapeState;

import java.awt.*;

public class ActionDraw implements AppAction {
    private Point firstPoint;
    private Point secondPoint;
    private Model model;
    private ShapeFactory shapeFactory;
    private ShapeState shapeState;
    private MyShape shape;

    public ActionDraw(Model model, ShapeState shapeState) {
        this.model = model;
        this.shapeState = shapeState;
        shapeFactory = ShapeFactory.getInstanse();
    }

    @Override
    public void mousePressed(Point point) {
        firstPoint = point;
        shape = shapeFactory.createShape(shapeState);
        shape.setFrame(point, point);
        model.setDrawableShape(shape);
        execute();
    }

    @Override
    public void mouseDragged(Point point) {
        secondPoint = point;
        model.changeShape(firstPoint, secondPoint);
    }

    @Override
    public boolean mouseReleased(Point point) {
        mouseDragged(point);

        if (firstPoint.equals(point)) {
            unexecute();
            return false;
        }

        return true;
    }

    @Override
    public void execute() {
        model.addShape(shape);
    }

    @Override
    public void unexecute() {
        model.removeShape(shape);
    }
}
