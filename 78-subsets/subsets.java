class Solution {
    public void fun(int[] nums, int length, int index, ArrayList<Integer> temp, List<List<Integer>> result){
        if(index==length){
            result.add(new ArrayList<>(temp));
            return;
        }
        fun(nums,nums.length,index+1,temp,result);
        temp.add(nums[index]);
        fun(nums,nums.length,index+1,temp,result);
        temp.remove(temp.size()-1);
        return ;
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        int index = 0;
        ArrayList<Integer> temp = new ArrayList<>();
        fun(nums,nums.length,index,temp,result);
        return result;
    }
}