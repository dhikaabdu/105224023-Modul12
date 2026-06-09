public class TableReceiptFormatter implements ReceiptFormatter {

    @Override
    public String formatReceipt(double fine) {
        return "====================\n" +
               "| DENDA | Rp " + fine + " |\n" +
               "====================";
    }
}