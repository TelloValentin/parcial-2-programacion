import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class Book {
    private String title;
    private String isbn;
    private String author;
    private int publicationYear;
    private boolean available;
    private int timesLoaned;

    private Stack<LoanRecord> loanHistory;

    public Book(String title, String isbn, String author, int publicationYear) {
        this.title = title;
        this.isbn = isbn;
        this.author = author;
        this.publicationYear = publicationYear;
        this.available = true;
        this.timesLoaned = 0;
        this.loanHistory = new Stack<>();
    }

    public String getTitle() { return title; }
    public String getIsbn() { return isbn; }
    public String getAuthor() { return author; }
    public int getPublicationYear() { return publicationYear; }
    public boolean isAvailable() { return available; }
    public int getTimesLoaned() { return timesLoaned; }

    public boolean registerLoan(String borrower) {
        if (!available) return false;
        available = false;
        timesLoaned++;
        LoanRecord record = new LoanRecord(borrower, Instant.now(), false);
        loanHistory.push(record);
        return true;
    }

    public boolean lend() { return registerLoan("unknown"); }

    public boolean undoLastLoan() {
        if (loanHistory.isEmpty()) return false;
        LoanRecord last = loanHistory.pop();
        if (!last.undone) {
            this.available = true;
            if (this.timesLoaned > 0) this.timesLoaned--;
            last.undone = true;
            return true;
        }
        return false;
    }

    public LoanRecord getLastLoan() { return loanHistory.peek(); }
    public void returnBook() { this.available = true; }

    @Override
    public String toString() {
        return String.format("%s (ISBN: %s) - %s - %d - %s - prestado %d veces",
            title, isbn, author, publicationYear, (available ? "disponible" : "prestado"), timesLoaned);
    }

    public static class LoanRecord {
        private final String borrower;
        private final Instant timestamp;
        private boolean undone;

        public LoanRecord(String borrower, Instant timestamp, boolean undone) {
            this.borrower = borrower;
            this.timestamp = timestamp;
            this.undone = undone;
        }

        public String getBorrower() { return borrower; }
        public Instant getTimestamp() { return timestamp; }
        public boolean isUndone() { return undone; }

        @Override
        public String toString() {
            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
                .withZone(ZoneId.systemDefault());
            return String.format("Prestado a '%s' a las %s%s", borrower, fmt.format(timestamp), (undone ? " (deshecho)" : ""));
        }
    }
}

