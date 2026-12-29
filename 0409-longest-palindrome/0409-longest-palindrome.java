// class Solution {
//     public int longestPalindrome(String s) {
//         int[] char_counts=new int [128];
//         for(char c:s.toCharArray()){
//             char_counts[c]++;
//         }
//         int result=0;
//         for(Integer char_count:char_counts){
//             result+=char_count/2*2;
//             if(result%2==0 && char_count%2 ==1){
//                 result+=1;
//             }
//         }
//         return result;
//     }
// }
class Solution {
    public int longestPalindrome(String s) {
        int[] count = new int[128];
        for(char c : s.toCharArray()) {
            count[c]++;
        }
        int ans = 0;
        for(int x : count) {
            ans += (x/2) * 2;
            if(ans % 2 == 0 && x % 2 == 1) {
                ans++;
            }
        }
        return ans;
    }
}