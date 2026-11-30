class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        // classic backtracking
        List<List<Integer>> ans = new ArrayList<>();
        dfs(ans, new ArrayList<>(), nums, 0);
        return ans;
    }

    public void dfs(List<List<Integer>> ans, List<Integer> curr, int nums[], int i){
        if(i == nums.length){
            ans.add(new ArrayList<>(curr));
            return;
        }
        // take the curr number or leave it
        curr.add(nums[i]);
        dfs(ans, curr, nums, i+1);
        curr.remove(curr.size() - 1);
        dfs(ans, curr, nums, i+1);
    }
}