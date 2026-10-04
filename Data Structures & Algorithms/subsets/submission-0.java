class Solution {

	
    public List<List<Integer>> subsets(int[] nums) {
    	
    	List<List<Integer>> subSets = new ArrayList<List<Integer>>();
    	
    	List<Integer> subset = new ArrayList<>();
    	
    	
    	findSubsequnces(0,subset,nums,subSets);
    	
    	return subSets;
    	
        
    }
    
    private void findSubsequnces(int index, List<Integer> subSet, int[] nums, List<List<Integer>> subSets) {
    	
        if (index >= nums.length) {
        	subSets.add(new ArrayList<>(subSet));
            return;
        }
        
        subSet.add(nums[index]);
        findSubsequnces(index+1,subSet,nums,subSets);
        subSet.remove(subSet.size()-1);
        findSubsequnces(index+1, subSet, nums, subSets);
    	
    	
    	
    }

}
