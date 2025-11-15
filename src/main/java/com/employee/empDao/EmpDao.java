package com.employee.empDao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.employee.empEntity.Employee;
import com.employee.empRepository.EmpRepository;
//import com.sun.tools.javac.util.List;

@Repository
public class EmpDao {
	@Autowired
	EmpRepository er;

	public String postData(Employee e) {
		er.save(e);
		return "saved successfully";
	}
	public String postData1(List<Employee> e1) {
		er.saveAll(e1);
		return "saved successfully";
	}
	public Employee getData(int a) {
		// TODO Auto-generated method stub
		return er.findById(a).get();
	}
	public List<Employee> getData1() {
		// TODO Auto-generated method stub
		return er.findAll();
	}
	public String updateValue(Employee e2, Integer a) {
		// TODO Auto-generated method stub
		Employee x = er.findById(a).get();
		x.setName(e2.getName());
		x.setGender(e2.getGender());
		er.save(x);
		return "Updated Successfully";
	}
	public String updateValue1(Employee e3, Integer a) {
		// TODO Auto-generated method stub
		Employee x = er.findById(a).get();
		x.setName(e3.getName());
		x.setGender(e3.getGender());
		er.save(x);
		return "Updated Successfully";
	}
	//delete
	public Integer getMax() {
		// TODO Auto-generated method stub
		return er.getMax();
	}
	public List<Employee> age23() {
		// TODO Auto-generated method stub
		return er.age23();
	}
	public List<Employee> getEmp(Integer a) {
		// TODO Auto-generated method stub
		return er.getEmp(a);
	}
	public List<Employee> getEmpRange(Integer a, Integer b) {
		// TODO Auto-generated method stub
		return er.getEmpRange(a,b);
	}
	public List<Employee> getAllValue() {
		// TODO Auto-generated method stub
		return er.getAllValue();
	}
	
	public List<String> getName() {
		// TODO Auto-generated method stub
		return er.getName();
	}
	public int MaxSal() {
		// TODO Auto-generated method stub
		return er.MaxSal();
	}
	public List<Employee> MaxSalEmp() {
		// TODO Auto-generated method stub
		return er.MaxSalEmp();
	}
	public int Max2() {
		// TODO Auto-generated method stub
		return er.Max2();
	}
	public Employee Max2Obj() {
		// TODO Auto-generated method stub
		return er.Max2Obj();
	}

	public List<Employee> SalRange(Integer a, Integer b) {
		// TODO Auto-generated method stub
		return er.SalRange(a,b);
	}
	public List<Employee> getNameDetails(String a) {
		// TODO Auto-generated method stub
		return er.getNameDetails(a);
	}
	public List<Employee> getIdDetails(int a) {
		// TODO Auto-generated method stub
		return er.getIdDetails(a);
	}
	public List<Employee> getSalaryDetails(int a) {
		// TODO Auto-generated method stub
		return er.getSalaryDetails(a);
	}
	public List<Employee> getExpDetails(int a) {
		// TODO Auto-generated method stub
		return er.getExpDetails(a);
	}
	public List<Employee> getGenderDetails(String a) {
		// TODO Auto-generated method stub
		return er.getGenderDetails(a);
	}
}

