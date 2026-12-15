class Solution {
    public String decodeString(String s) {
        Stack<Integer> numst = new Stack<>();
        Stack<String> charst = new Stack<>();
        int num = 0;
        String st = "";
        for(int i = 0;i<s.length();i++){
            char ch = s.charAt(i);
            if(Character.isDigit(ch)){
                // num = ch;
                num = num * 10 + (ch - '0');
            }
            else if(ch=='['){
                numst.push(num);
                charst.push(st);
            st="";
            num = 0;
            }
            else if(ch==']'){
            int k = numst.pop();
           String prev = charst.pop();
        for(int j = 0; j < k; j++){
              prev = prev + st;
        }
        st = prev;
            }
            else{
            st = st + ch;
            }
        }
        return st;
    }
}