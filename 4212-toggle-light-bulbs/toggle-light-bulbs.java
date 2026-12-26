class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        ArrayList<Integer> list = new ArrayList<>();
        int[] freq = new int[101];
        for(int bulb : bulbs){
            freq[bulb]++;
        }
        for(int i = 0; i < 101; i++){
            if(freq[i] % 2 == 1){
                list.add(i);
            }
        }
        return list;
    }
}