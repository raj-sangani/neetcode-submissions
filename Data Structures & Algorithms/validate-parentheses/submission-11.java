class Solution {
    public boolean isValid(String s) {
        HashMap<Character,Character> map = new HashMap();
        map.put('}','{');
        map.put(')','(');
        map.put(']','[');
        int top = -1;
        List<Character> c = new ArrayList<Character>();

        int strLen = s.length();
        for(int i=0; i<strLen; i++){
            if(!map.containsKey(s.charAt(i))){
                top++;
                c.add(s.charAt(i));
            }else if(top>=0 && c.get(top)==map.get(s.charAt(i))){
                c.remove(top);
                top --;
            }else{
                return false;
            }
        }
        if(c.isEmpty()){
            return true;
        }
        return false;

    }

}
