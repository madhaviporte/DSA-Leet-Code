class Solution {
    public int[] twoSum(int[] numbers, int target) {
        HashMap<Integer,Integer> map = new HashMap<>();
         int n = numbers.length;
         for(int i=0; i<n; i++){
            int rem = target - numbers[i] ;
            if(map.containsKey(rem)){
                return new int[] {map.get(rem),i+1};
            }else{
                map.put(numbers[i],i+1);
            }
         }
         return new int[]{};
    }
}