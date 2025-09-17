public class Test {

    public static void main(String[] args) {
        int start = 1;
        int end =5;
        for (int i=start; i <= end; i++){
            for (int j=start; j <= i; j++){
                for (int q = 1; q <= j; q++) {
                    System.out.print(q);
                }
                System.out.print("\n");
            }
        }
    }
}

