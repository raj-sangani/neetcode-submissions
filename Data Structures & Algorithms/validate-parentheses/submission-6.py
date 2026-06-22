class Solution:
    def isValid(self, s: str) -> bool:
        mp = { ')':'(', ']':'[', '}':'{'}
        stack = []

        for element in s:
            if element in mp and stack:
                if mp[element]==stack[-1]:
                    stack.pop()
                else:
                    return False
            elif element not in mp:
                stack.append(element)
            else:
                return False
        
        if not stack:
            return True
        return False
                

        