//Parameteric recursion
public class Factorial2 {
    static int fact=1;
    static void factN(int n){
        if(n==1){
            System.out.println(fact);
            return;
        }
        fact=fact*n;
        factN(n-1);
    }
    public static void main(String[] args){
        factN(4);
    }
}
