package oops;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Student s = new Student("Shviam", 10, 90);
        Student s1 = new Student("Sham", 101, 99);

        Teacher t = new Teacher("Madhvi", 10, "Bio");
        Teacher t1 = new Teacher("Aradhya", 11, "Chemistry");

        ArrayList<Person> persons = new ArrayList<>();
        persons.add(s);
        persons.add(s1);
        persons.add(t);
        persons.add(t1);

        for (Person p : persons) {
            System.out.println(p.getName() + " - " + p.getRole()); 
        }

    }
}
