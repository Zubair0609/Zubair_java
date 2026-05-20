class Car {
    String color;
    int CC;
    String Model;

    public void drive(){
        System.out.println("Ride a car very fastly");
    }

    public void printcolor(){
        System.out.println(this.color);
    }

    public void printcc(){
        System.out.println(this.CC);
    }

    public void printModel(){
        System.out.println(this.Model);
    }
}

class Student{
    String name;
    int age;

public void printinfo(){
    System.out.println(this.name);
    System.out.println(this.age);
    }

Student(String name, int age){
    this.name = name;
    this.age = age;
    }
}



public class OOPs {
    public static void main(String[] agrs){
        Student s1 = new Student("Zubair", 30);
        s1.printinfo();
    }
    
}
