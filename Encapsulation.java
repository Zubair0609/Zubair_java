import java.util.*;

import Inheritence.Student;


class Student{

private String empId;
private String name;
private int age;
private double salary;
private String department;


public Student(String empId, String name, int age, double salary, String department){
    this.empId = empId;
    setName(name);
    setAge(age);
    setSalary(salary);
    this.department = department;
    }

public String getEmpId(){
    return empId;
    }

public String getName(){
    return name;
    }

public void setName(String name){
    if(name != null && !name.isEmpty()){
        this.name = name;
        }else{
        System.out.println("Invalid name! ❌");
        }
    }

public int getAge(){
    return age;
    }

public void setAge(int age){
    if(age >= 18 && age <= 60 ){
        this.age = age;
        }else{
        System.out.println("invalid age! ❌");
        }
    }

public void setSalary(double salary){
    if(salary > 0){
        this.salary =salary;
        }else{
        System.out.println("invalid salary! ");
        }
    }

public String getDepartment(){
    return department;
    }

public void setDepartment(String department){
    this.department = department;
    }

public void display(){
    System.out.println("===Employee Details===");
    System.out.println("Employee Id    : " + empId);
    System.out.println("Name           : " + name);
    System.out.println("Age            : "+ age);
    System.out.println("Department     : " + department);
    System.out.println("Salary      : Confidential  🔒");
    }
}
    public class Encapsulation{
    public static void main(String[] args){
        Student s = new Student("100","Zubair",25,50000,"QA");
        s.display();
    }
}