package Comparing;

import java.util.Comparator;

public class Department {
    String department;
    int employees;

    public Department(String department, int employees) {
        this.department = department;
        this.employees = employees;
    }

    @Override
    public String toString() {
        return "Department{" +
                "department='" + department + '\'' +
                ", employees=" + employees +
                '}';
    }
}
