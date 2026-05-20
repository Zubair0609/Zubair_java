public class Swap {
    
    public static void main(String[] args){
        int a = 10, b=20;

        System.out.println("Before swaping values are :- " +a+"  "+b);

        // Using Third variable 

        /*int t = a;
        a = b;
        b =t;*/


        // Logic 2
        // Using + & - without suing third variable

        /*a = a + b;   
          b = a - b;  
          a = a - b;  */


        // Logic 3
        // using * & / it is not possible when variable vaues are 0

        /*a = a * b;
        b = a / b;
        a = a / b;*/

        // Logic 4

        System.out.println("After swapping values are :- " +a+"  "+b);
    }
}
