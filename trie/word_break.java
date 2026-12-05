
public class word_break {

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

    public static void insert(Node root, String words) {
        for (int i = 0; i < words.length(); i++) {
            int idx = words.charAt(i) - 'a';

            if (root.children[idx] == null) {
                root.children[idx] = new Node();
            }

            if (i == words.length() - 1) {
                root.children[idx].eow = true;
            }

            root = root.children[idx];
        }
    }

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

    public static boolean wordBreak(String words) {

        if (words.length() == 0) {
            return true;
        }

        for (int i = 1; i <= words.length(); i++) {

            String fristsec = words.substring(0, i);
            String secondsec = words.substring(i);

            if (search(root, fristsec) && wordBreak(secondsec)) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {

        String words[] = {"i", "like", "sam", "samsung", "editor"};

        String key = "ilikesamsung";

        for (int i = 0; i < words.length; i++) {
            insert(root, words[i]);
        }

        System.out.println(wordBreak(key));
    }
}