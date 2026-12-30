
package lostlinkdatastructure;


public class categoryTree {
    private categoryNode root ; 
    private String[] mainCategories = {
        "Electronics", "Bags", "Clothing", "Books",
        "Accessories", "Documents", "Other"
    };

    public String[] getMainCategories() {
        return mainCategories;
    }
    
    public categoryTree(){
        root = new categoryNode("Categories");
        buildTree();
    }
    
    private void buildTree(){
        categoryNode electronics = new categoryNode("Electronics");
        categoryNode bags = new categoryNode("Bags");
        categoryNode clothing = new categoryNode("Clothing");
        categoryNode books = new categoryNode("Books");
        categoryNode accessories = new categoryNode("Accessories");
        categoryNode documents = new categoryNode("Documents");
        categoryNode other = new categoryNode("Other");
        
        root.addChild(electronics);
        root.addChild(bags);
        root.addChild(clothing);
        root.addChild(books);
        root.addChild(accessories);
        root.addChild(documents);
        root.addChild(other);
        
        electronics.addChild( new categoryNode("Mobile Phones"));
        electronics.addChild( new categoryNode("Laptops"));
        electronics.addChild(new categoryNode("Tablets"));
        electronics.addChild(new categoryNode("Headphones"));
        
        bags.addChild( new categoryNode("Laptop Bag"));
        bags.addChild( new categoryNode("Suitcase" ));
        bags.addChild( new categoryNode("Hand Bag"));
        
        clothing.addChild( new categoryNode("Dress"));
        clothing.addChild( new categoryNode("T-shirt"));
        clothing.addChild( new categoryNode("Sweater"));
        
        books.addChild( new categoryNode("Scientific book"));
        books.addChild( new categoryNode("Novel"));
        books.addChild( new categoryNode("Programming Book"));
        

        accessories.addChild(new categoryNode("Watches"));
        accessories.addChild(new categoryNode("Keys"));
        accessories.addChild( new categoryNode("Wallets"));
        
        documents.addChild( new categoryNode("CV"));
        documents.addChild( new categoryNode("Exam Document"));
        documents.addChild( new categoryNode("Passport" ));
        
        
    }
    
    
     private void displayCategories(categoryNode current, int level) {
         if (current == null) {
            return;
        }
         for (int i = 0; i < level; i++) {
            System.out.print("    ");
        }
        System.out.println(current.getCategoryName());
         for (int i = 0; i < current.getChildCount(); i++) {
            displayCategories(current.getChildren()[i],level + 1);
        }
    }
        
    public void displayCategories(){
        displayCategories(root, 0);
    }
    
    private int countCategories(categoryNode current) {
        if (current == null){
        return 0;
        }
        int count = 1;
        for (int i = 0; i < current.getChildCount(); i++) {
           count = count + countCategories(current.getChildren()[i]);
       }
        return count;
    }
    
    public int countCategories(){
        return countCategories(root);
    }
}
