package IfElse;

import java.util.Scanner;

public class AbsoluteOfNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number");
        int num = sc.nextInt();
//        if(num>=0){
//            System.out.println("absolute is"+num);
//        }else{
//            System.out.println("absolute is "+ -num);
//        }

        if(num<0){
           num=-num;
        }
        System.out.println(num);
    }
}
