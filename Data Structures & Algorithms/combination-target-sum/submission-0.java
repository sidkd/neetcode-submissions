class Solution {

    private void findCombionations(int index, int[] arr, int target, List<List<Integer>> ans, List<Integer> ds) {
		
		if(index==arr.length) {
			if(target==0) {
				ans.add(new ArrayList<>(ds));
			}
			return;
		}
		
		if(arr[index]<=target) {
			ds.add(arr[index]);
			findCombionations(index, arr, target-arr[index], ans, ds);
			ds.remove(ds.size()-1);
		}
		
		findCombionations(index+1, arr, target, ans, ds);
	}

    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> ans = new ArrayList<List<Integer>>();
		findCombionations(0, nums, target, ans, new ArrayList<>());
		return ans;
    }
}
