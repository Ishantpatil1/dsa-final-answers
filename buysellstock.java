public class buysellstock {
    static void maxprofit(int numbers[]){
        int buyprice= Integer.MAX_VALUE;
        int n= numbers.length;
        int maxprofit=0;

        for (int i = 0; i <n; i++) {
            if(numbers[i]<buyprice){
                buyprice= numbers[i];
            }
            int profit= numbers[i]-buyprice;
           maxprofit= Math.max(profit,maxprofit);
        }
        System.out.println("the max profit is"+maxprofit);
    }
    public static void main(String[] args) {
        int numbers[]={1,2,9,4,5,8,7};
        maxprofit(numbers);
    }
}
