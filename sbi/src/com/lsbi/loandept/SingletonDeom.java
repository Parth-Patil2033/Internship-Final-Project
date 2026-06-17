package com.lsbi.loandept;
// At the time of Database collection singleton pattern is use.
public class SingletonDeom {
     //private static SingletonDeom obj = new SingletonDeom(); //eagar initialization
	private static SingletonDeom obj=null;
     private SingletonDeom()
     {
    	 
     }
     public static SingletonDeom demo(){
    	 if(obj==null)
    	obj =new SingletonDeom();  //lazy initialization of object
    	 
    	 return obj;
     }
}
