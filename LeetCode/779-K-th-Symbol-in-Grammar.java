class Solution {
    public int kthGrammar(int n, int k) {
        //                              0
        //              01                              10
        //      01              10              10              01
        //  01      10      10      01      10      01      01      10
        // 01 10   10 01   10 01   01 10   10 01   01 10   01 10   10 01

        // children of i = 2i and 2i + 1
        // parent of i = i / 2
        // index of first in the level = 2**n

        int index = (int)Math.pow(2, n - 1) + k - 1;
        int sideOfBit = k % 2 == 0 ? 1 : 0;
        int sideOfChild = 0;
        int parent = index / 2;
        while (parent > 1) {
            int newParent = parent / 2;
            if (newParent * 2 != parent) {
                if (sideOfChild == 0) sideOfChild = 1;
                else sideOfChild = 0;
            }
            parent = newParent;
        }

        if (sideOfChild == 0 && sideOfBit == 0) return 0;
        if (sideOfChild == 0 && sideOfBit == 1) return 1;
        if (sideOfChild == 1 && sideOfBit == 0) return 1;
        if (sideOfChild == 1 && sideOfBit == 1) return 0;
        return 0;
    }
}