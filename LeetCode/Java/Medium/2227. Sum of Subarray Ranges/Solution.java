class Solution {
    public long subArrayRanges(int[] nums) {
        long answer=0;
        
        for(int i =0 ;i<nums.length;i++){
            int smallest=nums[i];
            int largest=nums[i];
            for(int j =i;j<nums.length;j++){
                if(smallest>nums[j]){
                    smallest=nums[j];

                }
                if(largest<nums[j]){
                    largest=nums[j];

                }
                answer=answer+(largest-smallest);
                
            }
            
        }
        return answer;
        
    }
}