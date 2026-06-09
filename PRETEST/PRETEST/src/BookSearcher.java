public class BookSearcher implements BookSearch {

    @Override
    public void searchBook(String title) {
        System.out.println("Mencari buku: " + title);
    }
}