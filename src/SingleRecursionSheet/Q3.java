package SingleRecursionSheet;

public class Q3 {
    public static void main(String[] args) {
//        int sum=0;
        System.out.println(Sum_N_Numbers(10,0));

    }
    public static int Sum_N_Numbers(int n,int sum){
        if (n==0){
            return sum;
        }
        sum+=n;
        return Sum_N_Numbers(n-1,sum);

    }
}
