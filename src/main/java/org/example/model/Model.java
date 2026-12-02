package org.example.model;

import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.List;
import java.util.Observable;

public class Model extends Observable {

    public void setShapeList(List<MyShape> shapeList) {
        this.shapeList = shapeList;
    }

    private MyShape drawableShape;
    private List<MyShape> shapeList;
    private Model shape;

    public Model() {
        this.shapeList = new ArrayList<>();
    }
    public void addShape(MyShape shape) {
        shapeList.add(shape);
        setChanged();
        notifyObservers();
    }

    public void removeShape(MyShape shape) {
        shapeList.remove(shape);

        if (drawableShape == shape) {
            drawableShape = null;
        }

        setChanged();
        notifyObservers();
    }

    public void setMyShape(MyShape myShape) {
        this.drawableShape = myShape;
    }

    public void changeShape(Point2D x, Point2D y) {
        drawableShape.setFrame(x, y);
        this.setChanged();
        this.notifyObservers();
    }

    public MyShape findShape(Point point) {
        return shapeList.stream().filter(p -> p.contains(point))
                .findFirst()
                .orElse(null);
    }

    public void moveShape(MyShape shape, double dx, double dy) {
        shape.translate(dx, dy);
        this.setChanged();
        this.notifyObservers();
    }

    public void draw(Graphics2D g) {
       shapeList.forEach(shape -> shape.draw(g));
        }

    public void setDrawableShape(MyShape shape) {
        drawableShape = shape;
    }
}
