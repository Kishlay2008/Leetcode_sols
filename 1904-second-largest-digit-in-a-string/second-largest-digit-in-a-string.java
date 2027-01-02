class Solution {
    public int secondHighest(String s) {
     HashSet<Integer> set = new HashSet<>();
       for(int i = 0; i < s.length(); i++){
        char ch = s.charAt(i);
        if(Character.isDigit(ch)){
            set.add(Integer.parseInt(String.valueOf(ch)));
        }
       } 
        ArrayList<Integer> list = new ArrayList<>(set);
       int max = -1, smax = -1;
       for(int i = 0;i < list.size(); i++){
          if(max < list.get(i)){
            smax = max;
            max = list.get(i);
          }
          else if(smax < list.get(i) && smax != max){
            smax = list.get(i);
          }
       }
       return smax;
    }
}