import java.util.*;

class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Map<Integer, Integer> freq = new TreeMap<>();
        for (int num : candidates) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        List<int[]> counts = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            counts.add(new int[]{entry.getKey(), entry.getValue()});
        }

        List<List<Integer>> result = new ArrayList<>();
        backtrack(counts, 0, target, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(
            List<int[]> counts,
            int index,
            int remaining,
            List<Integer> current,
            List<List<Integer>> result) {
        if (remaining == 0) {
            result.add(new ArrayList<>(current));
            return;
        }
        if (index == counts.size()) {
            return;
        }

        int value = counts.get(index)[0];
        int maxUse = Math.min(counts.get(index)[1], remaining / value);

        // Try using `value` 0, 1, ..., maxUse times
        for (int k = 0; k <= maxUse; k++) {
            for (int c = 0; c < k; c++) {
                current.add(value);
            }
            backtrack(counts, index + 1, remaining - k * value, current, result);
            for (int c = 0; c < k; c++) {
                current.remove(current.size() - 1);
            }
        }
    }
}