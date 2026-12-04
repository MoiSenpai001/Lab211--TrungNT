/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;

import java.util.ArrayList;
import java.util.Hashtable;

/**
 *
 * @author Tuan Tran
 */
import java.util.ArrayList;
import java.util.Hashtable;

public class FruitModel {

    private ArrayList<Fruit> listFruit;
    private Hashtable<String, Order> orders; // Đã chuyển sang dùng model Order

    public FruitModel() {
        this.listFruit = new ArrayList<>();
        this.orders = new Hashtable<>();
        generateFruit(); 
    }

    // --- CÁC NGHIỆP VỤ LIÊN QUAN ĐẾN FRUIT ---

    public void addFruit(Fruit fruit) {
        listFruit.add(fruit);
    }

    public Fruit findFruitById(String id) {
        for (Fruit f : listFruit) {
            if (f.getFruitId().equalsIgnoreCase(id)) {
                return f;
            }
        }
        return null;
    }

    public void updateFruitQuantity(String id, int quantity) {
        Fruit f = findFruitById(id);
        if (f != null) {
            f.setQuantity(quantity);
        }
    }

    public ArrayList<Fruit> getAvailableFruits() {
        ArrayList<Fruit> availableFruits = new ArrayList<>();
        for (Fruit f : listFruit) {
            if (f.getQuantity() > 0) {
                availableFruits.add(f);
            }
        }
        return availableFruits;
    }

    // --- CÁC NGHIỆP VỤ LIÊN QUAN ĐẾN ORDER ---

    public Hashtable<String, Order> getOrders() { // Trả về Hashtable chứa các Order
        return orders;
    }

    // Xử lý logic tạo key duy nhất và lưu đối tượng Order
    public void saveOrder(String customerName, ArrayList<Item> cart) {
        // Khởi tạo đối tượng Order mới
        Order newOrder = new Order(customerName, cart);
        
        String uniqueKey = customerName;
        int count = 1;
        while (orders.containsKey(uniqueKey)) {
            uniqueKey = customerName + "_" + (++count);
        }
        // Lưu Order vào Hashtable
        orders.put(uniqueKey, newOrder);
    }

    // Dữ liệu mẫu
    private void generateFruit() {
        listFruit.add(new Fruit("F01", "Cam", 2000, 3, "Hanoi"));
        listFruit.add(new Fruit("F02", "Quyt", 4000, 6, "Hanoi"));
        listFruit.add(new Fruit("F03", "Dua", 5000, 5, "Can Tho"));
        listFruit.add(new Fruit("F04", "Thang Long", 5000, 5, "Can Tho"));
        listFruit.add(new Fruit("F05", "Na", 5000, 5, "Can Tho"));
        listFruit.add(new Fruit("F06", "Hong Xiem", 5000, 5, "Can Tho"));
    }
}