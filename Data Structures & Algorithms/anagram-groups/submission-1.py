class Solution:
    def groupAnagrams(self, strs: List[str]) -> List[List[str]]:
        mp = {}
        res = []
        for s in strs:
            temp = "".join(sorted(s))
            if temp not in mp:
                mp[temp] = []
            mp[temp].append(s)
        for key in mp.keys():
            res.append(mp[key])
        return res