
package lostlinkdatastructure;


public class matchingSystem {
    public static final int MIN_MATCH_SCORE = 25;
    private String[] commonWords = {"the", "and", "with", "for", "this", "that", "from", "has", "have", "was", "are"};


    public int calculateScore(itemReport report1, itemReport report2){
        if(report1 == null || report2 == null){
            return 0 ;
        }
        if(report1 == report2){
            return 0 ; 
        }
        if(report1.getReportType().equalsIgnoreCase(report2.getReportType())) {
            return 0;
        }
        int score = 0;
        if(report1.getItemName().equalsIgnoreCase(report2.getItemName())){
            score = score + 40;
        }
        if (report1.getItemCategory().equalsIgnoreCase(report2.getItemCategory())){
            score = score + 25;
        }
        if (report1.getLocation().equalsIgnoreCase(report2.getLocation())){
             score = score + 25;
        }
        if (commonKeyword(report1.getDescription(), report2.getDescription())){
            score = score + 10;
        }
        return score ;
    }
    
     private boolean commonKeyword(String description1, String description2){
        String[] words1 = cleanText(description1).split("\\s+");
        String[] words2 = cleanText(description2).split("\\s+");
        
        for (int i = 0; i < words1.length; i++) {
            for (int j = 0; j < words2.length; j++) {
                if (words1[i].equals(words2[j]) && isUsefulWord(words1[i])) {
                    return true;
            }
          }
        }
        return false ;
     }

     private String cleanText(String text){
         String lower = text.toLowerCase();
         String result = "";
         for (int i = 0; i < lower.length(); i++) {
             char c = lower.charAt(i);
             if (Character.isLetterOrDigit(c)) {
                 result = result + c;
             } else {
                 result = result + " ";
             }
         }
         return result.trim();
     }

     private boolean isUsefulWord(String word){
         if (word.length() <= 2) {
             return false;
         }
         for (int i = 0; i < commonWords.length; i++) {
             if (word.equals(commonWords[i])) {
                 return false;
             }
         }
         return true;
     }

     
     public void displayMatches(itemReport target, linkedList reports){
         if(target == null || reports == null || reports.isEmpty()){
             System.out.println("No reports available for matching.");
             return ;
         }
         Node current = reports.getHead();
         boolean foundMatch = false;
         while(current != null){
             itemReport otherReport = current.getData();
             int score = calculateScore(target, otherReport);
             if(score >= MIN_MATCH_SCORE) {
                 System.out.println("--------------------------");
                 System.out.println("Potential Match Found!"); 
                 System.out.println("Report ID: " + otherReport.getReportId());
                 System.out.println("Item Name: " + otherReport.getItemName());
                 System.out.println("Category: " + otherReport.getItemCategory());
                 System.out.println("Location: " + otherReport.getLocation());
                 System.out.println("Report Type: " + otherReport.getReportType());
                 System.out.println("Matching Score: "+ score + "/100");   
                 foundMatch = true;
             }
              current = current.getNext();
         }
         if(!foundMatch){
             System.out.println("No possible matches found.");
         }
     }
     
}
