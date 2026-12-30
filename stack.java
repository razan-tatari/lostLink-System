
package lostlinkdatastructure;


public class stack {
    private Node top ; 
    
    public stack(){
        top = null ;
    }
    
    public boolean isEmpty(){
        return top == null ; 
    }
    
    public void push(itemReport report){
        Node newNode = new Node(report);
        newNode.setNext(top);
        top = newNode ;
    }
    
    public itemReport pop(){
        if(isEmpty()){
            return null ;
        }
        itemReport report = top.getData();
        top = top.getNext();
        return report;
    }
    
    public itemReport peek(){
        if(isEmpty()){
            return null ;
        }
        return top.getData();
    }
    
    
}
