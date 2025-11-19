package com.Entity;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

@Entity
@Table(name="department")
public class Department {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
private int did;
private String name;
@OneToMany(mappedBy = "dept",cascade=CascadeType.ALL)
private List<Student> std;
public int getDid() {
	return did;
}
public void setDid(int did) {
	this.did = did;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public List<Student> getStd() {
	return std;
}
public void setStd(List<Student> std) {
	this.std = std;
}
@Override
public String toString() {
	return "Department [did=" + did + ", name=" + name + ", std=" + std + "]";
}


}
