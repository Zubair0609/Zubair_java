// import java.util.*;

// public class Palidrome {
//     public static void main(String[] args){
  
		/*String zaab = "Mohammed zubair";
        String rev = "";

        for(int i=zaab.length()-1; i>=0; i--){
            rev+= zaab.charAt(i);
        }
        System.out.println(rev);*/


       /* Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number:");
        int num= sc.nextInt();

        /*StringBuffer rev;
        StringBuffer sb = new StringBuffer(String.valueOf(num));
        rev = sb.reverse();
        System.out.println("the number is:" + rev) ;*/

        /*StringBuilder sb1 = new StringBuilder();
        sb1.append(num);
        StringBuilder rev = sb1.reverse();
        System.out.println("The number is:" + rev);

        int org_num = num;
        int rev = 0;

        while(num!=0){
            int digit = num % 10;
            rev = rev*10 + digit;
            num= num/10;
        }
        if(org_num == rev){
            System.out.println(org_num +" = is palidrome");
        }else{
            System.out.println(org_num +" = is Not palidrome");
        }


            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the string");
            String str = sc.next();
            String org_str = str;

            String rev ="";

            for(int i = str.length()-1; i>=0; i--){
                rev = rev + str.charAt(i);
            }
            if(org_str.equals(rev)){
                System.out.println(org_str + " : is a palidrome");
            }else{
                System.out.println(org_str + " : is not a palidrome");
            }

                int num = 9876543;
                int even = 0, odd = 0;

                while(num>0){
                    int digit = num % 10;
                    if(digit % 2 ==0){
                        even++;
                    }else{
                        odd++;
                    }
                    num = num/10;
                }
                System.out.println("number of even no - " + even);
                System.out.println("number of odd no - " + odd);*/


                // Blueprint


class Palidrome {
    String name;
    int experience;

    void drive() {
        System.out.println(name + " is driving");
    }




// Object creation

    public static void main(String[] args) {
        Palidrome d1 = new Palidrome();   // object created
        d1.name = "Zubair";
        d1.experience = 4;
        d1.drive();

        Zubair z1 = new Zubair();
        z1.experience = 4;
        z1.str = "umair";
        z1.ride();

    }
}

class Zubair{
    String str;
    int experience;

     void ride(){
        System.out.println(str + " is Riding");
    }
}
