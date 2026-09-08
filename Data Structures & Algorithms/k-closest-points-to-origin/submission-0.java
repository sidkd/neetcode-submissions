class Solution {
    public int[][] kClosest(int[][] points, int k) {
        
        
    	PriorityQueue<int[]> kClosetPoints = new PriorityQueue<>((a, b) -> b[0] - a[0]);
    	
    	for(int[] point : points) {
    		int x = point[0];
    		int y = point[1];
    		
    		int distance = x*x+y*y;
    		
    		kClosetPoints.offer(new int[] {distance,x,y});
    		
    		if(kClosetPoints.size()>k) {
    			kClosetPoints.poll();
    		}
    		
    	}
    	
        int[][] result = new int[k][2];
        for (int i = 0; i < k; i++) {
            int[] entry = kClosetPoints.poll();
            result[i][0] = entry[1];
            result[i][1] = entry[2];
        }
        
        return result;

    

    }
}
