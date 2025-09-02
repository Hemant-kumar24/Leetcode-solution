class Solution {
    public int removeDuplicates(int[] nums) {
        LinkedHashSet<Integer> set=new LinkedHashSet<>();
        for(int element:nums){
            set.add(element);
        }
        int idx=0;
        for(int ele:set){
            nums[idx]=ele;
            idx++;
        }
        return set.size();
        
    }
  
}