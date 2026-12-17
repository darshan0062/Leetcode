class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> s = new Stack<>();

        for (int i : asteroids) {
            boolean alive = true;

            while (alive && !s.isEmpty() && s.peek() > 0 && i < 0) {
                int a = s.peek();
                int b = Math.abs(i);

                if (a < b) {
                    s.pop();
                } else if (a == b) {
                    s.pop();
                    alive = false;
                } else {
                    alive = false;
                }
            }

            if (alive) {
                s.push(i);
            }
        }

        int[] result = new int[s.size()];

        for (int i = 0; i < s.size(); i++) {
            result[i] = s.get(i);
        }

        return result;
    }
}