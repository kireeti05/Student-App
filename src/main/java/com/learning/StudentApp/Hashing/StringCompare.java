package com.learning.StudentApp.Hashing;

public class StringCompare {

    public static void main(String[] args){
        String str1 = "Kireeti";
        String str2 = " Nunna";
        String str3 = "Kireeti Nunna";
        System.out.println(str1+str2);
        if((str1+str2).equals(str3)){
            System.out.println("True");
        }else{
            System.out.println("False");
        }
    }
}
