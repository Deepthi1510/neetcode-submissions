class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
        char[] sarr=new char[s.length()];
        char[] tarr=new char[t.length()];
        sarr=s.toCharArray();
        tarr=t.toCharArray();
        Arrays.sort(sarr);
        Arrays.sort(tarr);
        for(int i=0;i<s.length();i++){
            if(sarr[i]==tarr[i]){
                continue;
            }
            else{
                return false;
            }
        }
        return true;

    }
}
