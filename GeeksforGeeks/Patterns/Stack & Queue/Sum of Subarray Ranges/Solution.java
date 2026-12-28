
class Solution {

    public int subarrayRanges(int[] arr) {

        int n = arr.length;

        long sumMax = 0;
        long sumMin = 0;

        int[] stack = new int[n];

        // Calculate contribution as maximum
        int top = -1;

        for (int i = 0; i <= n; i++) {

            while (top >= 0 &&
                   (i == n || arr[stack[top]] < arr[i])) {

                int mid = stack[top--];

                int left = (top == -1) ? -1 : stack[top];
                int right = i;

                long count =
                    (long) (mid - left) * (right - mid);

                sumMax += (long) arr[mid] * count;
            }

            if (i < n) {
                stack[++top] = i;
            }
        }

        // Calculate contribution as minimum
        top = -1;

        for (int i = 0; i <= n; i++) {

            while (top >= 0 &&
                   (i == n || arr[stack[top]] > arr[i])) {

                int mid = stack[top--];

                int left = (top == -1) ? -1 : stack[top];
                int right = i;

                long count =
                    (long) (mid - left) * (right - mid);

                sumMin += (long) arr[mid] * count;
            }

            if (i < n) {
                stack[++top] = i;
            }
        }

        return (int) (sumMax - sumMin);
    }
}
