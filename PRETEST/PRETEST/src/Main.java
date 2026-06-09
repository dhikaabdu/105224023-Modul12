public class Main {

    public static void main(String[] args) {

        LibraryManager manager = new LibraryManager(
                new BookSearcher(),
                new StandardFineCalculator(),
                new TableReceiptFormatter(),
                new BorrowService()
        );

        manager.searchBook("Clean Code");
        manager.borrowBook("Andhika", "Clean Code");
        manager.printFineReceipt(3);
    }
}