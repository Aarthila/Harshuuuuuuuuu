package com.employee.empController;

import java.util.List;

//import javax.naming.NameNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.employee.GlobalExceptionHandler.ExpNotFoundException;
import com.employee.GlobalExceptionHandler.GenderNotFoundException;
import com.employee.GlobalExceptionHandler.IdNotFoundException;
import com.employee.GlobalExceptionHandler.NameNotFoundException;
import com.employee.GlobalExceptionHandler.SalaryNotFoundException;
import com.employee.empEntity.Employee;
import com.employee.empService.EmpService;

@RestController
//@RequestMapping("/Employee/api")
public class EmpController {
	@Autowired
	EmpService es;
	
	@PostMapping(value="PostData")
		public String postData(@RequestBody Employee e) {
			return es.postData(e);
	}
	@PostMapping(value="PostData1")
	public String postData1(@RequestBody List<Employee> e1) {
		return es.postData1(e1);
	}
	
	@GetMapping (value="GetData/{a}")
	public Employee getData(@PathVariable int a) {
		return es.getData(a);
	}
	@GetMapping (value="GetData1")
	public List<Employee> getData1() {
		return es.getData1();
	}
	///////////////////
	@PutMapping(value="update/{a}")
	public String updateValue(@RequestBody Employee e2, @PathVariable Integer a) {
		return es.updateValue(e2,a);
	}
	////////////////
	@PatchMapping(value="update1/{a}")
	public String updateValue1(@RequestBody Employee e3, @PathVariable Integer a) {
		return es.updateValue1(e3,a);
	}
	///////////////////////////
	//@DeleteMapping(value="delete/{a})
	
	
	@GetMapping(value="maxSalary")
	public int maxSalary() {
		return es.maxSalary();
	}
	
	@GetMapping(value="maxSalEmp")
	public Employee maxSalEmp() {
		return es.maxSalEmp();
	}
	
	@GetMapping(value="printNames")
	public List<String> printNames() {
		return es.printNames();
	}
	
	@GetMapping (value="get1/{a}")
	public List<Employee>get1(@PathVariable String a){
		return es.get1(a);
	}
	// range 
	@GetMapping(value="getRange/{a}/{b}")
	public List<Employee>getRange(@PathVariable int a,@PathVariable int b){
		return es.getRange(a,b);
	}
	// obj details of name bw char starts with H ends with i
	@GetMapping(value="getNames/{a}/{b}")
	public long getNames(@PathVariable String a,@PathVariable String b){
		return es.getNames(a,b);
	}
	//////////////////////////
	// tasks
		@GetMapping(value="/getMax")
		public Integer getMax() {
			return es.getMax();
		}
		
		@GetMapping(value="/age23")
		public List<Employee> age23() {
			return es.age23();
		}
		
	@GetMapping(value="/getEmp/{a}")
	public List<Employee> getEmp(@PathVariable Integer a){
		return es.getEmp(a);
	}
	@GetMapping(value="/getEmpRange/{a}/{b}")
	public List<Employee> getEmpRange(@PathVariable Integer a, @PathVariable Integer b){
		return es.getEmpRange(a,b);
	}
	@GetMapping(value="/getAllValue")
	public List<Employee>getAllValue(){
		return es.getAllValue();
	}
	@GetMapping(value="/getName")
	public List<String> getName(){
		return es.getName();
	}
	
	@GetMapping(value="/MaxSal")
	public int MaxSal(){
		return es.MaxSal();
	}
	@GetMapping(value="/MaxSalEmp")
	public List<Employee> MaxSalEmp(){
		return es.MaxSalEmp();
	}
	@GetMapping(value="/Max2")
	public int Max2(){
		return es.Max2();
	}
	@GetMapping(value="/Max2Obj")
	public Employee Max2Obj(){
		return es.Max2Obj();
	}
//////////////// hw getSalRange request mapping
	@GetMapping(value="/getSalRange")
	public List<Employee>SalRange(@RequestParam Integer a, @RequestParam Integer b){
		return es.SalRange(a,b);
	}
	//////////EXCEPTION
	@GetMapping("getNameDetails/{a}")
	public List<Employee>getNameDetails(@PathVariable String a) throws NameNotFoundException{
		return es.getNameDetails(a);
	}
	@GetMapping("getIdDetails/{a}")
	public List<Employee> getIdDetails(@PathVariable int a) throws IdNotFoundException{
		return es.getIdDetails(a);
	}
	@GetMapping("getSalaryDetails/{a}")
	public List<Employee> getSalaryDetails(@PathVariable int a) throws SalaryNotFoundException{
		return es.getSalaryDetails(a);
	}
	@GetMapping("getExpDetails/{a}")
	public List<Employee> getExpDetails(@PathVariable int a) throws ExpNotFoundException{
		return es.getExpDetails(a);
	}
	@GetMapping("getGenderDetails/{a}")
	public List<Employee> getGenderDetails(@PathVariable String a) throws GenderNotFoundException{
		return es.getGenderDetails(a);
	}
}
