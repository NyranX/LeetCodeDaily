class Solution {
    public int[] frequencySort(int[] nums) {
        Map<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
          Integer[] arr = Arrays.stream(nums)
                              .boxed()
                              .toArray(Integer[]::new);

        Arrays.sort(arr,(a,b) ->{
            if(!map.get(a).equals(map.get(b))){
               return map.get(a)-map.get(b);
            }
            return b-a;
        });
        for(int i=0;i<nums.length;i++){
            nums[i]=arr[i];
        }
        return nums;
    }
}