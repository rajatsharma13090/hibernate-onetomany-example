package com.univ.bean;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class EmpManyToOne {
@Id
int empid;
String empname;

@ManyToOne
DepartManyToOne department;

public EmpManyToOne() {
	super();
	// TODO Auto-generated constructor stub
}

public EmpManyToOne(int empid, String empname, DepartManyToOne department) {
	super();
	this.empid = empid;
	this.empname = empname;
	this.department = department;
}

public int getEmpid() {
	return empid;
}

public void setEmpid(int empid) {
	this.empid = empid;
}

public String getEmpname() {
	return empname;
}

public void setEmpname(String empname) {
	this.empname = empname;
}

public DepartManyToOne getDepartment() {
	return department;
}

public void setDepartment(DepartManyToOne department) {
	this.department = department;
}

@Override
public String toString() {
	return "EmpManyToOne [empid=" + empid + ", empname=" + empname + ", department=" + department + "]";
}


}


