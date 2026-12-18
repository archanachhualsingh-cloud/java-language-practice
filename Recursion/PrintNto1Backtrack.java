public class PrintNto1Backtrack {
    static void printN(int n,int i){
        if(i>n){
            System.out.println(i);
            return;
        }
        printN(n,i+1);
        System.out.println(i);
    }
    public static void main(String[] args){
        printN(10,1);
    }
}
