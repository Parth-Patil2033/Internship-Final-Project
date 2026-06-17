package com.demo.entity;

import java.util.List;

public class Continent {
      private String name;
      private String region;
      private List<Country> list;
	  public Continent() {
		super();
		// TODO Auto-generated constructor stub
	  }
	  public Continent(String name, String region, List<Country> list) {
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
	  public List<Country> getList() {
		  return list;
	  }
	  public void setList(List<Country> list) {
		  this.list = list;
	  }
	  @Override
	  public String toString() {
		return "Continent [name=" + name + ", region=" + region + ", list=" + list + "]";
	  }
      
	  
      
}
