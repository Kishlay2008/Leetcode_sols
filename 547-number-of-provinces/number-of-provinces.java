class Solution {
    boolean visited[];
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
       visited = new boolean[n];
        int count = 0;
        for(int i = 0; i < n; i++){
            if(!visited[i]){
                bfs(i,isConnected);
                count++;
            }
        }
        return count;
    }
    public void bfs(int i, int[][] adj){
        visited[i] = true;
        int n = adj.length;
        Queue<Integer> q = new LinkedList<>();
        q.add(i);
        while(q.size() > 0){
            int front = q.remove();
            for(int j = 0; j < n; j++){
                if(adj[front][j] == 1 && !visited[j]){
                    q.add(j);
                    visited[j] = true;
                }
            }
        }
    }
}