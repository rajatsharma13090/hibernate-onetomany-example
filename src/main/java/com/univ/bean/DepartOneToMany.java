package com.univ.bean;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
public class DepartOneToMany {
@Id
int depid;
String depname;

@OneToMany(mappedBy = "department")
Set<EmpOneToMany> emp =new HashSet<EmpOneToMany>();

public DepartOneToMany() {
	super();
	// TODO Auto-generated constructor stub
}

public DepartOneToMany(int depid, String depname) {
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

public Set<EmpOneToMany> getEmp() {
	return emp;
}

public void setEmp(Set<EmpOneToMany> emp) {
	this.emp = emp;
}

@Override
public String toString() {
	return "DepartOneToMany [depid=" + depid + ", depname=" + depname + ", emp=" + emp + "]";
}

	
}
