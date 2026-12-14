class Solution {
    public String longestCommonPrefix(String[] strs) {
        String base = strs[0];
        int prefix=strs[0].length();
        for(int i=0;i<strs.length;i++){
            int min = Math.min(base.length(),strs[i].length());
            int j=0;
            int count=0;
            while(j<min){
                if(base.charAt(j)==strs[i].charAt(j)){
                    count++;
                }
                else{
                    break;
                }
                j++;
            }
            prefix = Math.min(prefix,count);
        }
        String result = strs[0].substring(0, Math.min(strs[0].length(), prefix)); 
        return result;
    }
}