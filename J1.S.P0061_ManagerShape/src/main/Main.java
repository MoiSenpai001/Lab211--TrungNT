package main;

import controller.Controller;
import view.ShapeView;

public class Main {

    public static void main(String[] args) {
        ShapeView view = new ShapeView();
        Controller controller = new Controller(view);
        controller.add();
        controller.display();
    }
}