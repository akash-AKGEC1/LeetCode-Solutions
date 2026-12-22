class Solution {
    public int minDeletion(String s, int k) {
        int freq[]=new int [26];
        for(int i=0;i<s.length();i++){
            freq[s.charAt(i) - 'a']++;
        }

        int dist=0;
        for(int i=0;i<26;i++){
            if(freq[i]>0){
                dist=dist+1;
            }
        }
       if(dist<k){
        return 0;
        }

        java.util.Arrays.sort(freq);
        int delete=0;
        int remove=dist-k;
        for(int i =0;i<26 && remove>0;i++){
            if(freq[i]>0){
                delete=delete+freq[i];
                remove--;

            }
        }
        return delete;

    }
}