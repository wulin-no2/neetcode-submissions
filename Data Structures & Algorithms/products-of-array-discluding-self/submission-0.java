class Solution {
    public int[] productExceptSelf(int[] nums) {
        // traverse twice
        // get prefix product and suffix product
        // then get their product
        int len = nums.length;
        int[] prefix = new int[len];
        int[] suffix = new int[len];
        int[] res = new int[len];
        for(int i = 0 ; i < len ; i ++){
            if(i == 0) prefix[i] = 1;
            else{
                prefix[i] = nums[i - 1] * prefix[ i - 1];
            }
        }
        for(int i = len - 1 ; i >= 0 ; i --){
            if(i == len - 1) suffix[i] = 1;
            else{
                suffix[i] = nums[i + 1] * suffix[ i + 1];
            }
        }
        for(int i = 0 ; i < len ; i ++){
            res[i] = prefix[i] * suffix[i];

        }
        return res;
        
    }
}  
