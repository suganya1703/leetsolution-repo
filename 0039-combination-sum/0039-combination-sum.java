 import java.util.*;

class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {

        List<List<Integer>> ans = new ArrayList<>();
        int[] current = new int[target + 1];

        solve(0, candidates, target, current, 0, ans);

        return ans;
    }

    void solve(int index, int[] candidates, int target,
               int[] current, int size, List<List<Integer>> ans) {

        if (target == 0) {
            List<Integer> temp = new ArrayList<>();

            for (int i = 0; i < size; i++) {
                temp.add(current[i]);
            }

            ans.add(temp);
            return;
        }

        if (index == candidates.length || target < 0) {
            return;
        }

        // Pick
        current[size] = candidates[index];

        solve(index, candidates, target - candidates[index],
              current, size + 1, ans);

        // Skip
        solve(index + 1, candidates, target,
              current, size, ans);
    }
}