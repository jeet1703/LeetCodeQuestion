class Solution {
    public boolean strongPasswordCheckerII(String password) {
        if(password.length() <8)return false;
        boolean low=false,high=false,spec=false,dig=false;
        char prev = '\0';
        for(char i : password.toCharArray()){
            if(i == prev)return false;
            if(Character.isUpperCase(i))high=true;
            else if(Character.isLowerCase(i))low=true;
            else if(Character.isDigit(i))dig=true;
            else if("!@#$%^&*()-+".indexOf(i) >=0)spec=true;
            prev = i;
        }
        return low && high && dig && spec;
    }
}