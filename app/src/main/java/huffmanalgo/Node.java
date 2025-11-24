package huffmanalgo;

public class Node implements Comparable<Node>{
    public Node left;
    public Node right;
    public int value;
    public String txt;
    public String code;
    public Node(String txt, int value){
        this.value = value;
        this.txt = txt;
        this.left = this.right = null;
        this.code = "";
    }

    @Override
    public int compareTo(Node o) {
        return Integer.compare(this.value, o.value);
    }
}
