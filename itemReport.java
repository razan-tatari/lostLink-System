
package lostlinkdatastructure;


public class itemReport {
    private int reportId ; 
    private String itemName ; 
    private String itemCategory ; 
    private String location ; 
    private String date ; 
    private String description ; 
    private String reportType ; 

    public itemReport() {
    }

    public itemReport(int reportId, String itemName, String itemCategory, String location, String date, String description, String reportType) {
        this.reportId = reportId;
        this.itemName = itemName;
        this.itemCategory = itemCategory;
        this.location = location;
        this.date = date;
        this.description = description;
        this.reportType = reportType;
    }

    public int getReportId() {
        return reportId;
    }

    public void setReportId(int reportId) {
        this.reportId = reportId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getItemCategory() {
        return itemCategory;
    }

    public void setItemCategory(String itemCategory) {
        this.itemCategory = itemCategory;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getReportType() {
        return reportType;
    }

    public void setReportType(String reportType) {
        this.reportType = reportType;
    }
    
    public void displayInfo(){
        System.out.println("Report ID: " + reportId );
        System.out.println("Item Name: " + itemName);
        System.out.println("Category: " + itemCategory );
        System.out.println("Location: " + location);
        System.out.println("Date: " + date);
        System.out.println("Description: " + description);
        System.out.println("Report Type: " + reportType);
    }
}
