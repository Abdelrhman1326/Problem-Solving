class Solution {
public:
    static int lengthOfLastWord(string s) {
        int length = 0;
        for (int i = s.length() - 1; i >= 0; i--) {
            if (length == 0 && s[i] == ' ') {
                continue;
            } else if (s[i] == ' ') {
                return length;
            } else {
                length++;
            }
        }
        return length;
    }
};