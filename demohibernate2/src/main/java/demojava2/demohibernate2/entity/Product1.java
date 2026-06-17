package demojava2.demohibernate2.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
//@Table(name="tblProduct1") //when we write these @table annotation then it gives the name tblProduct1.
								//Otherwise it gives class name to the table
public class Product1 {
	@Id
	@Column(name="productid")
	private int id;
	private String name;
	private String city;
	private String pincode;
}
