public class binary {
    static int binarysearch(int numbers[], int target){
        int start=0;
        int end=numbers.length-1;
    while(start<=end){
        int mid= (start+end)/2;
        if(numbers[mid] == target){
            return mid;
        }
        else if(numbers[mid]<target){
            start= mid+1;
        }
        else{
            end = mid-1;
        }
    }
    return -1;
    }
    public static void main(String[] args) {
        int numbers[]={1,2,3,4,5,6,7};
        int target =7;
        System.out.println(binarysearch(numbers, target));
    }
}
