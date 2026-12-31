class Solution {

    public List<List<Integer>> permute(int[] nums) {

        List<List<Integer>> result = new ArrayList<>();

        solve(nums, new ArrayList<>(), result);

        return result;
    }

    private void solve(int[] nums,
                       List<Integer> path,
                       List<List<Integer>> result) {

        if (path.size() == nums.length) {
            result.add(new ArrayList<>(path));
            return;
        }

        for (int i = 0; i < nums.length; i++) {

            if (path.contains(nums[i])) {
                continue;
            }

            path.add(nums[i]);

            solve(nums, path, result);

            path.remove(path.size() - 1);
        }
    }
}