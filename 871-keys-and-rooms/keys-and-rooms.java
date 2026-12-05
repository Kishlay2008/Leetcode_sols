class Solution {
    boolean [] visited;
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n = rooms.size();
        visited = new boolean[n];
        bfs(0,rooms);
        for(boolean ele : visited){
            if(!ele) return false;
        }
        return true;
    }
    public void bfs(int i, List<List<Integer>> adj){
        visited[i] = true;
        int n = adj.size();
        Queue<Integer> q = new LinkedList<>();
        q.add(i);
        while(q.size() > 0){
            int front = q.remove();
            for(int ele : adj.get(front)){
                if(!visited[ele]){
                    q.add(ele);
                    visited[ele] = true;
                }
            }
        }
    }
}