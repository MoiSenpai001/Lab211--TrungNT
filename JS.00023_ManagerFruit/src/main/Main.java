/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main;

import controller.FruitController;
import view.FruitView;

/**
 *
 * @author win
 */
public class Main {

    public static void main(String[] args) {
        FruitController controller = new FruitController();
          FruitView view = new FruitView();
        while (true) {
            view.displayMenu();
            int choice = view.getMenuChoice();
            switch (choice) {
                case 1:
                    controller.createFruit();
                    break;
                case 2:
                    view.displayAllOrders(controller.getModel().getOrders());
                    break;
                case 3:
                    controller.shopping();
                    break;
                case 4:
                    return;
            }
        }
    }
}
