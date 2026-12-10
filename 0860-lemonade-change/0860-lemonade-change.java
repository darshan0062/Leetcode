class Solution {
    public boolean lemonadeChange(int[] bills) {
        int five = 0;
        int ten = 0;

        for (int i : bills) {
            if (i == 5) {
                five++;

            } else if (i == 10) {
                ten++;
                if (five >= 1) {
                    five--;
                } else {
                    return false;
                }
            } else if (i == 20) {
                if (five >= 1 && ten >= 1) {
                    five--;
                    ten--;
                } else if (five >= 3) {
                    five = five - 3;
                } else {
                    return false;
                }
            }
        }
        return true;
    }
}