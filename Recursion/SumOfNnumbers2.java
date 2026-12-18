//Parameterized recursion
public class SumOfNnumbers2 {
    static int sum=0;
    static void sumN(int n){
        if(n<1){
            System.out.println(sum);
            return;
        }
        sum=sum+n;
        sumN(n-1);
    }
    public static void main(String[] args){
        sumN(100);
    }
}
