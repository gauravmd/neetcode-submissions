class Solution {
    public int minCostConnectPoints(int[][] points) {
        
        int n = points.length;
        Point pArr[] = new Point[n];
        
        for(int i=0; i<n; i++) pArr[i] = new Point(points[i][0], points[i][1], i);

        PriorityQueue<Pair<Point, Point>> pq = new PriorityQueue<>((a, b) -> dist(a.getKey(), a.getValue()) - dist(b.getKey(), b.getValue()));

        boolean seen[] = new boolean[n];

        for(int i=1; i<n; i++)
            pq.offer(new Pair<>(pArr[0], pArr[i]));

        seen[0] = true;

        List<Pair<Point, Point>> list = new ArrayList<>();

        while(!pq.isEmpty()){
            Pair<Point, Point> pair = pq.poll();
            Point p1 = pair.getKey();
            Point p2 = pair.getValue();

            if(seen[p2.i]) continue;

            list.add(pair);
            seen[p2.i] = true;

            for(int i=0; i<n; i++){
                if(seen[i] || i==p2.i) continue;
                pq.offer(new Pair<>(p2, pArr[i]));
            }   
        }

        int min = 0;
        for(Pair<Point, Point> pair: list) min += dist(pair.getKey(), pair.getValue());

        return min;



    }


    private int dist(Point p1, Point p2){
        return Math.abs(p1.x-p2.x) + Math.abs(p1.y-p2.y);
    }
}



class Point{
    int x;
    int y;
    int i;
    Point(int x, int y, int i){
        this.x = x;
        this.y = y;
        this.i = i;
    }
}

/*

PointArr[] = 

see[] = arr

take 1st point and add all the other points as edges

0,0   1,1  1,0   -1,1

T.          T


0,1 -> 2
0,3 -> 2





0,2 -> 1





*/
