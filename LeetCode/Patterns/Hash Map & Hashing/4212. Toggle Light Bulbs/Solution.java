class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> list = new TreeSet<>();
        int n = bulbs.size();

        for(int ele : bulbs) {
            if(list.contains(ele))
                list.remove(ele);
            else
                list.add(ele);
        }

        return new ArrayList<>(list);
    }
}