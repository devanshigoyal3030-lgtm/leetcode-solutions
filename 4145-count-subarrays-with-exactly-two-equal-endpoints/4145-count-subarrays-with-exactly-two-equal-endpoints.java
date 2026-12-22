class Solution {
    public int countSubarrays(int[] nums) {
        HashSet <Integer> set=new HashSet<>();
        int c=0;
        for(int num:nums){
            if(set.contains(num)){
                c++;
            }
        else{
            set.add(num);
        }
        }
        return c;
        
    }
}