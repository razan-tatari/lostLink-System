
package lostlinkdatastructure;


public class statisticsSystem {
    public void displayStatistics(linkedList reports, Queue pendQueue){
        if(reports == null){
            System.out.println("No reports available.");
            return;
        }
        int totalReports = 0;
        int lostReports = 0;
        int foundReports = 0;

        
        categoryTree tree = new categoryTree();
        String[] categoryNames = tree.getMainCategories();
        int[] categoryCounts = new int[categoryNames.length];
        
        
        Node current = reports.getHead();
        while(current != null){
            itemReport report = current.getData();
            totalReports++;
            
            if(report.getReportType().equalsIgnoreCase("LOST")){
                lostReports++;
            }
            else if(report.getReportType().equalsIgnoreCase("FOUND")){
                foundReports++;
            }
            
            String category = report.getItemCategory();
            for (int i = 0; i < categoryNames.length; i++) {
                if (category.equalsIgnoreCase(categoryNames[i])) {
                    categoryCounts[i]++;
                }
            }
            
            current = current.getNext();
        }
        int pendingRequests = 0;
        if (pendQueue != null) {
            pendingRequests = pendQueue.getSize();
        }
        System.out.println("========== SYSTEM STATISTICS ==========");

        System.out.println("Total Reports: " + totalReports);

        System.out.println("Lost Reports: " + lostReports);

        System.out.println("Found Reports: " + foundReports);

        System.out.println("Pending Matching Requests: " + pendingRequests);

        System.out.println("\nReports By Category:");

        
        for (int i = 0; i < categoryNames.length; i++) {
            System.out.println(categoryNames[i] + ": " + categoryCounts[i]);
        }
        
    }
}
