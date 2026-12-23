class Solution {
    public int minDeletion(String s, int k) {
        int count=0;
        HashMap<Character,Integer> hr=new HashMap<>();
        for(int i=0;i<s.length();i++){
            hr.put(s.charAt(i),hr.getOrDefault(s.charAt(i),0)+1);
        }
        while(hr.size()>k){
            char minchar=' ';
            int minfre=Integer.MAX_VALUE;
            for(char ch:hr.keySet()){
                if(hr.get(ch)<minfre){
                    minfre=hr.get(ch);
                    minchar=ch;
                }
            }
            count+=minfre;
            hr.remove(minchar);
        }
        
        return count;
    }
}