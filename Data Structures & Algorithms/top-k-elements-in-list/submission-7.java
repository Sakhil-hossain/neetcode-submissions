class Solution {
    public static int[] topKFrequent(int[] nums, int k) {
    
    Map<Integer, Integer> map = new HashMap<>();

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        List<Integer> list = new ArrayList<>(map.keySet());

        list.sort((a, b) -> Integer.compare(map.get(b), map.get(a)));

        return list.subList(0, k)
                   .stream()
                   .mapToInt(Integer::intValue)
                   .toArray();
    }

    public static void main(String[]args){
        int []arr ={1,2,4,1,2,4,5,1,1,2,};    
        int k =2;

       int []result= topKFrequent(arr, k);
       System.out.println(Arrays.toString(result));

}
}