package arrays;

import java.util.Scanner;

public class PrintNegativeOnly {
    public static void main(String[] args) {
        int nums[] = new int[5];
        Scanner sc = new Scanner(System.in);

        for(int i=0;i<5;i++){
            System.out.println("Enter numbers: ");
            int x = sc.nextInt();
            nums[i]=x;
        }

        for(int i=0;i<nums.length;i++){
            if(nums[i]<0){
                System.out.println(nums[i]);
            }
        }
    }
}
