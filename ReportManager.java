
package lostlinkdatastructure;

import java.util.Scanner;


public class ReportManager {
    private categoryTree categories = new categoryTree();
   public void addReport(Scanner s, linkedList reports, BST bst, stack undoStack, String reportType) {
    System.out.println("\n--- Add " + reportType + " Report ---");
    int reportId = readReportId(s, reports);
    String itemName = readNotEmpty(s, "Enter Item Name: ", "Item name");
    String itemCategory = readCategory(s);
    String location = readNotEmpty(s, "Enter Location: ", "Location");   
    String date = readDate(s);
    String description = readNotEmpty(s, "Enter Description: ", "Description");   
    itemReport report = new itemReport(reportId, itemName, itemCategory,location, date, description, reportType );

    reports.addLast(report);
    bst.insert(report);
    if (bst.search(reportId) != null) {
    System.out.println("Report successfully added to BST!");
    }else{
        System.out.println("Error: Report was not added to BST!");
    }
    undoStack.push(report);
    System.out.println("\nReport added successfully!");
    report.displayInfo();
   }
   
   private int readReportId(Scanner s, linkedList reports) {
       int reportId = 0;
       while (reportId <= 0) {
           System.out.print("Enter Report ID: ");
           try {
               reportId = Integer.parseInt(s.nextLine().trim());
               if (reportId <= 0) {
                   System.out.println("Report ID must be a positive number.");
                   reportId = 0;
               } else if (reports.search(reportId) != null) {
                   // the ID exists, whether the old report is LOST or FOUND
                   System.out.println("This Report ID already exists! Enter a different ID.");
                   reportId = 0;
               }
           } catch (NumberFormatException e) {
               System.out.println("Invalid input! Please enter a number.");
               reportId = 0;
           }
       }
       return reportId;
   }
   
   private String readNotEmpty(Scanner s, String message, String fieldName) {
       String input = "";
       while (input.isEmpty()) {
           System.out.print(message);
           input = s.nextLine().trim();
           if (input.isEmpty()) {
               System.out.println(fieldName + " cannot be empty. Please try again.");
           }
       }
       return input;
   }
   
   private String readCategory(Scanner s) {
       String[] names = categories.getMainCategories();

       System.out.println("Available Categories:");
       for (int i = 0; i < names.length; i++) {
           System.out.println((i + 1) + ". " + names[i]);
       }

       int choice = 0;
       while (choice < 1 || choice > names.length) {
           System.out.print("Select Category: ");
           try {
               choice = Integer.parseInt(s.nextLine().trim());
               if (choice < 1 || choice > names.length) {
                   System.out.println("Invalid category! Choose a number from 1 to " + names.length + ".");
               }
           } catch (NumberFormatException e) {
               System.out.println("Invalid input! Please enter a number.");
               choice = 0;
           }
       }
       return names[choice - 1];
   }
   
   private String readDate(Scanner s) {
       String date = "";
       while (!isValidDate(date)) {
           System.out.print("Enter Date (yyyy-MM-dd): ");
           date = s.nextLine().trim();
           if (!isValidDate(date)) {
               System.out.println("Invalid date! Use the format yyyy-MM-dd, for example 2026-12-01.");
           }
       }
       return date;
   }
   
   private boolean isValidDate(String date) {
       if (date.length() != 10) {
           return false;
       }
       if (date.charAt(4) != '-' || date.charAt(7) != '-') {
           return false;
       }
       try {
           int year = Integer.parseInt(date.substring(0, 4));
           int month = Integer.parseInt(date.substring(5, 7));
           int day = Integer.parseInt(date.substring(8, 10));

           if (year < 1900 || year > 2100) {
               return false;
           }
           if (month < 1 || month > 12) {
               return false;
           }
           if (day < 1 || day > daysInMonth(month, year)) {
               return false;
           }
           return true;
       } catch (NumberFormatException e) {
           return false;
       }
   }
   
   private int daysInMonth(int month, int year) {
       if (month == 2) {
           boolean leapYear = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
           if (leapYear) {
               return 29;
           }
           return 28;
       }
       if (month == 4 || month == 6 || month == 9 || month == 11) {
           return 30;
       }
       return 31;
   }

}
