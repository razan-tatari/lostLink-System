
package lostlinkdatastructure;


public class queueNode {
    private int reportId ; 
    private queueNode next;
    
    public queueNode(int id){
        reportId = id ;
        next = null ;
    }

    public int getReportId() {
        return reportId;
    }

    public queueNode getNext() {
        return next;
    }

    public void setNext(queueNode next) {
        this.next = next;
    }
    
    
}
