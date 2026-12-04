package controller;

import java.util.ArrayList;
import java.util.List;
import model.Circle;
import model.Rectangle;
import model.Shape;
import model.Triangle;
import view.ShapeView;

public class Controller {

    private final List<Shape> list;
    private final ShapeView view;

    public Controller(ShapeView view) {
        this.list = new ArrayList<>();
        this.view = view;
    }

    public void add() {
        view.showHeader();

        double width = view.inputRectangleWidth();
        double length = view.inputRectangleLength(width);
        Shape rectangle = new Rectangle(width, length);

        double radius = view.inputCircleRadius();
        Shape circle = new Circle(radius);

        double sideA;
        double sideB;
        double sideC;
        boolean isTriangle;
        do {
            sideA = view.inputTriangleSide("A");
            sideB = view.inputTriangleSide("B");
            sideC = view.inputTriangleSide("C");
            isTriangle = sideA + sideB > sideC && sideA + sideC > sideB && sideB + sideC > sideA;
            if (!isTriangle) {
                view.displayMessage("Sum of two side must be more than side remaining! Try again");
            }
        } while (!isTriangle);
        Shape triangle = new Triangle(sideA, sideB, sideC);

        list.add(rectangle);
        list.add(circle);
        list.add(triangle);
    }

    public void display() {
        view.displayShapes(list);
    }
}