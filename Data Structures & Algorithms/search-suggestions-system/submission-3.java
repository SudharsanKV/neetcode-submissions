class TrieNode {
    TrieNode[] children;
    List<String> wordsList;
    public TrieNode(){
        children = new TrieNode[26];
        wordsList = new ArrayList<>();
    }

}
class Solution {
    public List<List<String>> suggestedProducts(String[] products, String searchWord) {
        Arrays.sort(products);
        TrieNode root = new TrieNode();
        for(String product : products){
            addWord(product, root);
        }

        List<List<String>> result = new ArrayList<>();
        TrieNode curr = root;
        for(char ch : searchWord.toCharArray()){
            if(curr != null){
                curr = curr.children[ch - 'a'];
            }
            result.add(curr == null ? new ArrayList<>() : curr.wordsList);
        }
        return result;
    }

    public void addWord(String word, TrieNode root){
        TrieNode curr = root;
        for(char ch : word.toCharArray()){
            if(curr.children[ch - 'a'] == null){
                curr.children[ch - 'a'] = new TrieNode();
            }
            curr = curr.children[ch - 'a'];
            if(curr.wordsList.size() < 3){
                curr.wordsList.add(word);
            }
        }
    }

}
