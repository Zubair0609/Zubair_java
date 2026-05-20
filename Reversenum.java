import java.util.*;

public class Reversenum {
    public static void main(String[] agrs){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number:");
        int num = sc.nextInt();

        int rev = 0;

        while(num!=0){
            int digit = num % 10;
            rev = rev*10 + digit;
            num = num/10;
        }
        System.out.println("the reversed num is :" + rev);

    //    using StringBuffer

        /*StringBuffer sb = new StringBuffer(String.valueOf(num));
        StringBuffer rev = sb.reverse();
        System.out.println("Reverse number is: " +rev);

        // Using StringBuilder



        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");

        int num = sc.nextInt();
        int rev = 0;

        while(num !=0){
            int digit = num % 10;
            rev = rev * 10 + digit;
            num = num/10;
        }
        System.out.println(num +" is the reverser number");
        

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");

        int num = sc.nextInt();
        int even_count = 0, odd_count = 0;

        while(num>0){
            int rem = num%10;

            if(rem%2==0){
                even_count++;
        }else{
                odd_count++;
        }
            num  = num/10;
    }
    System.out.println("Number of even numbers : " + even_count);
    System.out.println("Number of odd numbers : " + odd_count);


        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");
        int num = sc.nextInt();

        int sum =  0;

        while(num>0){
            sum = sum + num % 10;
            num = num/10;
        }
        System.out.println("The total sum is : " + sum);



        int a= 10, b=20, c=30;

        if(a>b && a>c){
            System.out.println(a +" is largest number");
        }else if(b>a && b>c){
            System.out.println(b +" is largest number");
        }else{
            System.out.println(c +" is largest number");
        }


        int n1=0, n2=1, sum=0;

        System.out.print(n1 +" "+ n2);

        for(int i=2; i<15; i++){

            sum= n1+n2;
            System.out.print(" "+sum);
            n1=n2;
            n2=sum; 
        }


    int[] marks = {89,78,90,87,86};

    int max = marks[0];
    int min = marks[0];

    for(int i=1; i<marks.length; i++){

        if(marks[i] > max){
            max = marks[i];
        }

        if(marks[i] < min){
            min = marks[i];
        }
    }

    System.out.println("Maximum: " + max);
    System.out.println("minimum: " + min);*/

    





    }    
}
