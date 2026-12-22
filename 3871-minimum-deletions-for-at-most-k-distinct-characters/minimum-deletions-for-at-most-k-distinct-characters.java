class Solution {
    public int minDeletion(String s, int k) {
        int del=0;
        int freq[] = new int [26];
        for(char c:s.toCharArray()){
            freq[c-'a']++;

        }
        Arrays.sort(freq);
        for(int i=0;i<26-k;i++){
            del+=freq[i];
        }
        return del;
    }
}