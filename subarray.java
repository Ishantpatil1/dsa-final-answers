public class subarray {
    static void printsubarray(int numbers[]){
        int n= numbers.length;
        for (int i = 0; i < n; i++) {
            int start=i;
            for (int j = i+1; j <n ; j++) {
                int end=j;
                for (int k = start; k < end; k++) {
                    System.out.print(numbers[k]);
                }
                System.out.println();
            }
            System.out.println();
        }

    }
    public static void main(String[] args) {
        int numbers[]={1,2,3,4,5,6,7};
printsubarray(numbers);
    }
}
