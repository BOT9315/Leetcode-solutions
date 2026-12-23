
class Solution {
    public boolean validMountainArray(int[] arr) {

        int n = arr.length;

        if (n < 3) {
            return false;
        }
        int i = 0;
        // Step 1: Move upward
        while (i < n - 1 && arr[i] < arr[i + 1]) {
            i++;
        }
        // Peak cannot be first or last
        if (i == 0 || i == n - 1) {
            return false;
        }
        // Step 2: Move downward
        while (i < n - 1 && arr[i] > arr[i + 1]) {
            i++;
        }
        // Must reach the last element
        return i == n - 1;
    }
}
