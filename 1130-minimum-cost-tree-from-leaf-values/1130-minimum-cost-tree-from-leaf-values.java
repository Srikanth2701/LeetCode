class Solution {
    public int mctFromLeafValues(int[] arr) {
        int TotalCost=0;
        Deque<Integer> deque = new ArrayDeque<>();
        deque.push(Integer.MAX_VALUE);

        for(int num : arr){
            while(deque.peek() <= num){
                int mid = deque.pop();
                TotalCost+=mid*Math.min(deque.peek(),num);
            }
            deque.push(num);
        }
        while(deque.size() > 2){
            TotalCost+=deque.pop()*deque.peek();
        }
        return TotalCost;
    }
}