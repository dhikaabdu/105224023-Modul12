public class LibraryManager {

    private BookSearch searchService;
    private FineCalculator fineCalculator;
    private ReceiptFormatter formatter;
    private BorrowService borrowService;

    public LibraryManager(
            BookSearch searchService,
            FineCalculator fineCalculator,
            ReceiptFormatter formatter,
            BorrowService borrowService) {

        this.searchService = searchService;
        this.fineCalculator = fineCalculator;
        this.formatter = formatter;
        this.borrowService = borrowService;
    }

    public void searchBook(String title) {
        searchService.searchBook(title);
    }

    public void borrowBook(String member, String book) {
        borrowService.borrowBook(member, book);
    }

    public void printFineReceipt(int lateDays) {
        double fine = fineCalculator.calculateFine(lateDays);
        System.out.println(formatter.formatReceipt(fine));
    }
}