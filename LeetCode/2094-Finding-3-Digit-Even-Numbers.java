class Solution {
    private void rec(
        List<Integer> digits, Set<Integer> answer, boolean[] used,
        int curr, int length) {

            if (length == 3) {
                if (curr % 2 == 0) answer.add(curr);
                return;
            }

            for (int i = 0; i < digits.size(); i++) {
                if (used[i]) continue;

                // no leading zeros
                if (digits.get(i) == 0 && length == 0) continue;

                used[i] = true; // take
                rec(digits, answer, used, (curr * 10) + digits.get(i), length + 1);
                used[i] = false; // leave
            }
    }

    public int[] findEvenNumbers(int[] digits) {
        // no leading zeros
        // length = 3
        // number[2] % 2 == 0

        List<Integer> digitsList = Arrays.stream(digits).boxed().toList();
        Set<Integer> answer = new TreeSet<>();
        rec(digitsList, answer, new boolean[digitsList.size()], 0, 0);
        return answer.stream().mapToInt(Integer::intValue).toArray();
    }
}