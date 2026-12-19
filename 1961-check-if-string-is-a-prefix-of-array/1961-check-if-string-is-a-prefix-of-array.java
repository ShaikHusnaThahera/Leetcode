class Solution {
    public boolean isPrefixString(String s, String[] words) {
        // String ans=String.join("",words);
        StringBuilder hr=new StringBuilder();
        for(int i=0;i<words.length;i++){
            hr.append(words[i]);
             if (hr.toString().equals(s)) {
                return true;
            }
         if (hr.length() > s.length()) {
                return false;
            }
        }
        return false;
    }
}