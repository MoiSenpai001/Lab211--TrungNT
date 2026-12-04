package controller;

import java.util.ArrayList;
import java.util.Collections;
import model.Person;

/**
 *
 * @author win
 */
public class ManagerPerSon {

    private ArrayList<Person> list = new ArrayList<>();

    public void addPerson(Person person) {
        list.add(person);
    }

    public void sortBySalary() {
        Collections.sort(list);
    }

    public ArrayList<Person> getList() {
        return list;
    }
}