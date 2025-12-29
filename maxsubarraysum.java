public class maxsubarraysum {
    static void maxsubarraysum(int numbers[]){
        int cs=0;
        int ms= Integer.MIN_VALUE;

        for (int i = 0; i <numbers.length; i++) {
            cs= cs+ numbers[i];
            if(cs<0){
                cs=0;
            }
            if(cs>ms){
                ms=cs;
            }
            ms= Math.max(cs,ms);
        }
        System.out.println("max subarray sum is"+ ms);

    }
    public static void main(String[] args) {
       int numbers[]={1,2,3,4,5,6,7}; 
       maxsubarraysum(numbers);
    }
}
