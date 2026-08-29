package day5;
// import java.util.*;

public class average {
    public static void main(String [] args){

    int [] marks = {85, 90, 78, 92, 88 }; 
    // Scanner sc = new Scanner(System.in);
        int sum = 0;
        for (int i = 0 ; i <  marks.length; i++){
            sum += marks[i];
        }
        double average = (double)sum / marks.length;
        System.out.println("Average: " + average);
        

    }
    

}
