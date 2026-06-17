package demo.jdbc.factory;

import demo.jdbc.serviceimple.AddServiceImple;
import demo.jdbc.serviceimple.DeleteServiceImple;
import demo.jdbc.serviceimple.FetchServiceImple;
import demo.jdbc.serviceimple.UpdateServiceImple;

public class Factory {
	public Factory(int value)
	{
		if(value==1)
			new AddServiceImple();
		if(value==2)
			new UpdateServiceImple();
		if(value==3)
			new FetchServiceImple();
		if(value==4)
			new DeleteServiceImple();
	}
}
