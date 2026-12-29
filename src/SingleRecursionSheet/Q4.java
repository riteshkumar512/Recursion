package SingleRecursionSheet;

public class Q4 {
    public static void main(String[] args) {
        System.out.println(factorialOfN(5,1));
    }
    public static int factorialOfN(int n,int ans){
        if (n==1){
            return ans*n;
        }
        ans*=n;
        return factorialOfN(n-1,ans);
    }

}
