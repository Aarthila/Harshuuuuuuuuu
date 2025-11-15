package com.employee.empService;

import java.util.*;
import java.util.stream.Collectors;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.employee.GlobalExceptionHandler.ExpNotFoundException;
import com.employee.GlobalExceptionHandler.GenderNotFoundException;
import com.employee.GlobalExceptionHandler.IdNotFoundException;
import com.employee.GlobalExceptionHandler.NameNotFoundException;
import com.employee.GlobalExceptionHandler.SalaryNotFoundException;
import com.employee.empDao.EmpDao;
import com.employee.empEntity.Employee;

@Service
public class EmpService {
	@Autowired
	EmpDao ed;

	public String postData(Employee e) {
		
		return ed.postData(e);
	}
public String postData1(List<Employee> e1) {
		
		return ed.postData1(e1);
	}
public Employee getData(int a) {
	// TODO Auto-generated method stub
	return ed.getData(a);
}
public List<Employee> getData1() {
	// TODO Auto-generated method stub
	return ed.getData1();
}
public String updateValue(Employee e2, Integer a) {
	// TODO Auto-generated method stub
	return ed.updateValue(e2,a);
}
public String updateValue1(Employee e3, Integer a) {
	// TODO Auto-generated method stub
	return ed.updateValue1(e3,a);	
	
}
public int maxSalary() {
	// TODO Auto-generated method stub
	List<Employee> aa = ed.getData1();
	int cc = aa.stream().map(x->x.getSalary()).max(Comparable::compareTo).get();
	return cc;
}
public Employee maxSalEmp() {
	List<Employee> aa = ed.getData1();
    Employee maxEmp = aa.stream().max(Comparator.comparing(Employee::getSalary)).get();
	return maxEmp;
}

public List<String> printNames() {
	List<Employee> aa = ed.getData1();
	List<String>filterName=aa.stream().map(x->x.getName()).collect(Collectors.toList());
	return filterName;
}
public List<Employee> get1(String a) {
	// TODO Auto-generated method stub
	List<Employee> aa = ed.getData1();
	List<Employee>bb=aa.stream().filter(x->x.getName().equals(a)).collect(Collectors.toList());
	return bb;
}

	// TODO Auto-generated method stub
	public List<Employee>getRange(int a, int b){
		List<Employee>aa=ed.getData1();
		return aa.stream().filter(x->x.getSalary()>a && x.getSalary()<b ).collect(Collectors.toList());
	}
	public long getNames(String a, String b) {
		// TODO Auto-generated method stub
		List<Employee>aa=ed.getData1();
		return aa.stream().filter(x->x.getName().startsWith(a) && x.getName().endsWith(b)).count();
	}
	public Integer getMax() {
		// TODO Auto-generated method stub
		return ed.getMax();
	}
	public List<Employee> age23() {
		// TODO Auto-generated method stub
		return ed.age23();
	}
	public List<Employee> getEmp(Integer a) {
		// TODO Auto-generated method stub
		return ed.getEmp(a);
	}
	public List<Employee> getEmpRange(Integer a,Integer b) {
		// TODO Auto-generated method stub
		return ed.getEmpRange(a,b);
	}
	public List<Employee> getAllValue() {
		// TODO Auto-generated method stub
		return ed.getAllValue();
	}
	
	public List<String> getName() {
		// TODO Auto-generated method stub
		return ed.getName();
	}
	public int MaxSal() {
		// TODO Auto-generated method stub
		return ed.MaxSal();
	}
	public List<Employee> MaxSalEmp() {
		// TODO Auto-generated method stub
		return ed.MaxSalEmp();
	}
	public int Max2() {
		// TODO Auto-generated method stub
		return ed.Max2();
	}
	public Employee Max2Obj() {
		// TODO Auto-generated method stub
		return ed.Max2Obj();
	}
	public List<Employee> SalRange(Integer a, Integer b) {
		// TODO Auto-generated method stub
		return ed.SalRange(a, b);
	}

	////////// EXCEPTION
	public List<Employee>getNameDetails(String a) throws NameNotFoundException{
		List<Employee> x = ed.getNameDetails(a);
	
	if(x.isEmpty()) {
		throw new NameNotFoundException("Name Not Found");
	}
	else {
		return ed.getNameDetails(a);
	}
	}
	///////////
	public List<Employee>getIdDetails(int a) throws IdNotFoundException{
		List<Employee> x = ed.getIdDetails(a);
		// TODO Auto-generated method stub
		if(x.isEmpty()) {
			throw new IdNotFoundException("Id Not Found");
		}
		else {
			return ed.getIdDetails(a);
		}
	}
	///////
		public List<Employee>getSalaryDetails(int a) throws SalaryNotFoundException{
			List<Employee> x = ed.getSalaryDetails(a);
			// TODO Auto-generated method stub
			if(x.isEmpty()) {
				throw new SalaryNotFoundException(" Not Found");
			}
			else {
				return ed.getSalaryDetails(a);
			}
	    }
		////////
		public List<Employee>getExpDetails(int a) throws ExpNotFoundException{
			List<Employee> x = ed.getExpDetails(a);
			// TODO Auto-generated method stub
			if(x.isEmpty()) {
				throw new ExpNotFoundException(" Not Found");
			}
			else {
				return ed.getExpDetails(a);
			}
	    }
		////////
		public List<Employee>getGenderDetails(String a) throws GenderNotFoundException{
			List<Employee> x = ed.getGenderDetails(a);
			// TODO Auto-generated method stub
			if(x.isEmpty()) {
				throw new GenderNotFoundException(" Not Found");
			}
			else {
				return ed.getGenderDetails(a);
			}
	    }
}
