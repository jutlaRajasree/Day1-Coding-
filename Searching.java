package com.palle;

import java.util.Scanner;

public class Searching {
        public static void main (String []args ) {
        	Scanner sc=new Scanner(System.in);
        	System.out.println("enter arraySize should be:");
        	int arraySize=sc.nextInt();
        	System.out.println("enter search element:");
        	int search=sc.nextInt();
        	
        	int [] arr=new int[arraySize];
        	System.out.println("enter array values:");
        	
        	for(int i=0;i<arraySize;i++) {
        		 arr[i]=sc.nextInt();
        		}
        	boolean found=false;
        	for(int i=0;i<arraySize;i++) {
        		if(arr[i]==search) {
        			System.out.println("arraay is found position " +  +(i+1));
        			found=true;
        			break;
        		}}
        	if(!found) {
      
        	System.out.println("not found");
        		}
        	
        	
        			
        	
        	
        }

}
