package utility;

import nonuser.*;
import user.LibraryMember;
import java.io.File;
import java.time.LocalDate;

public class DummyDataGenerator {

    public static void loadDummyData() {
        createDummyBooks();
        createDummyMembers();
        createDummyReservations();
        createDummyTransactions();
        createDummyPurchaseOrders();
        createDummyInvoices();
        createDummyFines();
    }


    private static void createDummyBooks() {
        if (!new File("Books.bin").exists()) {
            BinaryFileHandler.appendObject("Books.bin",
                    new Book("9780134685991", "Effective Java", "Joshua Bloch", "Programming", 5, 1200.0));
            BinaryFileHandler.appendObject("Books.bin",
                    new Book("9780132350884", "Clean Code", "Robert C. Martin", "Software Engineering", 3, 950.0));
            BinaryFileHandler.appendObject("Books.bin",
                    new Book("9780201633610", "Design Patterns", "Erich Gamma", "Computer Science", 2, 1100.0));
            BinaryFileHandler.appendObject("Books.bin",
                    new Book("9780451524935", "1984", "George Orwell", "Dystopian", 4, 650.0));
            BinaryFileHandler.appendObject("Books.bin",
                    new Book("9780441172719", "Dune", "Frank Herbert", "Science Fiction", 6, 850.0));
            BinaryFileHandler.appendObject("Books.bin",
                    new Book("9780062316097", "Sapiens", "Yuval Noah Harari", "Philosophy", 3, 900.0));
        }
    }

    private static void createDummyMembers() {
        if (!new File("Members.bin").exists()) {
            BinaryFileHandler.appendObject("Members.bin",
                    new LibraryMember(
                            1001,
                            1998123456789L,
                            "Rahim Uddin",
                            "01711111111",
                            "rahim@email.com",
                            "pass123",
                            "CARD-1001",
                            "Regular",
                            LocalDate.now().plusYears(1),
                            1
                    ));

            BinaryFileHandler.appendObject("Members.bin",
                    new LibraryMember(
                            1002,
                            1999987654321L,
                            "Karim Ahmed",
                            "01822222222",
                            "karim@email.com",
                            "pass456",
                            "CARD-1002",
                            "Student",
                            LocalDate.now().plusMonths(6),
                            1
                    ));

            BinaryFileHandler.appendObject("Members.bin",
                    new LibraryMember(
                            1003,
                            2000112233445L,
                            "Nusrat Jahan",
                            "01933333333",
                            "nusrat@email.com",
                            "pass789",
                            "CARD-1003",
                            "Premium",
                            LocalDate.now().plusYears(2),
                            0
                    ));
            BinaryFileHandler.appendObject("Members.bin",
                    new LibraryMember(
                            1004,
                            2001445566778L,
                            "Tanvir Hasan",
                            "01644444444",
                            "tanvir@email.com",
                            "pass321",
                            "CARD-1004",
                            "Student",
                            LocalDate.now().plusMonths(8),
                            2
                    ));

            BinaryFileHandler.appendObject("Members.bin",
                    new LibraryMember(
                            1005,
                            1997889900112L,
                            "Farhana Akter",
                            "01555555555",
                            "farhana@email.com",
                            "pass654",
                            "CARD-1005",
                            "Regular",
                            LocalDate.now().minusDays(10), // মেয়াদ শেষ (Expired) — রিনিউ টেস্ট করার জন্য
                            0
                    ));

            BinaryFileHandler.appendObject("Members.bin",
                    new LibraryMember(
                            1006,
                            1996334455667L,
                            "Sajidul Islam",
                            "01766666666",
                            "sajid@email.com",
                            "pass987",
                            "CARD-1006",
                            "Premium",
                            LocalDate.now().plusYears(3),
                            3
                    ));

            BinaryFileHandler.appendObject("Members.bin",
                    new LibraryMember(
                            1007,
                            2002778899001L,
                            "Mahiya Rahman",
                            "01877777777",
                            "mahiya@email.com",
                            "pass111",
                            "CARD-1007",
                            "Student",
                            LocalDate.now().plusDays(15),
                            1
                    ));
        }
    }



    private static void createDummyReservations() {
        if (!new File("Reservations.bin").exists()) {
            BinaryFileHandler.appendObject("Reservations.bin", new Reservation("RES-101", 1001, "9780134685991", LocalDate.now().minusDays(2), 1, "PENDING"));
            BinaryFileHandler.appendObject("Reservations.bin", new Reservation("RES-102", 1002, "9780132350884", LocalDate.now().minusDays(1), 1, "PENDING"));
            BinaryFileHandler.appendObject("Reservations.bin", new Reservation("RES-103", 1003, "9780134685991", LocalDate.now(), 2, "PENDING"));
        }
    }


    private static void createDummyTransactions() {
        if (!new File("Transactions.bin").exists()) {
            BinaryFileHandler.appendObject("Transactions.bin",
                    new Loantransaction("TX-101", 1001, "9780134685991", LocalDate.now().minusDays(5), LocalDate.now().plusDays(9), "ISSUED"));
            BinaryFileHandler.appendObject("Transactions.bin",
                    new Loantransaction("TX-102", 1002, "9780201633610", LocalDate.now().minusDays(20), LocalDate.now().minusDays(6), "OVERDUE"));
            BinaryFileHandler.appendObject("Transactions.bin",
                    new Loantransaction("TX-103", 1001, "9780451524935", LocalDate.now().minusDays(30), LocalDate.now().minusDays(16), "RETURNED"));
            BinaryFileHandler.appendObject("Transactions.bin",
                    new Loantransaction("TX-104", 1001, "9780441172719", LocalDate.now().minusDays(15), LocalDate.now().minusDays(2), "RETURNED"));
        }
    }

    private static void createDummyPurchaseOrders() {
        if (!new File("PurchaseOrders.bin").exists()) {
            BinaryFileHandler.appendObject("PurchaseOrders.bin", new PurchaseOrder("PO-101", 701, 201, "Effective Java", 10, "PENDING", 0.0, "N/A"));
            BinaryFileHandler.appendObject("PurchaseOrders.bin", new PurchaseOrder("PO-102", 701, 201, "Clean Code", 8, "ORDERED", 950.0, "N/A"));
            BinaryFileHandler.appendObject("PurchaseOrders.bin", new PurchaseOrder("PO-103", 701, 201, "Design Patterns", 5, "STOCK_ALLOCATED", 1100.0, "N/A"));
            BinaryFileHandler.appendObject("PurchaseOrders.bin", new PurchaseOrder("PO-104", 701, 201, "Effective Java", 2, "DAMAGED", 1200.0, "Sundarban_TRK998"));
        }
    }

    private static void createDummyInvoices() {
        if (!new File("Invoices.bin").exists()) {
            BinaryFileHandler.appendObject("Invoices.bin",
                    new Invoice("INV-101", "PO-102", 201, 7600.0, false));
            BinaryFileHandler.appendObject("Invoices.bin",
                    new Invoice("INV-102", "PO-103", 201, 5500.0, true));
        }
    }
    private static void createDummyFines() {
        if (!new File("Fines.bin").exists()) {
            BinaryFileHandler.appendObject("Fines.bin",
                    new Fine("FINE-101", 1002, "TX-102", 150.0, false));
            BinaryFileHandler.appendObject("Fines.bin",
                    new Fine("FINE-102", 1001, "TX-103", 50.0, true));
            BinaryFileHandler.appendObject("Fines.bin",
                    new Fine("FINE-103", 1004, "TX-105", 200.0, false));
        }
    }
}