public class MaxSubarrayv2{
    public static void main(String[] args) {
        int[] arr = {1,3,2,7,0,5,99};
        int maxsum = 0;
        int k = 3;
        int windowsum = 0;
        for(int i = 0 ; i < k ; i++){
            windowsum+=arr[i];
        }
        maxsum = windowsum;
        for(int i = k ; i<arr.length ; i++){
            windowsum += arr[i]-arr[i-k];
            if(windowsum>maxsum){
                maxsum = windowsum;
            }
        }
        System.out.println(maxsum);
    }
