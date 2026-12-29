class Solution {
    public boolean isAnagram(String s, String t) {
        Map<Character,Integer> m=new HashMap<>();
        for(char ch:s.toCharArray()){
            m.put(ch,m.getOrDefault(ch,0)+1);
        }
        for(char ch:t.toCharArray()){
            m.put(ch,m.getOrDefault(ch,0)-1);
        }
        for(int val:m.values()){
            if(val!=0) return false;
        }return true;
    }
}