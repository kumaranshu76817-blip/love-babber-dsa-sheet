
public class insert_in_trie {
    static class Node {
        Node[] children;
        boolean eow;

        Node() {
            children = new Node[26];
            for (int i = 0; i < 26; i++) {
                children[i] = null;
            }
            eow = false;
        }

    }

    static Node root = new Node();

    public static void insert(String word) {
        for (int i = 0; i < word.length(); i++) {
            int idx = word.charAt(i) - 'a';

            if (root.children[i] == null) {
                root.children[idx] = new Node();
            }

            if (i == word.length() - 1) {
                root.children[idx].eow = true;
            }

            root = root.children[idx];
        }
    }

    // serach funciotn for trie data structure
    public static boolean search(Node root, String words) {
        Node curr = root;

        for (int i = 0; i < words.length(); i++) {
            int idx = words.charAt(i) - 'a';

            if (curr.children[idx] == null) {
                return false;
            }

            curr = curr.children[idx];

            if (i == words.length() - 1 && curr.eow == false) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        String word[] = { "the", "a", "there", "their", "any" };
        for (int i = 0; i < word.length; i++) {
            insert(word[i]);
        }
    }
}
