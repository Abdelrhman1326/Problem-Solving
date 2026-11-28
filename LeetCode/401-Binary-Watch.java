class Solution {
    private static final int[] MIN_LEDS = {1, 2, 4, 8, 16, 32};

    private void min_rec(int m_bits, int cnt, int cur, List<Integer> mins) {
        if (m_bits == 0) {
            if (cur < 60) mins.add(cur);
            return;
        }
        if (cnt == 6) return;
        min_rec(m_bits - 1, cnt + 1, cur + MIN_LEDS[cnt], mins);
        min_rec(m_bits, cnt + 1, cur, mins);
    }

    public List<String> readBinaryWatch(int turnedOn) {
        // 0: 0 | 1: 1, 2, 4, 8 | 2: 3, 5, 6, 9, 10 | 3: 7, 11
        Map<Integer, List<Integer>> hrmp = new HashMap<>();
        hrmp.put(0, Arrays.asList(0));
        hrmp.put(1, Arrays.asList(1, 2, 4, 8));
        hrmp.put(2, Arrays.asList(3, 5, 6, 9, 10));
        hrmp.put(3, Arrays.asList(7, 11));

        List<String> total = new ArrayList<>();
        for (int h = 0; h <= 3 && h <= turnedOn; h++) {
            List<Integer> mins = new ArrayList<>();
            min_rec(turnedOn - h, 0, 0, mins);
            for (int hour : hrmp.get(h)) {
                for (int m : mins) {
                    total.add(hour + ":" + (m < 10 ? "0" : "") + m);
                }
            }
        }
        return total;
    }
}