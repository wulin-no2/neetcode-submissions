class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        // List<List<String>> res = new ArrayList<>();
        Map<String, List<String>> map = new HashMap<>();
        for(String str : strs){
            // encode
            char[] arr = str.toCharArray();
            Arrays.sort(arr);
            String code = new String(arr);
            
            // check map
            if(map.containsKey(code)){
                map.get(code).add(str);
            }else{
                List<String> list = new ArrayList<>();
                list.add(str);
                map.put(code, list);
            }
        }
        return new ArrayList<>(map.values());
        
    }
}
