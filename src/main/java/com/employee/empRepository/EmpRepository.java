package com.employee.empRepository;

//import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.employee.empEntity.Employee;
import java.util.*;
//import com.sun.tools.javac.util.List;

public interface EmpRepository extends JpaRepository<Employee, Integer>{
	@Query(value="SELECT max(salary) from employee.employeedetails",nativeQuery=true)
	public Integer getMax();
	@Query(value="SELECT * from employee.employee_details where salary=20000",nativeQuery=true)
	public List<Employee> age23();
	
	
	@Query(value="SELECT * from employee.employee_details where salary=?1",nativeQuery=true)
	public List<Employee> getEmp(Integer a);

	@Query(value="SELECT * from employee.employee_details where  salary between ?1 and ?2",nativeQuery=true)
	public List<Employee> getEmpRange(Integer a,Integer b);
	
	@Query(value="SELECT e from Employee e")
	public List<Employee> getAllValue();
	
	@Query(value="SELECT e.name from Employee e")
	public List<String> getName();
	
	@Query(value="SELECT max(e.salary) from Employee e")
	public int MaxSal();
	
	@Query(value="SELECT e FROM Employee e WHERE e.salary = (SELECT MAX(e2.salary) FROM Employee e2)")
	public List<Employee> MaxSalEmp();
	
	@Query(value="SELECT max(e.salary) FROM Employee e WHERE e.salary < (SELECT MAX(e2.salary) FROM Employee e2)")
	public int Max2();
	
	@Query(value="SELECT e FROM Employee e WHERE e.salary = (SELECT MAX(e2.salary) FROM Employee e2 where e2.salary>(select max(e3.salary) from Employee e3))")
	public Employee Max2Obj();
	
	
	@Query(value="SELECT * FROM employee.employee_details where salary between :a and :b",nativeQuery=true)
	public List<Employee> SalRange(@Param("a") Integer a, @Param("b") Integer b);
	////////////EXCEPTION
	@Query(value="SELECT * FROM employee.employee_details where name=?1",nativeQuery=true)
	public List<Employee> getNameDetails(String a);
	@Query(value="SELECT * FROM employee.employee_details where id=?1",nativeQuery=true)
	public List<Employee> getIdDetails(int a);
	@Query(value="SELECT * FROM employee.employee_details where salary=?1",nativeQuery=true)
	public List<Employee> getSalaryDetails(int a);
	@Query(value="SELECT * FROM employee.employee_details where experience=?1",nativeQuery=true)
	public List<Employee> getExpDetails(int a);
	@Query(value="SELECT * FROM employee.employee_details where gender=?1",nativeQuery=true)
	public List<Employee> getGenderDetails(String a);
}
