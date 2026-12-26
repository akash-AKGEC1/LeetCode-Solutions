/**
 * Note: The returned array must be malloced, assume caller calls free().
 */
int* toggleLightBulbs(int* bulbs, int bulbsSize, int* returnSize) {
    ///////////////////////////////////////////////brute force//////////////////////////////////////////////////
    int k=0;
    int BulbStatus[105]={0};
    int* answer=(int*)malloc(105*sizeof(int));

    for(int i=0;i<bulbsSize;i++){
        k=bulbs[i];
        BulbStatus[k]=BulbStatus[k]+1;
    }
   // ab agar even hai to off hoga aur agar odd hai to onn hoga 
   k=0;
   for(int i= 0 ;i<105;i++){
    if(BulbStatus[i]%2!=0){
        answer[k]=i;
        k++;
    }
   }
   *returnSize = k;
    return answer;

    
}