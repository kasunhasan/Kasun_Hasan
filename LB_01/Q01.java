package LB_01;

import java.util.Scanner;
public class Q01 {
    public static void main(String[] args){
        Scanner scanner= new Scanner(System.in);
        System.out.print("Enter odd length word:");
        String word=scanner.next();
        int length= word.length();
        System.out.print(word.charAt(length/2));

    }
}
