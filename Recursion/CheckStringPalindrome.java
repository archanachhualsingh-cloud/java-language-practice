import java.util.*;
public class CheckStringPalindrome {
    static boolean spalindrome(String s,int left,int right){
        if(left>=right){
            return true;
        }
        return s.charAt(left)==s.charAt(right) && spalindrome(s,left+1,right-1);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string");
        String s = sc.next();
        if(spalindrome(s,0,s.length()-1)){
           System.out.println("String is Palindrome");
        }else{
            System.out.println("String is not palindrome");
        }
        sc.close();
    }
}
