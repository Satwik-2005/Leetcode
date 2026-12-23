class Solution {
    public ArrayList<ArrayList<String>> findSequences(String[] words, String s, String e) {
        Set<String> uniqueWords = new HashSet<>(Arrays.asList(words));

        ArrayList<String> list = new ArrayList<>();
        ArrayList<String> usedOnLevel = new ArrayList<>();
        Queue<ArrayList<String>> queue = new LinkedList<>();

        list.add(s);
        queue.add(list);
        usedOnLevel.add(s);

        int level = 0;
        ArrayList<ArrayList<String>> ans = new ArrayList<>();

        while (!queue.isEmpty()) {
            ArrayList<String> vector = queue.poll();

            if (vector.size() > level) {
                level = vector.size();
                for (String word : usedOnLevel) {
                    uniqueWords.remove(word);
                }
                usedOnLevel.clear();
            }

            String word = vector.get(vector.size() - 1);

            if (word.equals(e)) {
                if (ans.size() == 0 || ans.get(0).size() == vector.size()) {
                    ans.add(vector);
                }
            }

            for (int i = 0; i < word.length(); i++) {
                for (char ch = 'a'; ch <= 'z'; ch++) {
                    char[] replacedCharArray = word.toCharArray();
                    replacedCharArray[i] = ch;
                    String replacedString = new String(replacedCharArray);

                    if (uniqueWords.contains(replacedString)) {
                        vector.add(replacedString);
                        ArrayList<String> temp = new ArrayList<>(vector);
                        queue.add(temp);
                        usedOnLevel.add(replacedString);
                        vector.remove(vector.size() - 1);
                    }
                }
            }
        }

        return ans;
    }
}
