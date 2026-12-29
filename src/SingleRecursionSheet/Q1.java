package SingleRecursionSheet;

public class Q1 {
    public static void main(String[] args) {
        print_N_Number(10);
    }
    public static void print_N_Number(int n){
        if(n==0){
            return ;
        }
        print_N_Number(n-1);
        System.out.print(n+" ");

    }
}
