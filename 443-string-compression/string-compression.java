class Solution {
    public int compress(char[] chars) {
        int r=0;
        int w=0;
        while(r<chars.length){
            char cur=chars[r];
            int c=0;
            while(r<chars.length && chars[r]==cur){
                c++;
                r++;
            }
            chars[w++]=cur;
            if(c>1){
                String countstr=String.valueOf(c);
                for(int i=0;i<countstr.length();i++){
                    chars[w]=countstr.charAt(i);
                    w++;
                }
            }
        }
        return w;
    }
}