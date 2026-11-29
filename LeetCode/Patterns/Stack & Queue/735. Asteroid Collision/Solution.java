class Solution {

    public int[] asteroidCollision(int[] asteroids) {

        Stack<Integer> stack = new Stack<>();

        for (int curr : asteroids) {

            if (curr > 0) {
                stack.push(curr);
            } else {

                while (!stack.isEmpty()
                        && stack.peek() > 0
                        && stack.peek() < -curr) {
                    stack.pop();
                }

                if (!stack.isEmpty()
                        && stack.peek() > 0
                        && stack.peek() == -curr) {
                    stack.pop();
                }

                else if (stack.isEmpty() || stack.peek() < 0) {
                    stack.push(curr);
                }
            }
        }

        int[] ans = new int[stack.size()];

        for (int i = 0; i < ans.length; i++)
            ans[i] = stack.get(i);

        return ans;
    }
}