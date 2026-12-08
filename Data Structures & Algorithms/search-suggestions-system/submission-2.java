class TrieNode {
    TrieNode[] children = new TrieNode[26];
    List<String> top = new ArrayList<>();      // first 3 words through this node
}

class Solution {
    public List<List<String>> suggestedProducts(String[] products, String searchWord) {
        Arrays.sort(products);
        TrieNode root = new TrieNode();
        for (String product : products) {
            addWord(root, product);
        }

        List<List<String>> ans = new ArrayList<>();
        TrieNode curr = root;
        for (char ch : searchWord.toCharArray()) {
            if (curr != null) {
                curr = curr.children[ch - 'a'];
            }
            ans.add(curr == null ? new ArrayList<>() : curr.top);
        }
        return ans;
    }

    private void addWord(TrieNode root, String word) {
        TrieNode curr = root;
        for (char ch : word.toCharArray()) {
            if (curr.children[ch - 'a'] == null) {
                curr.children[ch - 'a'] = new TrieNode();
            }
            curr = curr.children[ch - 'a'];
            if (curr.top.size() < 3) {
                curr.top.add(word);
            }
        }
    }
}