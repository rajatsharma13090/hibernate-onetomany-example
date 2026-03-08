package com.univ.bean;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
public class EmpOneToMany {
@Id
int eid;
String ename;

@ManyToOne()
@JoinColumn(name = "depid")  //mepped krna hy
DepartOneToMany department;


public EmpOneToMany() {
	super();
	// TODO Auto-generated constructor stub
}

public EmpOneToMany(int eid, String ename, DepartOneToMany department) {
	super();
	this.eid = eid;
	this.ename = ename;
	this.department = department;
}

public int getEid() {
	return eid;
}
public void setEid(int eid) {
	this.eid = eid;
}
public String getEname() {
	return ename;
}
public void setEname(String ename) {
	this.ename = ename;
}

public DepartOneToMany getDepartment() {
	return department;
}

public void setDepartment(DepartOneToMany department) {
	this.department = department;
}

@Override
public String toString() {
	return "EmpOneToMany [eid=" + eid + ", ename=" + ename + ", department=" + department + "]";
}



}
