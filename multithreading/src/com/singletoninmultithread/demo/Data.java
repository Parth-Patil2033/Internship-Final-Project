package com.singletoninmultithread.demo;

public class Data {
	private static Data d1=null;
	private Data() {
		
	}
	//Here we use the synchronization because it prevents from breaking singleton pattern.
	//it simply Communicate with multi-thread and assign the single address by using synchronized keyword.
	public synchronized static Data getData() {
		if(d1==null) //Single Checking
		{
			if(d1==null)  //Double Checking
			{
				d1=new Data();
			}
		}
		return d1;
		
	}
}
