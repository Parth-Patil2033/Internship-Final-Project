package com.example.collectiondemo;
    //*Array*
public class Test {
	public static void main(String[] args) {
//		int [] arr = new int[5];
//		arr[0]=10;
//		arr[1]=20;
//		arr[2]=50;
//		arr[3]=30;
//		arr[4]=40;
		
//In array we can store similar type of data only.
		
//But by using object we can store multiple types of data.
		
		Object[] obj = new Object[5];
		obj[0]=10;
		obj[1]=true;
		obj[2]=true;
		obj[3]="ABC";
		obj[4]=false;
		
		System.out.println(obj[3]);
	}
}
