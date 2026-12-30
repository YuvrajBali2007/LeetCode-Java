class Solution {
    public int[] nextGreaterElements(int[] nums) {
        Deque <Integer> stack = new ArrayDeque<>() ;
        for(int i = 0 ; i<nums.length ; i++) {
            int num = nums[i] ;
            int j = 1;
            boolean found = false;
            while(j<nums.length) {
                int index = (i+j) % nums.length ;
                if(nums[index] > num) {
                    stack.push(nums[index]) ;
                    found = true;
                    break;
                    }
                    else {
                        j++;
                    }
                    
            }
            if(found == false){
                stack.push(-1) ;
            }       
             }
        int [] ans = new int [nums.length] ;
        for(int i = nums.length-1 ; i>=0 ; i-- ){
            ans[i] = stack.pop() ;
        }
        return ans;
     }
}
