class Trie {

    class Node{
        Node[] children=new Node[26];
        boolean isEnd=false;
    }

    Node root;

    public Trie() {
        root=new Node();
    }
    
    public void insert(String word) {
        Node curr=root;
        for(int i=0;i<word.length();i++){
            int p=word.charAt(i) -'a';

            if(curr.children[p]==null){
                curr.children[p]=new Node();
            }
            curr=curr.children[p];
        }

        curr.isEnd=true;
        
    }
    
    public boolean search(String word) {
        Node curr=root;
        for(int i=0;i<word.length();i++){
            int p=word.charAt(i) - 'a';

            if(curr.children[p]==null){
                return false;
            }
            curr=curr.children[p];
        }

        return curr.isEnd;
        
    }
    
    public boolean startsWith(String prefix) {
        Node curr=root;
        for(int i=0;i<prefix.length();i++){
            int p=prefix.charAt(i) - 'a';

            if(curr.children[p]==null){
                return false;
            }
            curr=curr.children[p];
        }

        return true;
    
    }
}