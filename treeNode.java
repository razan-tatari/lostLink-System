
package lostlinkdatastructure;


public class treeNode {
    private itemReport data ; 
    private treeNode left ; 
    private treeNode right ; 
    
    public treeNode(itemReport da){
        data = da ; 
        left = null ; 
        right = null ; 
    }

    public itemReport getData() {
        return data;
    }

    public void setData(itemReport data) {
        this.data = data;
    }

    public treeNode getLeft() {
        return left;
    }

    public void setLeft(treeNode left) {
        this.left = left;
    }

    public treeNode getRight() {
        return right;
    }

    public void setRight(treeNode right) {
        this.right = right;
    }
    
    
}
