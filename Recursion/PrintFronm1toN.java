public class PrintFronm1toN {
    static void printN(int n, int i){
         if(i>n){
            return;
         }
         System.out.println(i);
         printN(n,i+1);
    }

    
    public static void main(String[] args){
        printN(10,1);
    }
}
