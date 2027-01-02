class Solution {
    public int secondHighest(String s) {
        HashSet<Character> set = new HashSet<>();
        int n = s.length();
        for(int i = 0 ; i < n ; i++){
            if(s.charAt(i) >= '0' && s.charAt(i) <= '9'){
                set.add(s.charAt(i));
            }
        }
        List<Character> list = new ArrayList<>(set);
        Collections.sort(list);

        if(list.size() > 1){
            return list.get(list.size() -2) - '0';
            //break;
        }else{
            return -1;
            //break;
        }
    }
}