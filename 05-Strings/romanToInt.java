class Solution {
    public int romanToInt(String s) {
        int sum = 0;

        for(int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if(ch == 'I') {
                sum += 1;
            }
            else if(ch == 'V') {
                if(i > 0 && s.charAt(i-1) == 'I') {
                    sum -= 2;
                }
                sum += 5;
            }
            else if(ch == 'X') {
                if(i > 0 && s.charAt(i-1) == 'I') {
                    sum -= 2;
                }
                sum += 10;
            }
            else if(ch == 'L') {
                if(i > 0 && s.charAt(i-1) == 'X') {
                    sum -= 20;
                }
                sum += 50;
            }
            else if(ch == 'C') {
                if(i > 0 && s.charAt(i-1) == 'X') {
                    sum -= 20;
                }
                sum += 100;
            }
            else if(ch == 'D') {
                if(i > 0 && s.charAt(i-1) == 'C') {
                    sum -= 200;
                }
                sum += 500;
            }
            else if(ch == 'M') {
                if(i > 0 && s.charAt(i-1) == 'C') {
                    sum -= 200;
                }
                sum += 1000;
            }
        }

        return sum;
    }
}