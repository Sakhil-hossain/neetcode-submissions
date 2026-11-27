class Solution {
    public static List<List<String>> groupAnagrams(String[] strs) {
        Map<String , List<String>> map = new HashMap<>();

        for(String s : strs){
            char[] str = s.toCharArray();
            Arrays.sort(str);
             String key = new String(str);

             map.putIfAbsent(key , new ArrayList<>());
             map.get(key).add(s);
        }

        return new ArrayList<>(map.values());
        
    }

    public static void main(String[]args){
        String[]strs={"act","pots","tops","cat","stop","hat"};
       
       System.out.println(groupAnagrams(strs));
    }
}
