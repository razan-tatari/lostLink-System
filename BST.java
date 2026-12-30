
package lostlinkdatastructure;


public class BST {
    private treeNode root ; 
    
    public BST(){
        root = null ; 
    }
    
    
    public boolean isEmpty(){
        return (root == null);
    }
    
    public void insert(itemReport report){
        if(report == null){
            return ; 
        }
        treeNode newNode = new treeNode(report);
        if(root == null){
            root = newNode ; 
            return ; 
        }
        treeNode current = root ; 
        treeNode perent = null ; 
        
        while(current != null){
            perent = current ; 
            if(report.getReportId() < current.getData().getReportId()){
                current = current.getLeft();
            }
            else if(report.getReportId() > current.getData().getReportId()){
                current = current.getRight();
            }
            else{
                return ; 
            }
        }
        if(report.getReportId() < perent.getData().getReportId()){
            perent.setLeft(newNode);
        }else{
            perent.setRight(newNode);
        }
    }
    
    public itemReport search(int reportId){
        treeNode current = root ;
        while(current != null){
            if(reportId == current.getData().getReportId()){
                return current.getData();
            }
            else if(reportId < current.getData().getReportId()){
                current = current.getLeft();
            }
            else{
                current = current.getRight();
            }
        }
        return null ; 
    }
    
    private void inorder(treeNode current){
        if(current == null){
            return ;
        }
        inorder(current.getLeft());
        current.getData().displayInfo();
        System.out.println();
        inorder(current.getRight());
    }
    
    public void display(){
        if(isEmpty()){
            System.out.println("The Tree is Empty");
            return ;
        }
        inorder(root);
    }
    
    
    public void inorderTraversal(){
        display();
    }
    

    public boolean delete(int reportId){
        treeNode current = root ; 
        treeNode parent = null ; 
        while (current != null && current.getData().getReportId() != reportId) {
            parent = current ; 
            if (reportId < current.getData().getReportId()) {
                current = current.getLeft();
            }
            else{
                current = current.getRight();
            }
        }
        if(current == null){
            return false ; 
        }
        
        if (current.getLeft() == null || current.getRight() == null){
            treeNode child ; 
            if(current.getLeft() != null){
                child = current.getLeft();
            }
            else{
                child = current.getRight();
            }
            if(parent == null){
                root = child ;
            }
            else if(parent.getLeft() == current ){
                parent.setLeft(child);
            }
            else{
                parent.setRight(child);
            }
        }
        else{
           treeNode successorParent = current;
           treeNode successor = current.getRight();
           
           while(successor.getLeft() != null){
               successorParent = successor;
               successor = successor.getLeft();
           }
           current.setData(successor.getData());
           if(successorParent == current){
               successorParent.setRight(successor.getRight());
           }else{
                successorParent.setLeft(successor.getRight());
           }
        }
        return true ;
    }
    
    
    private void preorder(treeNode current) {
        if(current == null){
            return;
        }
        current.getData().displayInfo();
        System.out.println();
        preorder(current.getLeft());
        preorder(current.getRight());
    }

    public void preorderTraversal() {
        if (isEmpty()) {
            System.out.println("The tree is empty");
            return;
        }
        preorder(root);
    }

    private void postorder(treeNode current){
        if(current == null){
            return;
        }
        postorder(current.getLeft());
        postorder(current.getRight());
        current.getData().displayInfo();
        System.out.println();
    }

    public void postorderTraversal(){
        if(isEmpty()){
            System.out.println("The Tree is Empty");
            return ; 
        }
        postorder(root);
    }
    
    private int countNodes(treeNode current){
        if(current == null) return 0;

        return 1 + countNodes(current.getLeft())+countNodes(current.getRight());
        
    }
    
    public int countNode(){
        return countNodes(root);
    }
    
    private int height(treeNode current){
        if(current == null) return 0 ; 
        int leftHeight = height(current.getLeft());
        int rightHeight = height(current.getRight());
        
        if(leftHeight > rightHeight){
            return leftHeight + 1 ;
        }
        else return rightHeight + 1 ; 
    }
    
    public int heights(){
        return height(root);
    } 
    
}
