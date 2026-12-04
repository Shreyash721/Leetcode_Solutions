class Solution {
    public int firstMatchingIndex(String s) {

        char[] arr=s.toCharArray();
        int n=arr.length;
        for(int i=0;i<n;i++){
            if(arr[i]==arr[n-i-1]) return i;
        }

        return -1;
    }
}