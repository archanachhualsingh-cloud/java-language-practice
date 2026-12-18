public class FibbonaciNumber {
    static int fiboN(int n){
        if(n<=1){
            return n;
        }
        return fiboN(n-1)+fiboN(n-2);
    }
    public static void main(String[] args){
        System.out.println(fiboN(5));
    }
}
