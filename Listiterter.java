package com.mr360.Array;

import java.util.ArrayList;
import java.util.ListIterator;

public class Listiterter {

    public static void main(String[] args) {
        ArrayList a1 = new ArrayList();
        a1.add(30);
        a1.add(20);
        a1.add(10);
        a1.add(40);
        a1.add(50);
        System.out.println
                ("a1"+a1
        );
        ListIterator li =a1.listIterator();
        while
        (li.hasNext());
        System.out.println(li.next());
        while (li.hasPrevious());
        System.out.println(li.previous());

        ArrayList a2 = new ArrayList(a1);
        System.out.println(a2);

    ListIterator li2 = a2.listIterator();
    while(li2.hasPrevious());
        System.out.println(li2.previous());


    }
}
