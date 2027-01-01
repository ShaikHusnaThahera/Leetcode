class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer,Integer> hr=new HashMap<>();
        ArrayList<Integer> ans=new ArrayList<>();
        for(int i=0;i<bulbs.size();i++){
            hr.put(bulbs.get(i),hr.getOrDefault(bulbs.get(i),0)+1);
        }
        for(int key:hr.keySet()){
            if(hr.get(key)%2!=0){
                ans.add(key);
            }
        }
        Collections.sort(ans);
        return ans;
    }
}