package com.demo.entity;

import java.util.List;

public class District {
      private String name;
      private String region;
      private List<Taluka> list;
	  public District() {
		super();
		// TODO Auto-generated constructor stub
	  }
	  public District(String name, String region, List<Taluka> list) {
		super();
		this.name = name;
		this.region = region;
		this.list = list;
	  }
	  public String getName() {
		  return name;
	  }
	  public void setName(String name) {
		  this.name = name;
	  }
	  public String getRegion() {
		  return region;
	  }
	  public void setRegion(String region) {
		  this.region = region;
	  }
	  public List<Taluka> getList() {
		  return list;
	  }
	  public void setList(List<Taluka> list) {
		  this.list = list;
	  }
	  @Override
	  public String toString() {
		return "District [name=" + name + ", region=" + region + ", list=" + list + "]";
	  }
      
      
      
}
