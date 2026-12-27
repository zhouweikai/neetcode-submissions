class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int max = 0;
        for (int pile : piles) {
            max = Math.max(max, pile);
        }
        int min = 1;
        int res = max;
        while (min < max) {
            int mid = min + (max - min) / 2;
            long hours = 0;
            for (int pile : piles) {
                hours += pile % mid == 0 ? pile / mid : pile / mid + 1;
            }
            if (hours <= h) {
                res = Math.min(res, mid);
                max = mid;
            } else {
                min = mid + 1;
            }
        }
        return res;
    }
}
