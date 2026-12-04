package main;

import controller.ManagerPerSon;
import model.Person;
import view.PersonView;

/**
 *
 * @author win
 */
public class Main {

    public static void main(String[] args) {
        ManagerPerSon manager = new ManagerPerSon();
        PersonView view = new PersonView();

        view.displayMessage("====Management Person programer====");
        
        // Nhập 3 Person theo logic ban đầu của đề bài
        for (int i = 0; i < 3; i++) {
            Person person = view.inputPerson();
            manager.addPerson(person);
        }

        // Sắp xếp theo lương
        manager.sortBySalary();

        // Hiển thị kết quả ra màn hình thông qua View
        view.display(manager);
    }
}