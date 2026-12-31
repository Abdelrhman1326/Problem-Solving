class Solution {
    public int openLock(String[] deadends, String target) {
        if (Arrays.asList(deadends).contains("0000")) return -1;

        ArrayDeque<Pair<String, Integer>> queue = new ArrayDeque<>();
        queue.offer(new Pair<String, Integer>("0000", 0));

        TreeSet<String> visited = new TreeSet<>();
        visited.add("0000");

        while (!queue.isEmpty()) {
            Pair<String, Integer> front = queue.poll();
            String current_code = front.first;
            Integer current_level = front.second;

            if (current_code.equals(target)) return current_level;

            for (int w = 0; w < 4; w++) {
                int initialValue = current_code.charAt(w) - '0';

                // Rotate up
                int up = (initialValue + 1) % 10;
                StringBuilder new_code = new StringBuilder(current_code);
                new_code.setCharAt(w, (char) ('0' + up));

                if (valid(deadends, visited, new_code)) {
                    visited.add(new_code.toString());
                    queue.offer(new Pair<String, Integer>(new_code.toString(), current_level + 1));
                }

                // Rotate down
                int down = (initialValue + 9) % 10;
                new_code = new StringBuilder(current_code);
                new_code.setCharAt(w, (char) ('0' + down));

                if (valid(deadends, visited, new_code)) {
                    visited.add(new_code.toString());
                    queue.offer(new Pair<String, Integer>(new_code.toString(), current_level + 1));
                }
            }
        }

        return -1;
    }

    private boolean valid(String[] deadends, TreeSet<String> visited, StringBuilder code) {
        String current = code.toString();
        return !visited.contains(current) && !Arrays.asList(deadends).contains(current);
    }

    private static class Pair<T, U> {
        T first;
        U second;

        Pair(T first, U second) {
            this.first = first;
            this.second = second;
        }
    }
}