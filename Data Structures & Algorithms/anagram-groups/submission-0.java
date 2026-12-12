class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {


    HashMap<String, List<String>>memory = new HashMap<>();
    List<List<String> >result = new ArrayList<>();

        for(String str : strs){
            char[] c = str.toCharArray();
            Arrays.sort(c);
            String sortedStr = new String(c);
        if(!memory.containsKey(sortedStr)){
            memory.put(sortedStr, new ArrayList<String>());
        }
        memory.get(sortedStr).add(str);
        }

        for(List<String> key : memory.values()){
            result.add(key);
        }

        return result;
        
    }
}
