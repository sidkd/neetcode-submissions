class KthLargest {


	
	public int k;
	public PriorityQueue<Integer> heap;
	
    public KthLargest(int k, int[] nums) {
        
    	this.k=k;
    	this.heap=new PriorityQueue<Integer>();
    	
    	for(int num : nums) {
    		heap.offer(num);
    		
    		if(heap.size()>k) {
    			heap.poll();
    		}
    	}
    	
    }
    
    public int add(int val) {
        heap.offer(val);
        
        if(heap.size()>k) {
        	heap.poll();
        }
        
        return heap.peek();
    }

}
