class Solution {
    public boolean isAnagram(String s, String t) {
        int [] bucket = new int[26];

        s = s.replace(" ","");
        t = t.replace(" ","");

        s = s.toLowerCase();
        t = t.toLowerCase();
        
        if(s.length()!=t.length()){
            return false;
        }

        for(int i=0;i<s.length();i++){
            bucket[s.charAt(i) - 'a']++;
        }

        for(int i=0;i<t.length();i++){
            bucket[t.charAt(i) - 'a']--;
        }
        for(int count:bucket){
            if(count!=0){
                return false;
            }
        }
        return true;
    }
}
