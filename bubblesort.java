public class bubblesort {
    static void bubblesortnumbers(int numbers[]){
        int n= numbers.length;
        for (int i = 0; i < n; i++) {
            for (int j = i+1; j < n; j++) {
                if(numbers[i]>numbers[j]){
                    int temp = numbers[i];
                    numbers[i]= numbers[j];
                    numbers[j]= temp;
                }
            }
            System.out.print(" "+numbers[i]);
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int numbers[]={3,2,6,4,5,8,9,};
        bubblesortnumbers(numbers);
    }
}
