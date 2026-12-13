class Solution {
    public boolean isVowel(char ch){
        return ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ||
               ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U';
               }
   
    public String sortVowels(String s) {
        int[] freq = new int[128];
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            if(isVowel(ch)){
                freq[ch]++;
            }
        }
        String temp = "AEIOUaeiou";
        int j = 0;
        StringBuilder ans = new StringBuilder(s);
        for(int i=0; i<s.length(); i++){
            if(isVowel(s.charAt(i))){
                while(freq[temp.charAt(j)] == 0){
                    j++;
                }
                ans.setCharAt(i, temp.charAt(j));
                freq[temp.charAt(j)]--;
            }
        }
        return ans.toString();
    }
}