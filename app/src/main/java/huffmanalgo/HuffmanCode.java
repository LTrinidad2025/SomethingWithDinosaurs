package huffmanalgo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.PriorityQueue;

public class HuffmanCode {
    HashMap<String, Integer> huffman = new HashMap<String, Integer>();
    Node root;
    ArrayList<String> compressedStrArr;
    public void compress(String str){
        for(int i = 0; i < str.length(); i++){
            String letter = String.valueOf(str.charAt(i));
            if(!huffman.containsKey(letter)){
                huffman.put(letter, 1);
            }else{
                int num = huffman.get(letter) + 1;
                huffman.remove(letter);
                huffman.put(letter, num);
            }
        }
        PriorityQueue<Node> nodes = new PriorityQueue<Node>();
        for(String i : huffman.keySet()){
            nodes.add(new Node(i, huffman.get(i)));
        }

        while(nodes.size() >= 2){
            Node left = nodes.poll();
            Node right = nodes.poll();

            Node n = new Node("Null", left.value + right.value);
            n.left = left;
            n.right = right;

            nodes.add(n);
        }

        root = nodes.poll();
        assignment(root, "");
        preOrderTraversal();
        System.out.println(compressStr(str));
    }

    public void assignment(Node n, String code){
        if(root == null){
            return;
        }
        if(n.left == null && n.right == null){
            n.code = code;
            return;
        }
        assignment(n.left, code + "0");
        assignment(n.right, code + "1");
    }

    public void preOrderTraversal(){
        System.out.println("Character\tFrequency\tCode");
        triggerPOT(root);
    }

    public void triggerPOT(Node n){
        if(root == null){
            return;
        }
        if(n.left == null && n.right == null){
            String str = n.txt;
            if(str.equals(" ")){
                System.out.println("space\t\t" + String.valueOf(n.value) + "\t\t" + n.code);
            }else{
                System.out.println(n.txt + "\t\t" + String.valueOf(n.value) + "\t\t" + n.code);
            }
        }else{
            triggerPOT(n.left);
            triggerPOT(n.right);
        }
    }

    public String compressStr(String str){
        compressedStrArr = new ArrayList<String>();
        String printCode = "";
        for(int i = 0; i < str.length(); i++){
            String letter = String.valueOf(str.charAt(i));
            String code = searchTxt(letter);
            compressedStrArr.add(code);
            printCode += code + " ";
        }
        return printCode;
    }

    public String decompressStr(String code){
        String retText = "";
        String cod = "";
        for(int i = 0; i < code.length(); i++){
            String c = String.valueOf(code.charAt(i));
            if(!c.equals(" ")){
                cod += c;
            }else{
                retText += searchCode(cod);
                cod = "";
            }
        }
        return retText;
    }

    public String searchTxt(String str){
        Node findNode = searchStr(root, str);
        if(findNode == null){
            return "-1";
        }else{
            return findNode.code;
        }
    }

    public String searchCode(String code){
        Node findNode = searchCode(root, code);
        if(findNode == null){
            return "-1";
        }else{
            return findNode.txt;
        }
    }

    public Node searchStr(Node n, String str){
        if(n == null){return null;}
        if(n.left == null && n.right == null){
            if(n.txt.equals(str)){return n;}
            else{return null;}
        }
        Node l = searchStr(n.left, str);
        Node r = searchStr(n.right, str);
        if(l != null && l.txt.equals(str)){return l;
        }else if(r != null && r.txt.equals(str)){return r;
        }else{return null;}
    }

    public Node searchCode(Node n, String cod){
        if(n == null){return null;}
        if(n.left == null && n.right == null){
            if(n.code.equals(cod)){return n;}
            else{return null;}
        }
        Node l = searchCode(n.left, cod);
        Node r = searchCode(n.right, cod);
        
        if(l != null && l.code.equals(cod)){return l;
        }else if(r != null && r.code.equals(cod)){return r;
        }else{return null;}
    }
}
