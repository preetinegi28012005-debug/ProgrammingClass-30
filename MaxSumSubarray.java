class MaxSumSubarray {
    
    public static void main(String[] args) {
        int arr[] = {-1,0,2,-2,3,-4,5,6,-7,-1,0,1,2};
        int max=0;
        for(int i=0; i<arr.length; i++){
            int sum=0;
            for(int j=i; j<arr.length; j++){
                    sum= sum+arr[j];
                    if(sum>max){
                    max=sum;
                }
            }
            

                
            
        }
        System.out.println(max);
    }
}
