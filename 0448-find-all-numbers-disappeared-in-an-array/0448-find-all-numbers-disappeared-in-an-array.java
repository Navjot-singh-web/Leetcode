class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        int n=nums.length;
        List<Integer> ls= new ArrayList<>();
        for(int i=0;i<n;i++){
            while(nums[i]>=1 && nums[i]<=n && nums[nums[i]-1] != nums[i]){
                int idx=nums[i]-1;
                int temp=nums[i];
                nums[i]=nums[idx];
                nums[idx]=temp;
            }
        }
        for(int i=0;i<n;i++){
            if(nums[i] != i+1)
               ls.add(i+1);
        }
        return ls;
    }
}