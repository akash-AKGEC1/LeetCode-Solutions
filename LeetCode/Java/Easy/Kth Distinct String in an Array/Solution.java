class Solution {
    public String kthDistinct(String[] arr, int k) {
         
         int count=0;
         
         for(int i=0 ;i<arr.length;i++){

            String curr=arr[i];
            int L=1;

            for(int j=0;j<arr.length;j++){
                if(i==j){
                    continue;
                }
                if(curr.equals(arr[j])){
                    L=0;
                    break;
                    
                }  
       
         }
                if(L==1){
                    count++;

                    if(count==k){
                        return curr;
                    }
                }
                
         }
         return "";
    }
}