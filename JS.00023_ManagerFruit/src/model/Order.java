/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;

/**
 *
 * @author Tuan Tran
 */
import java.util.ArrayList;

public class Order {
    private String customerName;
    private ArrayList<Item> items;
    private double total;

    public Order(String customerName, ArrayList<Item> items) {
        this.customerName = customerName;
        this.items = items;
        this.total = calculateTotal();
    }

    private double calculateTotal() {
        double sum = 0;
        for (Item item : items) {
            sum += item.getPrice() * item.getQuantity();
        }
        return sum;
    }

    // Các hàm lấy giá trị (Getters)
    public String getCustomerName() { return customerName; }
    public ArrayList<Item> getItems() { return items; }
    public double getTotal() { return total; }
}
