package org.example.view;

import lombok.Setter;
import org.example.controller.Controller;
import org.example.controller.action.AppAction;
import org.example.model.factory.ShapeState;
import org.example.model.factory.ShapeType;
import org.example.view.menu.*;
import org.example.controller.state.UndoMachine;

import javax.swing.*;
import java.awt.*;
import java.net.URL;
import java.util.ArrayList;

public class MenuCreator {
    private static MenuCreator instanse;
    @Setter
    private ShapeState shapeState;
    @Setter
    private Controller controller;
    private JRadioButtonMenuItem squareItem;
    private JRadioButtonMenuItem circleItem;
    private JRadioButtonMenuItem fillItem, noFillItem;
    private JRadioButtonMenuItem drawItem;
    private JRadioButtonMenuItem moveItem;
    private JRadioButtonMenuItem rgbItem;
    private UndoMachine undoMachine;

    private MenuCreator() {

    }

    public static MenuCreator getInstanse() {
        synchronized (MenuCreator.class) {
            if (instanse == null) {
                instanse = new MenuCreator();
            }
            return instanse;
        }
    }

    public JMenuBar createMenu() {
        JMenuBar jMenuBar = new JMenuBar();
        JMenu shapeMenu = createShapeMenu();
        jMenuBar.add(shapeMenu);

        JMenu colorMenu = createColorMenu();
        jMenuBar.add(colorMenu);

        JMenu FillMenu = createFillMenu();
        jMenuBar.add(FillMenu);

        JMenu actionMenu = createActionMenu();
        jMenuBar.add(actionMenu);

        return jMenuBar;
    }

    public JToolBar createToolBar(int orientation) {
        ArrayList<Action> actionArrayList = createToolBarItems();
        JToolBar jToolBar = new JToolBar(orientation);
        actionArrayList.forEach(jToolBar::add);

        return jToolBar;
    }

    public void setUndoMachine(UndoMachine undoMachine) {
        this.undoMachine = undoMachine;
    }

    private ArrayList<Action> createToolBarItems() {
        ArrayList<Action> menuItems = new ArrayList<>();

        URL rgbUrl = getClass().getClassLoader().getResource("ico/color_16x16.png");
        ImageIcon rgbIco = rgbUrl == null ? null : new ImageIcon(rgbUrl);
        AppCommand rgbCommand = new SwitchColor(shapeState, false, Color.BLACK, rgbItem);
        menuItems.add(new CommandActionListener("Выбор цвета", rgbIco, rgbCommand));

        URL drawUrl = getClass().getClassLoader().getResource("ico/draw_16x16.png");
        ImageIcon drawIco = drawUrl == null ? null : new ImageIcon(drawUrl);
        AppCommand drawCommand = new SwitchAction(controller, SwitchAction.ActionType.DRAW, drawItem);
        menuItems.add(new CommandActionListener("Рисовать", drawIco, drawCommand));

        URL moveUrl = getClass().getClassLoader().getResource("ico/move_16x16.png");
        ImageIcon moveIco = moveUrl == null ? null : new ImageIcon(moveUrl);
        AppCommand moveCommand = new SwitchAction(controller, SwitchAction.ActionType.MOVE, moveItem);
        menuItems.add(new CommandActionListener("Перемещать", moveIco, moveCommand));

        URL fillUrl = getClass().getClassLoader().getResource("ico/fill_16x16.png");
        ImageIcon fillIco = fillUrl == null ? null : new ImageIcon(fillUrl);
        AppCommand fillCommand = new SwitchFill(true, shapeState, fillItem, noFillItem);
        menuItems.add(new CommandActionListener("С Заливкой", fillIco, fillCommand));

        URL noFillUrl = getClass().getClassLoader().getResource("ico/no_fill_16x16.png");
        ImageIcon noFillIco = noFillUrl == null ? null : new ImageIcon(noFillUrl);
        AppCommand noFillCommand = new SwitchFill(false, shapeState, fillItem, noFillItem);
        menuItems.add(new CommandActionListener("Без Заливки", noFillIco, noFillCommand));

        URL recUrl = getClass().getClassLoader().getResource("ico/rectangular_16x16.png");
        ImageIcon recIco = recUrl == null ? null : new ImageIcon(recUrl);
        AppCommand shapeCommand = new SwitchShape(shapeState,ShapeType.RECTANGULAR_SHAPE, squareItem);
        menuItems.add(new CommandActionListener("Квадрат", recIco, shapeCommand));

        URL ellUrl = getClass().getClassLoader().getResource("ico/ellipse_16x16.png");
        ImageIcon ellIco = ellUrl == null ? null : new ImageIcon(ellUrl);
        AppCommand shapestate = new SwitchShape(shapeState,ShapeType.ELLIPSE_SHAPE, circleItem);
        menuItems.add(new CommandActionListener("Круг", ellIco, shapestate));

        URL undoUrl = getClass().getClassLoader().getResource("ico/undo_16x16.png");
        ImageIcon undoIco = undoUrl == null ? null : new ImageIcon(undoUrl);
        AppCommand undoCommand = new SwichUndo(undoMachine);
        CommandActionListener undoAction = new CommandActionListener("Отменить", undoIco, undoCommand);

        URL redoUrl = getClass().getClassLoader().getResource("ico/redo_16x16.png");
        ImageIcon redoIco = redoUrl == null ? null : new ImageIcon(redoUrl);
        AppCommand redoCommand = new SwitchRedo(undoMachine);
        CommandActionListener redoAction = new CommandActionListener("Повторить", redoIco, redoCommand);

        menuItems.add(undoAction);
        menuItems.add(redoAction);

        undoMachine.setButtons(undoAction,redoAction);

        return menuItems;
    }

