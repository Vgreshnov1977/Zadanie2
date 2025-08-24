package ru.greshnov.pro;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class MainApp {
    public static void main(String[] args) {
        ArrayList<Employee> employees = Employee.lstImployee();
        String str7 = "Давай скорее скорее изучать Java, потом будем писать на ней правильно и красиво!";

        System.out.println("first = " + Meth.first(Arrays.asList(null, "", "ABC", "ABC", "QQ")));
        System.out.println("second = " + Meth.second(Arrays.asList("ABC", "CDE", "EE")));
        System.out.println("third = " + Meth.third(Arrays.asList("ABC", "CDEF", "EE")));
        System.out.println("fourth = " + Meth.fourth(Arrays.asList(5, 2, 10, 9, 4, 3, 10, 1, 13)));
        System.out.println("fifth = " + Meth.fifth(employees));
        System.out.println("sixth = " + Meth.sixth(employees));
        System.out.println("seventh = " + Meth.seventh(str7));
        System.out.println("eighth = " + Meth.eighth(Arrays.asList("Мама мыла Окно, окно было довольно", "кровать")));


    }

}
