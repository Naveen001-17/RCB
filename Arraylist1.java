package com.mr360.Array;

import java.util.ArrayList;

public class Arraylist1 {

    public static void main(String[] args) {
      ArrayList a1 = new ArrayList();
      a1.add(10);
      a1.add(2.3);
      a1.add(20);
        System.out.println(a1);
        ArrayList a2 = new ArrayList();
        a2.addAll(a1);
        a2.add(30);
        a2.add(a1);
        ArrayList a = (ArrayList)a2.get(0);
        System.out.println(a.get(1));
        System.out.println(((ArrayList)a2.get(0)).get(1));
    }


}
