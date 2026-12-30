class Solution {
    public List<String> validateCoupons(String[] code, String[] businessLine, boolean[] isActive) {
        int n = code.length;

        Set<String> set = new HashSet<>();
        List<String[]> list = new ArrayList<>();
        
        String regex = "^[a-zA-Z0-9_]+$";

        set.add("electronics");
        set.add("grocery");
        set.add("pharmacy");
        set.add("restaurant");

        List<String> myOrder = Arrays.asList("electronics", "grocery", "pharmacy", "restaurant");

        for(int i=0;i<n;i++) {
            String word = code[i];
            String business = businessLine[i];
            boolean bl = isActive[i];

            if(!bl  ||  !set.contains(business)  ||  !word.matches(regex))
                continue;

            list.add(new String[]{business, word});
        }

        list.sort((a, b) -> {
            int x = myOrder.indexOf(a[0]);
            int y = myOrder.indexOf(b[0]);

            if(x != y)
                return Integer.compare(x, y);

            return a[1].compareTo(b[1]);
        });

        List<String> result = new ArrayList<>();

        for(String[] str : list)
            result.add(str[1]);


        return result;
    }
}