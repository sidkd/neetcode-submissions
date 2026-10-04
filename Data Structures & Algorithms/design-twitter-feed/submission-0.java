class Tweet{
	int id;
	int time;
	
	public Tweet(int id, int time) {
		this.id=id;
		this.time=time;
	}
}

class Twitter {

    Map<Integer, List<Tweet>> tweets;
	
	Map<Integer,HashSet<Integer>> followId;//stores list of users whom the current user follows
	
	int timeStamp = 0;

    public Twitter() {
        tweets = new HashMap<Integer, List<Tweet>>();
    	
    	followId = new HashMap<Integer, HashSet<Integer>>();
    }
    
    public void postTweet(int userId, int tweetId) {
        
        
    	if(!tweets.containsKey(userId)) {
    		tweets.put(userId, new ArrayList<Tweet>());
    	}
    	
    	Tweet newTweet = new Tweet(tweetId, timeStamp++);
    	
    	List<Tweet> tweetList = new ArrayList<Tweet>();
    	
    	tweetList = tweets.get(userId);
    	
    	tweetList.add(0, newTweet);
    	
    	tweets.put(userId, tweetList);
    	
    	
    
    }
    
    public List<Integer> getNewsFeed(int userId) {
        
        
    	PriorityQueue<Tweet> minHeap = new PriorityQueue<Tweet>(
    			new Comparator<Tweet>() {
    				@Override
    				public int compare(Tweet t1, Tweet t2) {
    					return t1.time-t2.time;
    				}
				}
    	);
    	
    	List<Integer> newsFeed = new ArrayList<Integer>();
    	
    	List<Integer> usersId = new ArrayList<Integer>();
    	
    	usersId.add(userId);
    	
    	if(followId.containsKey(userId)) {
    		usersId.addAll(followId.get(userId));
    	}
    	
    	for(int i=0;i<usersId.size();i++) {
    		
    		if(tweets.containsKey(usersId.get(i))) {
        		List<Tweet> userTweeets = tweets.get(usersId.get(i));
        		
        		for(int j=0;j<Math.min(10, userTweeets.size());j++) {
        			minHeap.add(userTweeets.get(j));

                            		if(minHeap.size()>10) {
        			minHeap.poll();
        		}
        		}
        		

    		}

    	}
    	
    	while(!minHeap.isEmpty()) {
    		newsFeed.add(0,minHeap.poll().id);
    	}
    	
    	return newsFeed;
    
    }
    
    public void follow(int followerId, int followeeId) {
        
    	
    	if(followerId==followeeId) return;
    	
    	if(!followId.containsKey(followerId)) {
    		followId.put(followerId, new HashSet<Integer>());
    	}
        
    	followId.get(followerId).add(followeeId);
    
    }
    
    public void unfollow(int followerId, int followeeId) {
        
        
    	if(followId.containsKey(followerId)) {
    		followId.get(followerId).remove(followeeId);
    	}
    
    }
}
