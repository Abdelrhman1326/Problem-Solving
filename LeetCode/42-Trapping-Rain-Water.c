int max(int v1, int v2) {
    if (v1 >= v2) return v1;
    else return v2;
}

int min(int v1, int v2) {
    if (v1 <= v2) return v1;
    else return v2;
}

int trap(int* height, int heightSize) {
    int pref_max_height[heightSize];
    int suf_max_height[heightSize];

    pref_max_height[0] = *(height);
    for (int i = 1; i < heightSize; i++) {
        pref_max_height[i] = max(*(height + i), pref_max_height[i - 1]);
    }

    suf_max_height[heightSize - 1] = *(height + heightSize - 1);
    for (int i = heightSize - 2; i >= 0; i--) {
        suf_max_height[i] = max(*(height + i), suf_max_height[i + 1]);
    }

    int trappd = 0;
    for (int i = 1; i < heightSize - 1; i++) {
        int val = min(pref_max_height[i - 1], suf_max_height[i + 1]) - *(height + i);
        trappd += val > 0 ? val : 0;
    }

    return trappd;
}