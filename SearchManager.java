
package lostlinkdatastructure;

import java.util.Scanner;


public class SearchManager {
    public void searchReport(BST bst, Scanner s) {

        System.out.println("\n--- Search for a Report ---");

        System.out.print("Enter Report ID: ");
        int reportId = Integer.parseInt(s.nextLine());

        itemReport report = bst.search(reportId);

        if (report != null) {

            System.out.println("\nReport Found Successfully!");
            report.displayInfo();

        } else {

            System.out.println("\nReport not found!");

        }
    }
}
