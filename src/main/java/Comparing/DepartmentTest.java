package Comparing;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class DepartmentTest {
    public static void main(String[] args){
        Department d1 = new Department("Engineering",50);
        Department d2 = new Department("HR",23);
        Department d3 = new Department("Finance",32);
        Department d4 = new Department("Automation",23);

        List<Department> list = new ArrayList<>();
        list.add(d1);
        list.add(d2);
        list.add(d3);
        list.add(d4);

        Collections.sort(list, new DepartmentComparator());

        System.out.println(list);
    }
}
