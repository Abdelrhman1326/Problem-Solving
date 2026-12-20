class Solution {
    void dfs(int[][] image, int i, int j, int color, int originalColor) {
        if (i < 0 || j < 0) return;
        if (i > image.length - 1 || j > image[i].length - 1) return;
        if (image[i][j] != originalColor) return;

        // mutate the color
        image[i][j] = color;

        // explore adjacent pixles
        dfs(image, i + 1, j, color, originalColor);
        dfs(image, i, j + 1, color, originalColor);
        dfs(image, i - 1, j, color, originalColor);
        dfs(image, i, j - 1, color, originalColor);
    }

    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        if (image[sr][sc] == color) return image;
        dfs(image, sr, sc, color, image[sr][sc]);
        return image;
    }
}