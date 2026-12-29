package SingleRecursionSheet;

public class Q2 {
    public static void main(String[] args) {
        print_N_to1(10);
    }
    public static void print_N_to1(int n){
        if(n==0){
            return;
        }
        System.out.print(n+" ");
        print_N_to1(n-1);

    }
}
