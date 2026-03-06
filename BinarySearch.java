import java.util.Arrays;

class BinarySearch {

    static boolean isPossibleBooks(int[] pages, int students, int maxPages) {
        int count = 1, sum = 0;

        for (int p : pages) {
            if (p > maxPages) return false;

            if (sum + p > maxPages) {
                count++;
                sum = p;
                if (count > students) return false;
            } else {
                sum += p;
            }
        }
        return true;
    }

    static int allocateBooks(int[] pages, int students) {
        int low = 0, high = 0, ans = -1;

        for (int p : pages) high += p;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (isPossibleBooks(pages, students, mid)) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans;
    }

    static boolean canPlaceCows(int[] stalls, int cows, int dist) {
        int count = 1, last = stalls[0];

        for (int i = 1; i < stalls.length; i++) {
            if (stalls[i] - last >= dist) {
                count++;
                last = stalls[i];
                if (count == cows) return true;
            }
        }
        return false;
    }

    static int aggressiveCows(int[] stalls, int cows) {
        Arrays.sort(stalls);
        int low = 1, high = stalls[stalls.length - 1] - stalls[0], ans = 0;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (canPlaceCows(stalls, cows, mid)) {
                ans = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] pages = {12, 34, 67, 90};
        int students = 2;

        int[] stalls = {1, 2, 4, 8, 9};
        int cows = 3;

        System.out.println(allocateBooks(pages, students));
        System.out.println(aggressiveCows(stalls, cows));
    }
}