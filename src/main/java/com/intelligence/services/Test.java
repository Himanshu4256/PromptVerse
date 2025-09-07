package com.intelligence.services;

import java.math.BigDecimal;
import java.util.Scanner;

public class Test {

    public static void main(String []args){
//        //Input
//        Scanner sc= new Scanner(System.in);
//        int n=sc.nextInt();
//        String []s=new String[n+2];
//        for(int i=0;i<n;i++){
//            s[i]=sc.next();
//        }
//        sc.close();
//
//        // Manual stable sort (bubble sort style)
//        for (int i = 0; i < n - 1; i++) {
//            for (int j = 0; j < n - 1 - i; j++) {
//                BigDecimal b1 = new BigDecimal(s[j]);
//                BigDecimal b2 = new BigDecimal(s[j + 1]);
//
//                // Sort in descending order
//                if (b1.compareTo(b2) < 0) {
//                    // swap only if left is smaller than right
//                    String temp = s[j];
//                    s[j] = s[j + 1];
//                    s[j + 1] = temp;
//                }
//                // Do NOT swap if values are equal (b1 == b2)
//            }
//        }
////        for(int i = 0 ; i<n; i++){
////            for(int j = i+1; j<n; j++){
////                BigDecimal b1 = new BigDecimal(s[i]);
////                BigDecimal b2 = new BigDecimal(s[j]);
////                int number = b1.compareTo(b2);
////                if(number<0){
////                    String temp=s[i];
////                    s[i]=s[j];
////                    s[j]=temp;
////                }
////
////            }
////        }
//        //Output
//        for(int i=0;i<n;i++)
//        {
//            System.out.println(s[i]);
//        }

        String exm = "hello";
        String exm2 = "hello";
        if (exm == exm2){
            System.out.println("Matched");
        }
        else {
            System.out.println("Not Match");
        }
    }

}
