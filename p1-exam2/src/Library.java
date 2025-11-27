public class Library {
    private String name;
    static boolean archived = false;
    private LinkedList<Book> books;
    public Library(String name) {
        this.name = name;
        this.books = new LinkedList<>();
    }
    public String getName() {
        return name;
    }
    
    public LinkedList<Book> getBooks() {
        return books;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public boolean addBook(Book book) {
        if (book != null) {
            if (findBookByIsbn(book.getIsbn()) == null) {
                books.add(book);
                return true;
            }
        }
        return false;
    }
    
    public boolean removeBook(Book book) {
        if (book == null) return false;
        return books.remove(book);
    }
    
    public Book findBookByIsbn(String isbn) {
        if (isbn == null) return null;
        for (int i = 0; i < books.size(); i++) {
            Book b = books.get(i);
            if (b != null && isbn.equals(b.getIsbn())) return b;
        }
        return null;
    }
    
    public LinkedList<Book> findBookByDescription(String title) {
        LinkedList<Book> foundBooks = new LinkedList<>();
        if (title == null) return foundBooks;
        for (int i = 0; i < books.size(); i++) {
            Book b = books.get(i);
            if (b != null && b.getTitle().toLowerCase().contains(title.toLowerCase())) {
                foundBooks.add(b);
            }
        }
        return foundBooks;
    }
    
    public LinkedList<Book> findBooksByTitle(String title) {
        LinkedList<Book> foundBooks = new LinkedList<>();
        if (title == null) return foundBooks;
        for (int i = 0; i < books.size(); i++) {
            Book b = books.get(i);
            if (b != null && b.getTitle().toLowerCase().contains(title.toLowerCase())) {
                foundBooks.add(b);
            }
        }
        return foundBooks;
    }
    
    public LinkedList<Book> findBooksByAuthor(String authorName) {
        LinkedList<Book> foundBooks = new LinkedList<>();
        if (authorName == null) return foundBooks;
        for (int i = 0; i < books.size(); i++) {
            Book b = books.get(i);
            if (b != null && b.getAuthor().toLowerCase().contains(authorName.toLowerCase())) {
                foundBooks.add(b);
            }
        }
        return foundBooks;
    }
    
    public LinkedList<Book> getAvailableBooks() {
        LinkedList<Book> availableBooks = new LinkedList<>();
        for (int i = 0; i < books.size(); i++) {
            Book b = books.get(i);
            if (b != null && b.isAvailable()) availableBooks.add(b);
        }
        return availableBooks;
    }
    
    public LinkedList<Book> getLoanedBooks() {
        LinkedList<Book> loanedBooks = new LinkedList<>();
        for (int i = 0; i < books.size(); i++) {
            Book b = books.get(i);
            if (b != null && !b.isAvailable()) loanedBooks.add(b);
        }
        return loanedBooks;
    }
    
    public String getStatistics() {
        int totalBooks;
        int availableBooks;
        int loanedBooks;
        totalBooks = books.size();
        availableBooks = getAvailableBooks().size();
        loanedBooks = getLoanedBooks().size();

        return String.format(
            "Estadísticas de la Biblioteca:\n" +
            "- Total de Libros: %d\n" +
            "- Libros Disponibles: %d\n" +
            "- Libros Prestados: %d\n",
            totalBooks, availableBooks, loanedBooks
        );
    }
    
    @Override
    public String toString() {
        return String.format("Biblioteca: %s - Total libros: %d", name, books.size());
}
    public boolean registerLoan(String isbn, String borrower) {
        Book b = findBookByIsbn(isbn);
        if (b == null) return false;
        return b.registerLoan(borrower);
    }
    public boolean undoLastLoan(String isbn) {
        Book b = findBookByIsbn(isbn);
        if (b == null) return false;
        return b.undoLastLoan();
    }
    public Book.LoanRecord viewLastLoan(String isbn) {
        Book b = findBookByIsbn(isbn);
        if (b == null) return null;
        return b.getLastLoan();
    }

}
