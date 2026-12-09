class Solution {
    class Node{
        Node[] children=new Node[26];
        int count=0;
    }

    private void insert(Node root,String str){
        Node curr=root;
        for(char c:str.toCharArray()){
            int p=c-'a';
            if(curr.children[p]== null){
                curr.children[p]=new Node();
            }
            curr=curr.children[p];
            curr.count++;
        }
    }

    public String longestCommonPrefix(String[] strs) {
        Node root=new Node();
        StringBuilder prefix= new StringBuilder();

        int total=strs.length;

        for(String s:strs){
            insert(root,s);
        }

        Node curr=root;

        for(char c:strs[0].toCharArray()){
            int p=c - 'a';
            curr=curr.children[p];

            if(curr!=null && curr.count==total){
                prefix.append(c);

            }else{
                break;
            }

        }

        return prefix.toString();
        
    }
}