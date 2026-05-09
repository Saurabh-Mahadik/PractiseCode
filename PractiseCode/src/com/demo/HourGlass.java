package com.demo;

import java.util.Scanner;

public class HourGlass {
	
	public static void main(String args[]) {
		
		Scanner sc=new Scanner(System.in);
		int row=sc.nextInt();
		int col=sc.nextInt();
		int[][] array=new int[row][col];
		
		for(int i=0;i<row;i++) {
			
			for(int j=0;j<col;j++) {
				
				array[i][j]=sc.nextInt();
			}
		}
		int sum=0,max=0;
		for(int i=0;i<4;i++) {
			
			for(int j=0;j<4;j++) {
				
				sum=array[i][j]+array[i][j+1]+array[i][j+2]+array[i+1][j+1]+array[i+2][j]+array[i+2][j+1]+array[i+2][j+2];
				if(sum>max) {
					max=sum;
				}
			}
		}
		System.out.println(max);
	}

}
