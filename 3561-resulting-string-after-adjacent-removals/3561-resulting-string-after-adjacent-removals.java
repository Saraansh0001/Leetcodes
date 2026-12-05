
class Solution {
    public String resultingString(String s) {

        Stack<Character> st = new Stack<>();

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (!st.isEmpty()) {

                char top = st.peek();

                if (Math.abs(ch - top) == 1 || Math.abs(ch - top) == 25) {
                    st.pop();
                    continue;
                }
            }

            st.push(ch);
        }

        StringBuilder ans = new StringBuilder();

        for (char c : st) {
            ans.append(c);
        }

        return ans.toString();
    }
}
