import java.util.Scanner;
public class PrintName {
    static void printName(String name, int n){
        if(n==0){
            return;
        }
        System.out.println(name);
        printName(name,n-1);
    }
    public static void main(String[] args){
       Scanner sc = new Scanner(System.in);
       System.out.println("Enter a name");
       String name = sc.nextLine();
       printName(name,5);
       sc.close();
    }
}
