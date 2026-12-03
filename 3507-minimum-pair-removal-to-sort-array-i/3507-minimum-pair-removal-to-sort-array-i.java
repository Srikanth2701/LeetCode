class Solution {
    static class Node{
        int val;
        Node next;
        Node(int v){
            val = v;
        }
    }
    public int minimumPairRemoval(int[] nums) {
        Node head = new Node(nums[0]), curr = head;
        for(int i = 1; i < nums.length; i++){
            curr = curr.next = new Node(nums[i]);
        }
        int ops = 0;
        while(true){
            boolean sorted = true;
            Node minNode = null;
            int minSum = Integer.MAX_VALUE;

            for(curr = head; curr.next != null; curr = curr.next){
                if(curr.val > curr.next.val) sorted = false;
                if(curr.val + curr.next.val < minSum){
                    minSum = curr.val + curr.next.val;
                    minNode = curr;
                }
            }
            if(sorted) return ops;
            minNode.val = minSum;
            minNode.next = minNode.next.next;
            ops++;
        }
    }
}