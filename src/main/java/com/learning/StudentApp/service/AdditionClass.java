package com.learning.StudentApp.service;

import org.springframework.beans.factory.annotation.Autowired;

public class AdditionClass {

    @Autowired
    private Add5Class add5;

    public int addTwoNumbers(Integer i, Integer i1) {
        if(i == null || i1 == null) {
            throw new IllegalArgumentException("Invalid Arguments passed");
        }
        int result = i + i1;
        result = add5.add5(result);
        return result;
    }


}
