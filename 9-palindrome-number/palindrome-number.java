class Solution {
    public boolean isPalindrome(int x) {
        String s = "";
        String num = Integer.toString(x);
        for(int i=num.length()-1;i>=0;i--){
            s = s+num.charAt(i);
        }
         if(s.equals(num)){
            return true;
        }
        else{
        return false;
        }
        
    }
}