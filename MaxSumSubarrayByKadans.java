
class MaxSumSubarrayByKadans {
    
    public static void main(String[] args) {
        int arr[] = {-1,-2,-2};
        int max=arr[0];
        int sum=0;
        for(int j=0; j<arr.length; j++){
                    sum= sum+arr[j];
                    if(sum>max){
                        max=sum;
                    }
                    if(sum<0){
                        sum=0;
                    }
        }
        System.out.println(max);
    }
}
