package Curs5;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        double sum = 0;
        for(int i = 0; i < n; i++){
            System.out.print("Enter digit #" + (i+1) + ": ");
            sum += sc.nextInt();
        }
        System.out.println("Result: " + (sum/n) );
    }
}