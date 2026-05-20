import java.util.*;


class Student{
//     private String name;
//     private int marks;


//     public void setName(String name){
//         this.name = name;
//     }

//     public void setMarks(int marks){
//         if(marks >= 0 && marks >= 100){
//             this.marks = marks;
//         }else{
//             System.out.println("Invalid marks");
//         }
        
//     }


//     public String getName(){
//         return name;
//     }

//     public int getMarks(){
//         return marks;
//     }

// }



// public class Encapsulation {
    public static void main(String[] args){
//         Student std = new Student();

//         std.setName("Zubair");
//         std.setMarks(200);

//         System.out.println("Name " + std.getName());
//         System.out.println("Marks " + std.getMarks());




        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the name");

        int num = sc.nextInt();
        String rev = "";

        while(num !=0){
            int digit = num % 10;
            rev = rev + digit;
            num = num/10;
        }
        System.out.println(num +" is the reverser number");

    }
    
}
