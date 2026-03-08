package com.univ.bean;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class DepartManyToOne {
@Id
int depid;
String depname;
public DepartManyToOne() {
	super();
	// TODO Auto-generated constructor stub
}
public DepartManyToOne(int depid, String depname) {
	super();
	this.depid = depid;
	this.depname = depname;
}
public int getDepid() {
	return depid;
}
public void setDepid(int depid) {
	this.depid = depid;
}
public String getDepname() {
	return depname;
}
public void setDepname(String depname) {
	this.depname = depname;
}
@Override
public String toString() {
	return "DepartManyToOne [depid=" + depid + ", depname=" + depname + "]";
}

}
