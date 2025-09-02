//

// 125. Valid Palindrome
class Solution {
    public String validstring(String str){
        StringBuilder sb=new StringBuilder();
        str=str.toLowerCase();
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(Character.isAlphabetic(ch) || Character.isDigit(ch) ){
                sb.append(ch);
            }
        }
        return sb.toString();
    }
    public boolean isPalindrome(String s) {
        
        s=validstring(s);
        int start=0;
        int end=s.length()-1;
        boolean flag=true;
        while(start<end){
            if(s.charAt(start)!=s.charAt(end)){
                flag=false;
                break;
            }
            start++;
            end--;
        }
        return flag;

    }
}