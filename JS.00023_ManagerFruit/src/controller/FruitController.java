/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import java.util.ArrayList;
import model.Fruit;
import model.FruitModel;
import model.Item;
import view.FruitView;

public class FruitController {

    private FruitModel model;
    private FruitView view;

    public FruitController() {
        this.model = new FruitModel();
        this.view = new FruitView();   
    }

    public FruitModel getModel() {
        return model;
    }

    public void createFruit() {
        while (true) {
            String id = view.inputFruitId();
            Fruit existing = model.findFruitById(id);

            if (existing != null) {
                System.out.println("ID already exists! Current quantity: " + existing.getQuantity());
                if (existing.getQuantity() == 0 && view.inputContinue("This fruits are out of stock! "
                        + "Do you want to update quantity: (Y/N): ")) {
                    int newQuantity = view.inputQuantity();
                    model.updateFruitQuantity(id, newQuantity); 
                }
            } else {
                String name = view.inputFruitName();
                double price = view.inputPrice();
                int quantity = view.inputQuantity();
                String origin = view.inputOrigin();
                
                model.addFruit(new Fruit(id, name, price, quantity, origin)); 
            }

            if (!view.inputContinue("Do you want to continue (Y/N): ")) {
                break;
            }
        }
    }

    public void shopping() {
        ArrayList<Fruit> availableFruits = model.getAvailableFruits();

        if (availableFruits.isEmpty()) {
            System.out.println("Sorry, all fruits are out of stock!");
            return;
        }

        ArrayList<Item> cart = new ArrayList<>();
        while (true) {
            view.displayListFruit(availableFruits);
            int itemNo = view.inputItemSelection(availableFruits.size());

            if (itemNo == 0) {
                break;
            }

            Fruit selectedFruit = availableFruits.get(itemNo - 1);
            System.out.println("You selected: " + selectedFruit.getFruitName());

            int quantity = view.inputQuantity();

            if (quantity > selectedFruit.getQuantity()) {
                System.out.println("Not enough stock! Max available: " + selectedFruit.getQuantity());
            } else {
                selectedFruit.setQuantity(selectedFruit.getQuantity() - quantity);
                cart.add(new Item(selectedFruit.getFruitId(), selectedFruit.getFruitName(), quantity, selectedFruit.getPrice()));

                if (selectedFruit.getQuantity() == 0) {
                    availableFruits.remove(selectedFruit);
                }
            }

            if (availableFruits.isEmpty() || !view.inputContinue("You want to continue (Y/N): ")) {
                break;
            }
        }

        if (!cart.isEmpty()) {
            view.displayOrder(cart);
            String customerName = view.inputCustomerName();
            
            // Controller truyền Data cho Model xử lý tạo Order
            model.saveOrder(customerName, cart);
            System.out.println("Order saved successfully!");
        }
    }
}