class Solution {
    public int secondHighest(String s) {

        int arr[] = new int[s.length()];
        int k = 0;

        for(int i = 0; i < s.length(); i++) {
            if(Character.isDigit(s.charAt(i))) {
                arr[k] = s.charAt(i) - '0';
                k++;
            }
        }

        Arrays.sort(arr,0,k);
  
        int yes = 1;

        for(int i = k-1; i>=1; i--) {
            if(arr[i]!=arr[i-1]) {
                return arr[i-1];
            }
        
        }

        return -1;
    }
}