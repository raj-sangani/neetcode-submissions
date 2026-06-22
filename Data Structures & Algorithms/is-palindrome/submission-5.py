import re

class Solution:
    def isPalindrome(self, s: str) -> bool:

        s = re.sub(r'[^a-zA-Z0-9]','',s).lower()
        print(s)

        left, right = 0 , len(s) - 1
        res = True

        while left< right and right > left:
            if s[left] == s[right]:
                left += 1
                right -= 1
            else:
                res = False
                break
        return res