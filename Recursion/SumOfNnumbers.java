// SUM OF N NUMBERS FROM THE BEGINNING
//Functional recursion
public class SumOfNnumbers {
     static int sum1(int n){
         if(n == 1){
            return 1;
         }
         return n+sum1(n-1);
     }
    

     public static void main(String[] args){
       int re = sum1(100);
        System.out.println(re);
     }
} 