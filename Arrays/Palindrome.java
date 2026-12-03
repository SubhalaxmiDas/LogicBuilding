class Solution {
    public boolean isPalindrome(int x) 
    {
        if(x < 0) {
            return false;
        }
        int num = x;
        long rev = 0;

        while(num != 0) {
            int digit = num % 10;
            rev = rev * 10 + digit;
            num = num / 10;
        }

        if(x == rev) 
        {
            return true;
        }
        else 
        {
            return false;
        }
    }
}

OP: x=121
    true
