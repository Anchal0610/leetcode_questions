class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int []ans = new int[k];
        HashMap<Integer , Integer> map = new HashMap<>();
        for(int i=0 ; i<nums.length ; i++){
            map.put(nums[i] , map.getOrDefault(nums[i] , 0)+1);
        }
        //sort the hashmap according to values 
        ArrayList<Map.Entry<Integer , Integer>> list = new ArrayList<>(map.entrySet());

        list.sort((a,b) -> Integer.compare(b.getValue() , a.getValue()));

        for(int i=0 ; i<k ; i++){
            ans[i] = list.get(i).getKey();
        }
        return ans;
    }
}