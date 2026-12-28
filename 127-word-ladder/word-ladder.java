class Solution {
    public int ladderLength(String beginWord, String endWord,
                            List<String> wordList) {
        Set<String> available = new HashSet<>(wordList);
        if (!available.contains(endWord)) return 0;
        ArrayDeque<String> q = new ArrayDeque<>();
        q.offer(beginWord);
        available.remove(beginWord);
        int length = 1; 
        while (!q.isEmpty()) {
            int size = q.size();

            for (int k = 0; k < size; k++) {
                String word = q.poll();
                if (word.equals(endWord)) return length;
                char[] chars = word.toCharArray();
                for (int i = 0; i < chars.length; i++) {
                    char original = chars[i];
                    for (char c = 'a'; c <= 'z'; c++) 
                    {
                        if (c == original) continue;
                        chars[i] = c;
                        String next = new String(chars);
                        if (available.remove(next)) 
                            q.offer(next);
                    }
                    chars[i] = original;
                }
            }
            length++;
        }
        return 0;
    }
}