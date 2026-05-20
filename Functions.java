import java.util.Scanner;

public class Functions {

    public static void main(String[] args){

        /*String name = "Mohammed Zubair";

        System.out.println(name.trim());

        System.out.println(name.charAt(10));

        System.out.println(name.startsWith("M"));

        String[] parts = name.split(" ");
        System.out.println(parts[0]);
        System.out.println(parts[1]);*/
 

        // TYPE CASTING

        /*double d = 10.99;
        int y = (int) d;
        System.out.println(y);

        //String to int
        String num = "25";
        int x = Integer.parseInt(num);
        System.out.println(x + 2);

     //   int to string

        int n = 23;
        String s = String.valueOf(n);
        System.out.println("age is :- " + s);*/



//Scanner class


        /*Scanner sc = new Scanner(System.in);

        System.out.println("Enter the name :");
        String name = sc.nextLine();

        System.out.println("Enter the age :");
        int age = sc.nextInt();

        System.out.println("Hello " + name + "! you are " + age + " year old.");

        sc.close();*/

//Nested Loops

        /*for (int i =1;  i<=3; i++){
            for(int j=1; j<=3; j++){
                System.out.print(i * j + "\t");
            }
            System.out.println();
        } */


            /*Scanner sc = new Scanner(System.in);

            System.out.println("Enter the name :");
            String name = sc.nextLine();

            System.out.println(name.length());
            System.out.println(name.toUpperCase());*/


            /*for (int i=1; i<=3; i++){
                for(int j=1; j<=3; j++){
                    System.out.print(i * j + "       ");
                }
                System.out.println();
            }*/


            /* for (int i=0; i<=4; i++){
                for (int j=0; j<=i; j++){
                    System.out.print("* ");
                }
                System.out.println();
            }

            for (int i=4; i>=0; i--){
                for (int j=1; j<=i; j++){
                    System.out.print("* ");
                }
                System.out.println();
            }

            for (int i=4; i>=0; i--){
                for (int j=1; j<=i; j++){
                    System.out.print("* ");
                }
                System.out.println();

            }

            for (int i=4; i>=1; i--){
                for (int j=1; j<= 4-i; j++){
                    System.out.print("  ");
                }

                for (int k=1; k<=i; k++){
                    System.out.print("* ");
                }
                System.out.println();
            }*/

              //  Pyromid

              /*int n = 4;

// Upper Pyramid
for (int i = 1; i <= n; i++) {

    // Print spaces
    for (int j = i; j < n; j++) {
        System.out.print("  ");
    }

    // Print stars
    for (int k = 1; k <= (2 * i - 1); k++) {
        System.out.print("* ");
    }

    System.out.println();
}

// Lower Pyramid
for (int i = n - 1; i >= 1; i--) {

    // Print spaces
    for (int j = n; j > i; j--) {
        System.out.print("  ");
    }

    // Print stars
    for (int k = 1; k <= (2 * i - 1); k++) {
        System.out.print("* ");
    }

    System.out.println();
}*/

 int n=4;

for (int i=1; i<=n; i++){

    for(int j=1; j<=n; j++){
       
        if(i == n || i == 1 || j == n-i+1){
            System.out.print("*");
         } else {
            System.out.print(" ");
         }
        }
        System.out.println();
}



            










    } 
}
