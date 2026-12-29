package SingleRecursionSheet;

public class Q5 {
    public static void main(String[] args) {
        System.out.println(SumOfDigits(9995,0));
    }
    public static int SumOfDigits(int n,int sum){
        if(n%10==n){
            return sum+n;
        }
        sum+=n%10;
        return SumOfDigits(n/10,sum);
    }
}
