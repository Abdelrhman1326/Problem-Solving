class Solution {
    private boolean canBrustBalloon(int[][] points, int[] balloon, int arrowPosition) {
        if (balloon[0] <= arrowPosition && arrowPosition <= balloon[1])
            return true;

        return false;
    }

    public int findMinArrowShots(int[][] points) {
        int arrowsCounter = 0;
        ArrayList<int[]> currentBrustAbleBalloons = new ArrayList<>();
        Arrays.sort(points, (a, b) -> Integer.compare(a[0], b[0]));

        for (int i = 0; i < points.length; i++) {
            int brustableCount = 0;
            int arrowNewPosition = points[i][0];
            for (int[] balloon : currentBrustAbleBalloons) {
                if (canBrustBalloon(points, balloon, arrowNewPosition)) {
                    brustableCount++;
                }
            }

            if (brustableCount == currentBrustAbleBalloons.size()) {
                // all previous balloons still brustable even when we moved the arrow forward
                currentBrustAbleBalloons.add(points[i]);
            } else {
                // we already had the max burstable count, moving the arrow forward will make a lone balloon
                arrowsCounter++;
                currentBrustAbleBalloons.clear();
                currentBrustAbleBalloons.add(points[i]);
            }
        }

        return arrowsCounter + 1;
    }
}