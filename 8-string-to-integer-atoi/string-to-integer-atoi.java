class Solution {
    public int myAtoi(String s) {
        if(s==null) return 0;
        String st = s.trim();
        if(st.isEmpty())return 0;
        int i=0;
        int sign =1;
        if(st.charAt(i)== '-' || st.charAt(i)=='+'){
            sign=(st.charAt(i)=='-')?-1:1;
            i++;
        }
        long res=0;
        while(i<st.length() && Character.isDigit(st.charAt(i))){
            int digit=st.charAt(i)-'0';
            res=res*10 + digit;
            if(res*sign > Integer.MAX_VALUE){
                return Integer.MAX_VALUE;
            }else if (res * sign < Integer.MIN_VALUE) {
                return Integer.MIN_VALUE;
            }
            i++;
        }
        return (int) (sign*res);
    }
}