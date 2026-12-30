
package lostlinkdatastructure;


public class Node {
    private itemReport data ; 
    private Node next ;

    public Node(itemReport data) {
        this.data = data;
    }

    public itemReport getData() {
        return data;
    }

    public void setData(itemReport data) {
        this.data = data;
    }

    public Node getNext() {
        return next;
    }

    public void setNext(Node next) {
        this.next = next;
    }
    
    
}
