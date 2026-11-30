class Solution {

    	private void findCombionations(int index, int[] arr, int target, List<List<Integer>> ans, List<Integer> ds) {
		
		if(target==0) {
			ans.add(new ArrayList<Integer>(ds));
			return;
		}
		
		for(int i=index;i<arr.length;i++) {
			if(i>index && arr[i]==arr[i-1]) continue;
			if(arr[i]>target) break;
			
			ds.add(arr[i]);
			findCombionations(i+1, arr, target-arr[i], ans, ds);
			ds.remove(ds.size()-1);
		}
	}

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<List<Integer>>();
    	Arrays.sort(candidates);
    	findCombionations(0, candidates, target, ans, new ArrayList<>());
    	return ans;
    }
}
