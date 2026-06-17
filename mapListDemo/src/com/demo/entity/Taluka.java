package com.demo.entity;

import java.util.List;

public class Taluka {
      private String name;
      private String region;
      private List<Town> list;
	  public Taluka() {
		super();
		// TODO Auto-generated constructor stub
	  }
	  public Taluka(String name, String region, List<Town> list) {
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
	  public List<Town> getList() {
		  return list;
	  }
	  public void setList(List<Town> list) {
		  this.list = list;
	  }
	  @Override
	  public String toString() {
		return "taluka [name=" + name + ", region=" + region + ", list=" + list + "]";
	  }
      
}
