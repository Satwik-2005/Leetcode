class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Map<Integer, Integer> map = new HashMap<>();

        for(int i=0;i<bulbs.size();i++) {
            int val = bulbs.get(i);
            map.put(val, map.getOrDefault(val, 0) + 1);
        }

        List<Integer> list = new ArrayList<>();

        for(Map.Entry<Integer, Integer> mp : map.entrySet()) {
            int key = mp.getKey();
            int val = mp.getValue();

            if(val % 2 == 1)
                list.add(key);
        }

        Collections.sort(list);
        return list;
    }
}