class Solution {
    public String kthDistinct(String[] arr, int k) {
        List<String> list = new ArrayList<>();
        Map<String,Integer> map = new LinkedHashMap<>();

        for(String s:arr){
            map.put(s,map.getOrDefault(s,0)+1);
        }
        for(String s:map.keySet()){
            if(map.get(s)==1){
                list.add(s);
            }
        }
        if(list.size()<k){
            return "";
        }
        return list.get(k-1);
    }
}