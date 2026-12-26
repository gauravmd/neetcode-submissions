class Twitter {

    Map<Integer, Set<Integer>> follow;
    Map<Integer, List<Tweet>> tweets;
    int time = 0;

    public Twitter() {
        follow = new HashMap<>();
        tweets = new HashMap<>();
    }
    
    public void postTweet(int userId, int tweetId) {
        if(!follow.containsKey(userId)){
            follow.put(userId, new HashSet<>());
            follow.get(userId).add(userId);
        }
        var tweet = new Tweet(tweetId, time++);
        if(!tweets.containsKey(userId)) tweets.put(userId, new ArrayList<>());
        tweets.get(userId).add(tweet);
    }

    private int val(Pair<Integer, List<Tweet>> pair){
        int index = pair.getKey();
        List<Tweet> list = pair.getValue();
        return list.get(index).time;
    }
    
    public List<Integer> getNewsFeed(int userId) {
        
        List<Integer> out = new ArrayList<>();
        PriorityQueue<Pair<Integer, List<Tweet>>> pq = new PriorityQueue<>((a, b) -> val(b) - val(a));
        
        for(int user: follow.get(userId)){
            if(!tweets.containsKey(user)) continue;
            List<Tweet> list = tweets.get(user);
            if(!list.isEmpty()){
                pq.offer(new Pair<>(list.size()-1, list));
            }
        }

        while(out.size()<10 && !pq.isEmpty()){
            var pair = pq.poll();
            int index = pair.getKey();
            List<Tweet> list = pair.getValue();
            out.add(list.get(index).id);
            if(index>0){
                pq.offer(new Pair<>(index-1, list));
            }
        }

        return out;

    }
    
    public void follow(int followerId, int followeeId) {
        if(followerId==followeeId) return ;
        if(!follow.containsKey(followerId)){
            follow.put(followerId, new HashSet<>());
            follow.get(followerId).add(followerId);
        }
        follow.get(followerId).add(followeeId);
    }
    
    public void unfollow(int followerId, int followeeId) {
        if(followerId==followeeId) return ;
        follow.get(followerId).remove(followeeId);
    }
}

class Tweet{
    int id;
    int time;
    Tweet(int id, int time){
        this.id = id;
        this.time = time;
    }
}
