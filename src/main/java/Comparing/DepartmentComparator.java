package Comparing;

import java.util.Comparator;

public class DepartmentComparator implements Comparator<Department> {

    @Override
    public int compare(Department d1, Department d2){
        if(d1.employees != d2.employees){
            return Integer.compare(d1.employees, d2.employees);
        }
        return d1.department.compareTo(d2.department);
    }
}
