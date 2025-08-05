package com.coforge.training.helloworld.controller;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.coforge.training.helloworld.model.Employee;

@RestController
public class HelloWorldController {
	@GetMapping("/")

	 public String sayHello() {

	 return "Hello World from Spring Boot!😂😒😎👌";

	 }

	 @GetMapping("/test")

	 public String getTest() {

	 return "She Sells Sea Shells in the Sea. 🐟🐚";

	 }

	 @GetMapping("/hello")

	 public Collection<String> sayHello1() {

	 return IntStream.range(0, 10)

	  .mapToObj(i -> "Hello number " + i)

	  .collect(Collectors.toList());

	 }

	 //open browser -- http://localhost:/8082

	  @GetMapping("/employees")

	  public List<Employee> getMethodName(){

	  Employee e1=new Employee(101,"JAMES","Ghosling","james@gmail.com");

	  Employee e2=new Employee(102,"Ron","Ghosling","ron@gmail.com");

	  Employee e3=new Employee(103,"Sam","Ghosling","sam@gmail.com");

	  List<Employee> empList=new ArrayList<>();

	  empList.add(e1);

	  empList.add(e2);

	  empList.add(e3);

	  return empList;

	  }
}
