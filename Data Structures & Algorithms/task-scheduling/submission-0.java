class Solution {
    public int leastInterval(char[] tasks, int n) {
        
        
    	int[] count = new int[26];
    	
    	for(char ch : tasks) {
    		count[ch-'A']++;
    	}
    	
    	PriorityQueue<Integer> pq = new PriorityQueue<Integer>(Collections.reverseOrder());
    	
    	for(int i:count) {
    		if(i>0) {
    			pq.offer(i);
    		}
    	}
    	
    	int time=0;
    	
    	while(!pq.isEmpty()) {
    		
    		ArrayList<Integer> held = new ArrayList<Integer>();
    	
    		for(int i=0;i<=n;i++) {
    			time++;
    			
    			if(!pq.isEmpty()) {
    				int cnt = pq.poll()-1;
    				if(cnt>0) held.add(cnt);
    			}

                if (pq.isEmpty() && held.isEmpty()) {
                    break;
                }
    			
    		}
    		
    		for(int c : held) {
    			pq.add(c);
    		}
    	}
    	
    	return time;
    
    }
}