    private JMenu createFillMenu() {
        ButtonGroup group = new ButtonGroup();
        JMenu fillMenu = new JMenu("Заливка");

        fillItem = new JRadioButtonMenuItem("С заливкой", true);
        noFillItem = new JRadioButtonMenuItem("Без заливки", true);
        fillItem.addActionListener(new CommandActionListener(new SwitchFill(true, shapeState, fillItem, noFillItem)));
        noFillItem.addActionListener(new CommandActionListener(new SwitchFill(false, shapeState, fillItem, noFillItem)));
        fillMenu.add(fillItem);
        group.add(fillItem);

        fillMenu.add(noFillItem);
        group.add(noFillItem);

        return fillMenu;
    }

    private JMenu createColorMenu() {
        ButtonGroup group = new ButtonGroup();
        JMenu shapeMenu = new JMenu("Цвет");

        JRadioButtonMenuItem redItem = new JRadioButtonMenuItem("Красный", true);
        redItem.addActionListener(action -> shapeState.setColor(Color.RED));
        shapeMenu.add(redItem);
        group.add(redItem);

        JRadioButtonMenuItem blueItem = new JRadioButtonMenuItem("Синий", true);
        blueItem.addActionListener(action -> shapeState.setColor(Color.BLUE));
        shapeMenu.add(blueItem);
        group.add(blueItem);

        rgbItem = new JRadioButtonMenuItem("Выбор цвета");
        rgbItem.addActionListener(action -> shapeState.setColor(JColorChooser.showDialog(null, "Выбор цвета", Color.BLACK)));
        shapeMenu.add(rgbItem);
        group.add(rgbItem);

        return shapeMenu;
    }

    private JMenu createShapeMenu() {
        ButtonGroup group = new ButtonGroup();
        JMenu shapeMenu = new JMenu("Фигура");

        squareItem = new JRadioButtonMenuItem("Прямоугольник", true);
        circleItem = new JRadioButtonMenuItem("Круг", true);
        squareItem.addActionListener(new CommandActionListener(new SwitchShape(shapeState, ShapeType.RECTANGULAR_SHAPE, squareItem)));
        circleItem.addActionListener(new CommandActionListener(new SwitchShape(shapeState, ShapeType.ELLIPSE_SHAPE, circleItem)));

        shapeMenu.add(squareItem);
        shapeMenu.add(circleItem);
        group.add(squareItem);
        group.add(circleItem);

        return  shapeMenu;
    }
    private JMenu createActionMenu() {
        ButtonGroup group = new ButtonGroup();
        JMenu actionMenu = new JMenu("Действие");

        JRadioButtonMenuItem drawItem = new JRadioButtonMenuItem("Рисовать", true);
        drawItem.addActionListener(action -> controller.switchActionDraw());
        actionMenu.add(drawItem);
        group.add(drawItem);

        moveItem = new JRadioButtonMenuItem("Перемещать");
        moveItem.addActionListener(new CommandActionListener(
                new SwitchAction(controller, SwitchAction.ActionType.MOVE, moveItem)));
        actionMenu.add(moveItem);
        group.add(moveItem);

        return actionMenu;
    }
}
