import java.util.ArrayList;

public class CountSubSeqSumK {
    static int subseqk(int[] arr, int i,int sum,int k){
        if(i>=arr.length){
            if(sum==k){
                return 1;
            }
            else{
                return 0;
            }
        }
        
        int l= subseqk(arr,i+1,sum+arr[i],k);
       
        int r=subseqk(arr,i+1,sum,k);
        return l+r;
    }
    public static void main(String[] args){
        int[] num = new int[4];
        num[0]=1;
        num[1]=2;
        num[2]=3;
        num[3]=1;
        System.out.println(subseqk(num, 0, 0, 3));
    }
}
