package factorymethod2.HibernateWithFM.factory;

import factorymethod2.HibernateWithFM.serviceimple.AddServiceImple;
import factorymethod2.HibernateWithFM.serviceimple.DeleteServiceImple;
import factorymethod2.HibernateWithFM.serviceimple.FetchServiceImple;
import factorymethod2.HibernateWithFM.serviceimple.UpdateServiceImple;

public class Factory {
		int x;
		
		public Factory(int x) {
			if(x==1)
				new AddServiceImple().addProduct();
			if(x==2)
				new DeleteServiceImple().deleteProduct();
			if(x==3)
				new FetchServiceImple().fetchProduct();
			if(x==4)
				new UpdateServiceImple().updateProduct();
		}
}
