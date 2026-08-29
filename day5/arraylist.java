package day5;
import java.util.*;

public class arraylist {
    public static void main(String[]args){
        Scanner sc = new Scanner (System.in);
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);
        list.add(60);
        list.add(70);
        list.add(80);
        list.add(90);
        
        System.out.println("Orignal list:  " + list);
        list.add(1,15);
        System.out.println("added:         "+ list);
        list.set(0, 5);
        System.out.println("changed:       "+list);
        list.remove(2);
        System.out.println("removed:       " + list);

 

        sc.close();
    }
}

