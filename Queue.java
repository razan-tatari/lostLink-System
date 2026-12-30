
package lostlinkdatastructure;


public class Queue {
    private queueNode front ; 
    private queueNode rear ; 
    
    public Queue(){
        front = null ; 
        rear = null ;
    }
    
    public int getSize() {
        int count = 0;
        queueNode current = front;
        while (current != null) {
            count++;
            current = current.getNext();
        }
        return count;
    }

    
    public boolean isEmpty(){
        return front == null ; 
    }
    
    public void enqueue(int reportId){
        queueNode newNode = new queueNode(reportId);
        if(isEmpty()){
            front = newNode ; 
            rear = newNode ;
        }
        else{
            rear.setNext(newNode);
            rear = newNode ;
        }
    }
    
    public int dequeue(){
        if(isEmpty()){
            return -1 ; 
        }
        int reportId = front.getReportId();
        front = front.getNext();
        if(front == null){
            rear = null ;
        }
        return reportId ;
    }
    
    public int peek(){
        if(isEmpty()){
            return -1 ;
        }
        
        return front.getReportId();
    }
    
    public void displayPendingRequests(BST bst) {
        if (isEmpty()) {
            System.out.println("No pending requests!");
            return;
        }
        queueNode current = front;
        while (current != null) {
            int id = current.getReportId();
            itemReport report = bst.search(id);
            if (report != null) {
                System.out.println("----------------------");
                report.displayInfo();
            }
             current = current.getNext();
        }
    }

}
