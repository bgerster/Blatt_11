package h1;

public class H1_main {
public static void main(String[] args) {

    Node e = new Node (null);
    Node d = new Node (e);
    Node c = new Node (d);
    Node b = new Node (c);
    Node a = new Node (b);

    System.out.println(distance(a,a));
}

public static int distance (Node x, Node y) {
    
    int abstand=0;
    if(x == y) {
        return abstand;
    }
    else {
        return 1+ distance(x.getNext(), y);
    }
}
}
