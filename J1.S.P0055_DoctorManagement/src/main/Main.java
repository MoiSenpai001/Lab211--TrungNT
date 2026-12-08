/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main;

import controller.DoctorController;

/**
 *
 * @author win
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        DoctorController doctorController = new DoctorController(); // khởi tạo đối tượng điều khiển chính
        doctorController.run(); // chạy vòng lặp menu chương trình
    }

}
