package Comparing;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Test {
    public static void main(String[] args){
        Employee emp1 = new Employee("Kevin",24);
        Employee emp2 = new Employee("Sam",54);
        Employee emp3 = new Employee("John",29);

        List<Employee> list = new ArrayList<Employee>();
        list.add(emp1);
        list.add(emp2);
        list.add(emp3);
        System.out.println(list);

        Collections.sort(list);
        System.out.println(list);
    }
}
