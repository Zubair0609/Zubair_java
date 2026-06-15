package Inheritence;
/*class Person{
        String name;
        int age;

        Person(String name, int age){
            this.name = name;
            this.age = age;
        }

        void display(){
            System.out.println("Name : " + name);
            System.out.println("Age : " + age);
        }
    }


    class Student extends Person{
        String studentId;
        double marks;

        Student(String name, int age, String studentId, double marks){
            super(name, age);
            this.studentId = studentId;
            this.marks = marks;
        } 

        String calculateGrade(){
            if(marks >=90) return "A";
            else if(marks >=80) return "B";
            else if(marks >= 70) return "C";
            else return "D";
        }

        void display(){
            System.out.println("=== Student Details ===");
            super.display();
            System.out.println("StudentId : " +studentId);
            System.out.println("Marks : " + marks);
            System.out.println("Grade : " +calculateGrade());
        }
    }

    class Teacher extends Person{
        String teacherId;
        String subject;

        Teacher(String name, int age, String teacherId, String subject){
            super(name, age);
            this.teacherId = teacherId;
            this.subject = subject;
        }

        void display(){
            System.out.println("=== Teacher Details ===");
            super.display();
            System.out.println("TeachersId : " + teacherId);
            System.out.println("Subject : " + subject);
        }
    }


public class Inheritence {
    public static void main(String... args){
         
         
         Student s = new Student("Zubair", 23, "002", 85);
         s.display();

         System.out.println();

         Teacher t = new Teacher("Razik", 40, "TCH002", "Computer");
         t.display();
    }
    
}*/

//Testing the changes
// vehicle class
class  Vehicle{
    String brand;
    double speed;
    String fuelType;

    Vehicle(String brand, double speed, String fuelType){
        this.brand = brand;
        this.speed = speed;
        this.fuelType = fuelType;
    }

    public void display(){
        System.out.println("Brand : " + brand);
        System.out.println("Speed : " + speed);
        System.out.println("FuelType : " + fuelType);
    }
}

class Car extends Vehicle{
    int numDoors;
    
    Car(String brand, double speed, String fuelType, int numDoors){
        super(brand, speed, fuelType);
        this.numDoors = numDoors;
    }

    public void display(){
        System.out.println("=== Car Details ===");
        super.display();
        System.out.println("Number of Doors : " + numDoors);
    }
}

class Bike extends Vehicle{
    boolean hasSidecar;

    Bike(String brand, double speed, String fuelType, boolean hasSidecar){
        super(brand, speed, fuelType);
        this.hasSidecar = hasSidecar;
    }

    public void display(){
        System.out.println("=== Bike Details ===");
        super.display();
        System.out.println("hasSidecar : " + hasSidecar);
    }
}

class Truck extends Vehicle{
    int loadCapacity;

    Truck(String brand, double speed, String fuelType, int loadCapacity){
        super(brand, speed, fuelType);
        this.loadCapacity = loadCapacity;
    }

    public void display(){
        System.out.println("=== Truck Details ===");
        super.display();
        System.out.println("Load Capacity : " + loadCapacity);
    }
}

public class Inheritence{
    public static void main (String... agrs){
        Car c = new Car("BMW", 500, "Diesel", 4);
        c.display();

        System.out.println();

        Bike b = new Bike("BAJAJ", 160, "Petrol", false);
        b.display();

        System.out.println();

        Truck t = new Truck("TATA", 300, "Diesel", 2);
        t.display();
    }
}

