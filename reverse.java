public class reverse {
    static void reversenumbers(int numbers[]){
        int start =0;
        int end= numbers.length-1;
        while(start<end){
            int temp = numbers[start];
            numbers[start]= numbers[end];
            numbers[end]= temp;

        start ++;
        end --;
        }
        for (int i = 0; i < numbers.length; i++) {
            System.out.println(numbers[i]);
        }
    }
    public static void main(String[] args) {
        int numbers[]={1,2,3,4,5,6,7};
        reversenumbers(numbers);
    }
}
