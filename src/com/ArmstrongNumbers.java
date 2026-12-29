package com;

import java.util.Scanner;

public class ArmstrongNumbers {
    static int armstrong(int N) {
        int r,num=N;
        int p=countdigits(N);
        double sum=0;
        while(num!=0)
        {
            r=num%10;
            sum+=Math.pow(r,p);
            num/=10;
        }
        if(sum==N)
            return N;
        else
            return 0;
    } //end of armstrong

    static int countdigits(int x) {
        int count=0;
        while(x!=0)
        {
            x/=10;
            count++;
        }
        return count;
    } //end of countdigits

    public static void main(String[] args) {
        // TODO Auto-generated method stub

        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the range");
        int N1=sc.nextInt();
        int N2=sc.nextInt();

        for(int i=N1;i<N2;i++)
        {
            if(armstrong(i)!=0)
                System.out.println(armstrong(i));
        }
    } //end of main

}