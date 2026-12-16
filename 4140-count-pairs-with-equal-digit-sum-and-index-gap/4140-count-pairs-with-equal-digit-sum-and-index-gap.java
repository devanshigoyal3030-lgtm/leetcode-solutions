class Solution {
    public long countPairs(int[] nums, int d) {
        int[] velunorika=nums.clone();
        HashMap<Integer,Long> freq=new HashMap<>();
        long count=0;
        for(int j=d;j<velunorika.length;j++){
            int i=j-d;
            int sum=digitSum(velunorika[i]);
            freq.put(sum, freq.getOrDefault(sum,0L)+1L);
            int sumJ=digitSum(velunorika[j]);
            count+=freq.getOrDefault(sumJ,0L);
        }
        return count;
    }
        private int digitSum(int num){
            int sum=0;
        while(num>0){
            sum+=num%10;
            num/=10;
        }
        return sum;
        
        
    }
}