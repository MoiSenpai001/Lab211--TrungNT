package view;

import java.util.List;
import model.Shape;
import utils.Validator;

public class ShapeView {

    public void showHeader() {
        System.out.println("=====Calculator Shape Program=====");
    }

    public double inputRectangleWidth() {
        return Validator.getDouble(
                "Please input side width of Rectangle: ",
                "Please enter number >0",
                "Invalid!",
                Double.MIN_VALUE, Double.MAX_VALUE);
    }

    public double inputRectangleLength(double width) {
        return Validator.getDouble(
                "Please input side length of Rectangle: ",
                "Please enter number >= " + width,
                "Invalid!",
                width, Double.MAX_VALUE);
    }

    public double inputCircleRadius() {
        return Validator.getDouble(
                "Please input radius of Circle: ",
                "Please enter number >0",
                "Invalid!",
                Double.MIN_VALUE, Double.MAX_VALUE);
    }

    public double inputTriangleSide(String sideName) {
        return Validator.getDouble(
                "Please input side " + sideName + " of Triangle: ",
                "Please enter number >0",
                "Invalid!",
                Double.MIN_VALUE, Double.MAX_VALUE);
    }

    public void displayShapes(List<Shape> shapes) {
        for (Shape shape : shapes) {
            shape.printResult();
        }
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}