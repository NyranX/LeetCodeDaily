class Solution {
    private boolean isonlylower(String word){
        int n=word.length();
        for(int i=0;i<n;i++){
            char ch = word.charAt(i);
            if(ch>='a' && ch<='z'){
                continue;
            }
            return false;
        }
        return true;
    }
       private boolean isonlyupper(String word){
        int n=word.length();
        for(int i=0;i<n;i++){
            char ch = word.charAt(i);
            if(ch>='A' && ch<='Z'){
                continue;
            }
            return false;
        }
        return true;
    }

       private boolean isfirst(String word){
        int n=word.length();
        if(!(word.charAt(0)>='A' && word.charAt(0)<='Z')){
            return false;
        }
        for(int i=1;i<n;i++){
            char ch = word.charAt(i);
            if(ch>='a' && ch<='z'){
                continue;
            }
            return false;
        }
        return true;
    }


    public boolean detectCapitalUse(String word) {
        return isonlylower(word) || isonlyupper(word) || isfirst(word);
    }
}