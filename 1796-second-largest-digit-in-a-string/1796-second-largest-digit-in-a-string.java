class Solution {
    public int secondHighest(String s) {
        int max = -1;
        int second = -1;

        for (int i = 0; i < s.length(); i++) {
            char hold = s.charAt(i);

            if (hold >= '0' && hold <= '9') {
                int num = hold - '0';

                if (num > max) {
                    second = max;
                    max = num;
                } 
                else if (num > second && num < max) {
                    second = num;
                }
            }
        }

        return second;
    }
}