
package lostlinkdatastructure;


public class linkedList {
    private Node head ; 
    private Node tail ; 
    private int size ; 
    
    public linkedList(){
        head = null ;
        tail = null ; 
        size = 0 ; 
    }
    
    public boolean isEmpty(){
        return head == null ; 
    }

    public Node getHead() {
        return head;
    }
    
    
    
    public void addFirst(itemReport report){
        Node newNode = new Node(report);
        if(isEmpty()){
            head = newNode ; 
            tail = newNode ; 
        }else {
            newNode.setNext(head);
            head = newNode;
        }
        size++ ; 
    }
    
    public void addLast(itemReport report){
        Node newNode = new Node(report);
        if(isEmpty()){
            head = newNode ; 
            tail = newNode ;
        }else{
            tail.setNext(newNode);
            tail = newNode ;
        }
        size ++ ; 
    }
    
    public void display(){
        if(isEmpty()){
            System.out.println("The List is Empty ");
            return ; 
        }
        
        Node current = head ; 
        while(current != null){ 
            current.getData().displayInfo();
            System.out.println("*********************");
            current = current.getNext();     
        }
    }

    public int Size(){
        return size ;
    }
    
    public itemReport search(int reportID){
        Node current = head;
        while (current != null){
            if (current.getData().getReportId() == reportID) {
            return current.getData();
          }  
        current = current.getNext();
       }
        return null;
    }
    
    
    public boolean delete(int reportID) {
        if (isEmpty()) {
        return false;
    }
        // Case 1: Delete the first node
        if (head.getData().getReportId() == reportID) {
            head = head.getNext();
            size--;
            if (head == null) {
               tail = null;
            }
            return true;
        }
        // Search for the node
        Node current = head;
        while (current.getNext() != null){
            if (current.getNext().getData().getReportId() == reportID){
                Node nodeToDelete = current.getNext();
                current.setNext(nodeToDelete.getNext());
                // If the deleted node is the last node
                if (nodeToDelete == tail){
                   tail = current;
                }
                size--;
                return true;
            }
            current = current.getNext();
        }
         return false;
    }
    
    public boolean update(int reportId , itemReport newData){
        Node current = head;
        while(current != null){
            if (current.getData().getReportId() == reportId) {
            current.setData(newData);
            return true;
            }
            current = current.getNext();
        }
        return false;
    }
    
    public void sortByReportId(){
        if(head == null || head.getNext() == null){
            return ;
        }
        for(int i = 0; i < size - 1; i++){
            Node current = head;
            while(current.getNext() != null){
                if(current.getData().getReportId() > current.getNext().getData().getReportId()){
                     itemReport temp = current.getData();
                     current.setData(current.getNext().getData());
                     current.getNext().setData(temp);
                }
                current = current.getNext();
            }
        }
        System.out.println("Reports sorted by Report ID successfully.");
    }
    
    public void sortByItemName(){
        if(head == null || head.getNext() == null){
            return ;
        }
        for(int i = 0; i < size - 1; i++){
            Node current = head;
            while(current.getNext() != null){
                String name1 = current.getData().getItemName();
                String name2 = current.getNext().getData().getItemName();
                if (name1.compareToIgnoreCase(name2) > 0) {
                    itemReport temp = current.getData();
                    current.setData(current.getNext().getData());
                    current.getNext().setData(temp);
                }
                current = current.getNext();
            }
        }
        System.out.println("Reports sorted by Item Name successfully");
    }

    
   
}
