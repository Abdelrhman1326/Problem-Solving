class Solution {
    public int twoEggDrop(int n) {
        double ans1 = Math.ceil((double)(-1 + Math.sqrt(1 + (8 * n))) / 2.0);
        double ans2 = Math.ceil((double)(-1 - Math.sqrt(1 + (8 * n))) / 2.0);
        return (int)Math.max(ans1, ans2);
    }
}