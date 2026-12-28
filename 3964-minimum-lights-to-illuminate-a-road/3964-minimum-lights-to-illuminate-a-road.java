class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] lit = new int[n + 1];

        // Mark existing bulbs
        for (int i = 0; i < n; i++) {
            int v = lights[i];

            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);

                lit[left]++;
                lit[right + 1]--;
            }
        }

        // Find illuminated positions
        boolean[] visible = new boolean[n];
        int sum = 0;

        for (int i = 0; i < n; i++) {
            sum += lit[i];
            visible[i] = sum > 0;
        }

        // Install additional bulbs
        int count = 0;
        int i = 0;

        while (i < n) {
            if (visible[i]) {
                i++;
            } else {
                count++;
                i += 3;
            }
        }

        return count;
    }
}