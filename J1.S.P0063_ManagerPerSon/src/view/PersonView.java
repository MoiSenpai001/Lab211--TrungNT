package view;

import controller.ManagerPerSon;
import java.util.ArrayList;
import model.Person;
import utils.Validator;

/**
 *
 * @author Tuan Tran
 */
public class PersonView {

    // Nhập thông tin cho 1 Person từ bàn phím sử dụng Validator
    public Person inputPerson() {
        System.out.println("Input Information of Person");

        String name = Validator.getString(
                "Please input name: ",
                "Invalid! Input does not match the required format.",
                "[A-Za-z\\s]+");

        String address = Validator.getString(
                "Please input address: ",
                "Invalid! Input does not match the required format.",
                "[A-Za-z0-9\\s]+");

        double salary = Validator.getDouble(
                "Please input salary: ",
                "Salary must be greater than zero",
                "You must input digit",
                0.000001, Double.MAX_VALUE);

        return new Person(name, address, salary);
    }

    // Hiển thị danh sách Person ra màn hình
    public void display(ManagerPerSon manager) {
        ArrayList<Person> list = manager.getList();
        for (Person person : list) {
            System.out.println("Information of Person you have entered:");
            System.out.println(person.toString());
        }
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}