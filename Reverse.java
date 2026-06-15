public class Reverse {
    public static void main(String[] args){

        // String name = "ZUBAIR";
        // String reversed = "";

        // for(int i=name.length()-1; i>=0; i--){
        //     reversed += name.charAt(i);
        // }
        // System.out.println(reversed);

        // int n = 10;

        // // Top line
        // for(int i = 1; i <= n; i++) {
        //     System.out.print("*");
        // }
        // System.out.println();

        // // Diagonal
        // for(int i = 1; i <= n-2; i++) {
        //     for(int j = 1; j <= n-i-1; j++) {
        //         System.out.print(" ");
        //     }
        //     System.out.println("*");
        // }

        // // Bottom line
        // for(int i = 1; i <= n; i++) {
        //     System.out.print("*");
        // }


        // String name = "Mohammed Zubair";
        // String reversed = "";

        // for(int i= name.length()-1; i>=0; i--){
        //     reversed = reversed + name.charAt(i);
        // }
        // System.out.println(reversed);



        // String str = "Afifa";
        // String rev = "";

        // for(int i = str.length()-1; i>=0; i--){
        //     rev = rev + str.charAt(i);
        // }

        // if(str.equalsIgnoreCase(rev)){
        //     System.out.println("palidrome");
        // }else{
        //     System.out.println("Not palidrome");
        // }


        // String name = "armaturacard";
        // int vowels = 0 , consonents = 0;

        // for(int i=0; i< name.length(); i++){
        //     char ch = name.charAt(i);

        //     if (ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
        //         vowels++;
        //     }else{
        //         consonents++;
        //     }
        // }
        // System.out.println("vowels count are : " + vowels);
        // System.out.println("consonents count are : " + consonents);


        // String sp = "My name is Mohammed zubair";
        // int space = 0;

        // for (int i=0; i<sp.length(); i++){
        //     if (sp.charAt(i) == ' '){
        //         space++;
        //     }
        // }
        // System.out.println("result : "+ space);


        // String str = "123a45";
        // Boolean isDigit = true;

        // for(int i = 0; i < str.length(); i++) {
        //     if(!Character.isDigit(str.charAt(i))){
        //         isDigit = false;
        //         break;
        //     }     
        // }
        // System.out.println(isDigit ? "valid" : "invalid");



        
            // String str = "the sky is blue";
            
            // String[] words = str.split(" ");
            // String result = "";

            // for(int i = words.length - 1; i >= 0; i--) {
            //     result = result + words[i] + " ";
            // }

            // System.out.println("Reversed Words: " + result.trim());
    



            //***********for my reference***************

           
    //     String s = "the sky is blue";
        
    //     String result = reverseWords(s);
    //     System.out.println(result);
    // }

    // public static String reverseWords(String s) {
    //     // Step 1: Trim spaces
    //     s = s.trim();

    //     // Step 2: Split by one or more spaces
    //     String[] words = s.split("\\s+");

    //     // Step 3: Reverse words
    //     StringBuilder result = new StringBuilder();
        
    //     for (int i = words.length - 1; i >= 0; i--) {
    //         result.append(words[i]);
            
    //         if (i != 0) {
    //             result.append(" ");
    //         }
    //     }

    //     return result.toString();


    /*int[] arr = {89, 78, 90,87, 86};
    int[] rev = {};

    int left = 0;
    int right = arr.length-1;

    while(left < right){

        int temp = arr[left];
        arr[left] = arr[right];
        arr[right]= temp;

        left++;
        right--;
    }

    for(int num :arr){
        System.out.print(num + " ");
    }

        int[] nums = {1, 2, 3, 4, 5, 6, 7, 8};

        int even_count = 0;
        int odd_count = 0;

        for(int num : nums){

            if(num%2==0){
                even_count++;
            }else{
                odd_count++;
            }
        }

        System.out.println("Even count: " + even_count);
        System.out.println("odd count: "+ odd_count);

        int[] even = {1, 2, 3, 4, 5, 6, 7, 8};

        int sum = 0;

        for(int num : even){

            if(num%2==0){
                sum += num;
            }
        }
        System.out.println(sum);


        int[] nums = {5, -3, 8, -1, 12, -7, 4, -9, 6};

        for(int num : nums){
            if(num > 0){
                System.out.print(num + " ");
            }
        }

        int[] nums = {5, -3, 8, -1, 12, -7, 4, -9, 6};

        int sum = 0;
        int count = 0;

        for(int num :nums){

            if(num > 0){
                sum+=num;
                count++;
    }
}
            System.out.println("positive sum: "+ sum);
            System.out.println("positive count: "+ count);
            System.out.println("Positive Average: "+ (double)sum/count);*/



        int[] nums = {1, 2, 3, 5, 6, 7, 8};

        int n =  nums.length-1;

        int expecctedSum = n*(n+1)/2;

        

        for(int num : nums){

            
        }


        

            

    }
        
}




