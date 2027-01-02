/**
 * Note: The returned array must be malloced, assume caller calls free().
 */
int* twoSum(int* nums, int numsSize, int target, int* returnSize) {
    int* result = (int*)malloc(2 * sizeof(int)); // memory  allocation
    for(int i =0 ; i<=numsSize-1; i++ ){  // first loop result ke first element ke liye
        for(int j =i+1 ;j<=numsSize-1 ; j++){   /* ,second looop result ke second elements  ke leiye */
            if(nums[i]+nums[j]==target){  // target se comparission 
                result[0]=i;   // savving in result 
                result[1]=j;
            }
        }
    }
    *returnSize=2;
    return result; 
}