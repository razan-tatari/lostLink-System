
package lostlinkdatastructure;


public class matchResult {
    private itemReport report ; 
    private int score ;

    public matchResult() {
    }
    
    

    public matchResult(itemReport reports, int scores) {
        report = reports;
        score = scores;
    }

    public itemReport getReport() {
        return report;
    }

    public int getScore() {
        return score;
    }
    
    public void displayTopThreeMatches(itemReport target, linkedList reports){
        if(target == null || reports == null || reports.isEmpty()){
            System.out.println("No reports available for matching.");
            return ;
        }
        matchResult[] topMatches = new matchResult[3];
        Node current = reports.getHead();
        matchingSystem matching = new matchingSystem();
        while (current != null){
            itemReport otherReport = current.getData();
            int score = matching.calculateScore(target, otherReport);
            if (score >= matchingSystem.MIN_MATCH_SCORE){
                matchResult newResult = new matchResult(otherReport, score);
                for (int i = 0; i < 3; i++){
                    if (topMatches[i] == null || newResult.getScore() > topMatches[i].getScore()){
                        for(int j = 2; j > i; j--){
                        topMatches[j] = topMatches[j - 1];
                        }
                        topMatches[i] = newResult;
                        break ;
                    }
                }
            }
            current = current.getNext();
        }
        System.out.println("===== TOP 3 MATCHES =====");
        boolean foundMatch = false;
        for(int i = 0; i < 3; i++){
            if(topMatches[i] != null){
                itemReport report = topMatches[i].getReport();
                System.out.println("--------------------------");
                System.out.println("Rank: " + (i + 1));
                System.out.println("Report ID: " + report.getReportId());
                System.out.println("Item Name: " + report.getItemName());
                System.out.println("Category: " + report.getItemCategory());
                System.out.println("Location: " + report.getLocation());
                System.out.println("Report Type: " + report.getReportType());
                System.out.println("Matching Score: " + topMatches[i].getScore() + "/100");   // FIX #5: was "%"
                foundMatch = true;
            }
        }
        if(!foundMatch){
            System.out.println("No possible matches found.");
        }
    }
    
    
    
}
