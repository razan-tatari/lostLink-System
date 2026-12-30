
package lostlinkdatastructure;


public class categoryNode {
    private String categoryName ; 
    private categoryNode[] children ; 
    private int childCount ; 
    
    public categoryNode(String name) {
        categoryName = name ; 
        children = new categoryNode[10];
        childCount = 0 ; 
    }

    public categoryNode[] getChildren() {
        return children;
    }

    public String getCategoryName() {
        return categoryName;
    }
    
    

    public int getChildCount() {
        return childCount;
    }
    
    public void addChild(categoryNode child){
        if (childCount < children.length) {
            children[childCount] = child;
            childCount++;
        }
    }

}
