class Solution {
    public int numSubmat(int[][] mat) {
        int n = mat[0].length;
        int[] heights = new int[n];
        int res = 0;
        for(int[] row : mat){
            for(int i = 0; i < n; i++){
                heights[i] = row[i]== 0 ? 0:heights[i] + 1;
            }
            Deque<int[]> deque = new ArrayDeque<>();
            deque.push(new int[] {-1,0,-1});
            for(int i=0; i < n; i++){
                int h = heights[i];
                while(deque.peek()[2] >= h){
                    deque.pop();
                }
                int[] top = deque.peek();
                int j = top[0];
                int prev = top[1];
                int cur = prev + (i-j)*h;
                deque.push(new int[] {i, cur, h});
                res+=cur;
            }
        }
        return res;
    }
}