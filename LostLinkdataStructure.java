
package lostlinkdatastructure;

import java.util.Scanner;


public class LostLinkdataStructure {
    
    

    
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        // Create objects
        linkedList reports = new linkedList();
        BST bst = new BST();
        stack undoStack = new stack();
        Queue pendingQueue = new Queue();
        categoryTree categories = new categoryTree();

        ReportManager reportManager = new ReportManager();
        SearchManager searchManager = new SearchManager();
        matchingSystem matching = new matchingSystem();
        matchResult topMatches = new matchResult();
        statisticsSystem statistics = new statisticsSystem();

        int choice = 0;

        while (choice != 15) {

            System.out.println("\n========================================");
            System.out.println("             LOSTLINK SYSTEM");
            System.out.println("      Smart Lost & Found Platform");
            System.out.println("========================================");

            System.out.println("1. Report a Lost Item");
            System.out.println("2. Report a Found Item");
            System.out.println("3. Search for a Report");
            System.out.println("4. Display All Reports");
            System.out.println("5. Delete a Report");
            System.out.println("6. Find Potential Matches");
            System.out.println("7. Display Top Three Matches");
            System.out.println("8. Add Matching Request");
            System.out.println("9. Process Next Matching Request");
            System.out.println("10. Display Pending Requests");
            System.out.println("11. Undo Last Report Addition");
            System.out.println("12. Display Item Categories");
            System.out.println("13. Sort Reports");
            System.out.println("14. Display System Statistics");
            System.out.println("15. Exit");

            System.out.println("========================================");
            System.out.print("Enter your choice: ");

            try {

                choice = Integer.parseInt(s.nextLine().trim());

                switch (choice) {

                    // 1. Report a Lost Item
                    case 1:
                        reportManager.addReport(s, reports, bst, undoStack, "LOST");
                        break;

                    // 2. Report a Found Item
                    case 2:
                        reportManager.addReport(s, reports, bst, undoStack, "FOUND");
                        break;

                    // 3. Search for a Report
                    case 3:
                        searchMenu(s, reports, bst, searchManager);
                        break;

                    // 4. Display All Reports
                    case 4:
                        displayMenu(s, reports, bst);
                        break;

                    // 5. Delete a Report
                    case 5:
                        deleteReport(s, reports, bst);
                        break;

                    // 6. Find Potential Matches
                    case 6:
                        findMatches(s, reports, bst, matching, topMatches, false);
                        break;

                    // 7. Display Top Three Matches
                    case 7:
                        findMatches(s, reports, bst, matching, topMatches, true);
                        break;

                    // 8. Add Matching Request
                    case 8:
                        addMatchingRequest(s, bst, pendingQueue);
                        break;

                    // 9. Process Next Matching Request
                    case 9:
                        processNextRequest(reports, bst, pendingQueue, matching);
                        break;

                    // 10. Display Pending Requests
                    case 10:
                        System.out.println("\n--- Pending Matching Requests ---");
                        pendingQueue.displayPendingRequests(bst);
                        break;

                    // 11. Undo Last Report Addition
                    case 11:
                        undoLastAddition(reports, bst, undoStack);
                        break;

                    // 12. Display Item Categories
                    case 12:
                        System.out.println("\n--- Item Categories ---");
                        categories.displayCategories();
                        // countCategories() also counts the root node "Categories", so we subtract 1
                        System.out.println("Total number of categories: " + (categories.countCategories() - 1));
                        break;

                    // 13. Sort Reports
                    case 13:
                        sortMenu(s, reports);
                        break;

                    // 14. Display System Statistics
                    case 14:
                        statistics.displayStatistics(reports, pendingQueue);
                        break;

                    // 15. Exit
                    case 15:
                        System.out.println("Thank you for using LostLink!");
                        break;

                    default:
                        System.out.println("Invalid choice! Please select from 1 to 15.");
                }

            } catch (NumberFormatException e) {

                System.out.println("Invalid input! Please enter a number.");

            }
        }
    }

    // ------------------------------------------------------------
    // Helper methods
    // ------------------------------------------------------------

    // Keeps asking until the user enters a valid number
    public static int readNumber(Scanner s, String message) {
        int number = 0;
        boolean valid = false;
        while (!valid) {
            System.out.print(message);
            try {
                number = Integer.parseInt(s.nextLine().trim());
                valid = true;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
            }
        }
        return number;
    }

    // ---------- 3. Search ----------
    public static void searchMenu(Scanner s, linkedList reports, BST bst, SearchManager searchManager) {
        System.out.println("\n--- Search for a Report ---");
        System.out.println("1. Search by Report ID (BST)");
        System.out.println("2. Search by Item Name");
        System.out.println("3. Search by Category");
        int option = readNumber(s, "Choose an option: ");

        if (option == 1) {
            searchManager.searchReport(bst, s);
        } else if (option == 2) {
            searchByText(s, reports, true);
        } else if (option == 3) {
            searchByText(s, reports, false);
        } else {
            System.out.println("Invalid option!");
        }
    }

    // Searches the linked list by item name (byName = true) or by category (byName = false)
    public static void searchByText(Scanner s, linkedList reports, boolean byName) {
        if (reports.isEmpty()) {
            System.out.println("No reports available!");
            return;
        }

        if (byName) {
            System.out.print("Enter Item Name: ");
        } else {
            System.out.print("Enter Category: ");
        }
        String keyword = s.nextLine().trim().toLowerCase();

        if (keyword.isEmpty()) {
            System.out.println("Search text cannot be empty.");
            return;
        }

        int count = 0;
        Node current = reports.getHead();
        while (current != null) {
            itemReport report = current.getData();

            String text;
            if (byName) {
                text = report.getItemName();
            } else {
                text = report.getItemCategory();
            }

            if (text.toLowerCase().contains(keyword)) {
                System.out.println("--------------------------");
                report.displayInfo();
                count++;
            }
            current = current.getNext();
        }

        if (count == 0) {
            System.out.println("No reports found.");
        } else {
            System.out.println("Total reports found: " + count);
        }
    }

    // ---------- 4. Display ----------
    public static void displayMenu(Scanner s, linkedList reports, BST bst) {
        System.out.println("\n--- All Reports ---");

        if (reports.isEmpty()) {
            System.out.println("No reports available!");
            return;
        }

        System.out.println("1. Display in the order of adding (Linked List)");
        System.out.println("2. Display sorted by Report ID (BST Inorder)");
        System.out.println("3. Display BST Preorder");
        System.out.println("4. Display BST Postorder");
        int option = readNumber(s, "Choose an option: ");

        if (option == 1) {
            reports.display();
        } else if (option == 2) {
            bst.display();
        } else if (option == 3) {
            bst.preorderTraversal();
        } else if (option == 4) {
            bst.postorderTraversal();
        } else {
            System.out.println("Invalid option!");
            return;
        }
        System.out.println("Total Reports: " + reports.Size());
    }

    // ---------- 5. Delete ----------
    public static void deleteReport(Scanner s, linkedList reports, BST bst) {
        System.out.println("\n--- Delete a Report ---");

        if (reports.isEmpty()) {
            System.out.println("No reports available to delete.");
            return;
        }

        int reportId = readNumber(s, "Enter Report ID: ");

        if (bst.search(reportId) == null) {
            System.out.println("Report not found!");
            return;
        }

        // Delete from both the linked list and the BST
        reports.delete(reportId);
        bst.delete(reportId);
        System.out.println("Report ID " + reportId + " has been deleted successfully.");
    }

    // ---------- 6 and 7. Matching ----------
    // true if there is at least one report of the opposite type
    public static boolean hasOppositeType(linkedList reports, itemReport target) {
        Node current = reports.getHead();
        while (current != null) {
            String type = current.getData().getReportType();
            if (!type.equalsIgnoreCase(target.getReportType())) {
                return true;
            }
            current = current.getNext();
        }
        return false;
    }

    // topThree = false -> all potential matches, topThree = true -> top three matches
    public static void findMatches(Scanner s, linkedList reports, BST bst,
                                   matchingSystem matching, matchResult topMatches, boolean topThree) {
        if (topThree) {
            System.out.println("\n--- Top Three Matches ---");
        } else {
            System.out.println("\n--- Find Potential Matches ---");
        }

        int reportId = readNumber(s, "Enter Report ID: ");
        itemReport target = bst.search(reportId);

        if (target == null) {
            System.out.println("Report not found!");
            return;
        }

        if (!hasOppositeType(reports, target)) {
            if (target.getReportType().equalsIgnoreCase("LOST")) {
                System.out.println("No FOUND reports exist to compare with.");
            } else {
                System.out.println("No LOST reports exist to compare with.");
            }
            return;
        }

        System.out.println("Searching for potential matches...");
        if (topThree) {
            topMatches.displayTopThreeMatches(target, reports);
        } else {
            matching.displayMatches(target, reports);
        }
    }

    // ---------- 8. Add matching request ----------
    public static void addMatchingRequest(Scanner s, BST bst, Queue pendingQueue) {
        System.out.println("\n--- Add Matching Request ---");

        int reportId = readNumber(s, "Enter Report ID: ");

        if (bst.search(reportId) == null) {
            System.out.println("Report not found! Request was not added.");
            return;
        }

        pendingQueue.enqueue(reportId);
        System.out.println("Report ID " + reportId + " was added to the pending requests queue.");
    }

    // ---------- 9. Process next request ----------
    public static void processNextRequest(linkedList reports, BST bst, Queue pendingQueue, matchingSystem matching) {
        System.out.println("\n--- Process Next Matching Request ---");

        if (pendingQueue.isEmpty()) {
            System.out.println("There are no pending requests to process.");
            return;
        }

        int reportId = pendingQueue.dequeue();
        itemReport target = bst.search(reportId);

        // The report may have been deleted after the request was added
        if (target == null) {
            System.out.println("Report ID " + reportId + " no longer exists. The request was removed.");
            return;
        }

        System.out.println("Processing request for Report ID: " + reportId);

        if (!hasOppositeType(reports, target)) {
            System.out.println("No reports of the opposite type exist to compare with.");
            return;
        }

        matching.displayMatches(target, reports);
    }

    // ---------- 11. Undo ----------
    public static void undoLastAddition(linkedList reports, BST bst, stack undoStack) {
        System.out.println("\n--- Undo Last Report Addition ---");

        if (undoStack.isEmpty()) {
            System.out.println("Nothing to undo! No report additions were made.");
            return;
        }

        itemReport lastReport = undoStack.pop();
        int reportId = lastReport.getReportId();

        // The report may already be deleted by the user (menu option 5)
        boolean removed = reports.delete(reportId);
        bst.delete(reportId);

        if (removed) {
            System.out.println("Last report addition has been successfully undone.");
            System.out.println("Report ID: " + reportId + " has been removed.");
        } else {
            System.out.println("Report ID " + reportId + " was already deleted before.");
        }
    }

    // ---------- 13. Sort ----------
    public static void sortMenu(Scanner s, linkedList reports) {
        System.out.println("\n--- Sort Reports ---");

        if (reports.isEmpty()) {
            System.out.println("No reports available to sort.");
            return;
        }

        System.out.println("1. Sort by Report ID");
        System.out.println("2. Sort by Item Name");
        int option = readNumber(s, "Choose an option: ");

        if (option == 1) {
            reports.sortByReportId();
            reports.display();
        } else if (option == 2) {
            reports.sortByItemName();
            reports.display();
        } else {
            System.out.println("Invalid option!");
        }
    
    }
    
    
}
