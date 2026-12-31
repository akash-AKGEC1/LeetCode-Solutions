class Solution {
    public int findCenter(int[][] edges) {
        // agar do lagatar node me mill aye to bhi to oo center hoo jayega knuk only center ke bich hi conectivity milega do edge ki 
        int center=0;
        if(edges[0][0]==edges[1][0] || edges[0][0]==edges[1][1]){
            center =edges[0][0];
        }
        else{
            center=edges[0][1];
        }        
        return center;
    }
}