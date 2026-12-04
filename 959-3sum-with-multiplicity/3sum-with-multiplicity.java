class Solution {
    public int threeSumMulti(int[] arr, int target) {
        Arrays.sort(arr); // 1. Sort the array so two pointers work
        long cnt = 0;     // 2. Use long to prevent overflow
        int MOD = 1_000_000_007;
        for (int i = 0; i < arr.length - 2; i++) {
            int l = i + 1, r = arr.length - 1;
            while (l < r) {
                long sum = (long) arr[i] + (long) arr[l] + (long) arr[r];
                if (sum == target) {
                    if (arr[l] == arr[r]) {
                        long n = r - l + 1;
                        cnt = (cnt + (n * (n - 1)) / 2) % MOD;
                        break;
                    }
                    int ogl = l, ogr = r;
                    l++;
                    r--;
                    while (l <= r && arr[l] == arr[l - 1])
                        l++;
                    while (l <= r && arr[r] == arr[r + 1])
                        r--;

                    long add = (long) (l - ogl) * (ogr - r);
                    cnt = (cnt + add) % MOD;
                } else if (sum > target) {
                    r--;
                } else {
                    l++;
                }
            }
        }
        return (int) cnt;
    }
}
