package main;

import controller.MatrixController;
import view.MatrixView;

public class Main {

    public static void main(String[] args) {
        MatrixView view = new MatrixView();
        MatrixController controller = new MatrixController(view);
        controller.run();
    }
}