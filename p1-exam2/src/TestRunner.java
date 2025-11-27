public class TestRunner {
    private static int failures = 0;

    public static void main(String[] args) {
        System.out.println("Running tests...");

        testLinkedList();
        testStack();
        testQueue();
        testBookAndLibrary();

        if (failures == 0) {
            System.out.println("ALL TESTS PASSED");
            System.exit(0);
        } else {
            System.out.println(failures + " TEST(S) FAILED");
            System.exit(1);
        }
    }

    private static void fail(String msg) {
        System.err.println("FAIL: " + msg);
        failures++;
    }

    private static void assertTrue(boolean cond, String msg) {
        if (!cond) fail(msg);
    }

    private static void assertEquals(Object a, Object b, String msg) {
        if (a == null) {
            if (b != null) fail(msg + " (expected null, was " + b + ")");
        } else if (!a.equals(b)) {
            fail(msg + " (expected '" + a + "' but was '" + b + "')");
        }
    }

    private static void testLinkedList() {
        System.out.println("- LinkedList tests");
        LinkedList<Integer> list = new LinkedList<>();
        assertTrue(list.isEmpty(), "LinkedList should start empty");
        list.add(1); list.add(2); list.add(3);
        assertEquals(3, list.size(), "LinkedList size after adds");
        assertTrue(list.contains(2), "LinkedList should contain 2");
        assertEquals(2, list.get(1), "LinkedList get(1)");
        assertTrue(list.remove(2), "LinkedList remove existing element");
        assertTrue(!list.contains(2), "LinkedList should not contain 2 after removal");
        list.addFirst(0);
        assertEquals(0, list.get(0), "LinkedList addFirst puts 0 at index 0");
        int removed = list.removeFirst();
        assertEquals(0, removed, "LinkedList removeFirst returned the first element");
        list.clear();
        assertTrue(list.isEmpty(), "LinkedList should be empty after clear");
    }

    private static void testStack() {
        System.out.println("- Stack tests");
        Stack<String> st = new Stack<>();
        assertTrue(st.isEmpty(), "Stack should start empty");
        st.push("a"); st.push("b"); st.push("c");
        assertEquals(3, st.size(), "Stack size after pushes");
        assertEquals("c", st.peek(), "Stack peek returns top");
        assertEquals("c", st.pop(), "Stack pop returns top");
        assertEquals("b", st.pop(), "Stack pop returns next");
        assertEquals("a", st.pop(), "Stack pop returns last");
        assertTrue(st.isEmpty(), "Stack should be empty after pops");
    }

    private static void testQueue() {
        System.out.println("- Queue tests");
        Queue<Integer> q = new Queue<>();
        assertTrue(q.isEmpty(), "Queue should start empty");
        q.enqueue(1); q.enqueue(2); q.enqueue(3);
        assertEquals(3, q.size(), "Queue size after enqueues");
        assertEquals(1, q.peek(), "Queue peek returns head");
        assertEquals(1, q.dequeue(), "Queue dequeue returns head");
        assertEquals(2, q.dequeue(), "Queue dequeue returns next");
        assertEquals(3, q.dequeue(), "Queue dequeue returns last");
        assertTrue(q.isEmpty(), "Queue should be empty after dequeues");
    }

    private static void testBookAndLibrary() {
        System.out.println("- Book & Library tests");
        Library lib = new Library("TestLib");
        Book b1 = new Book("A", "isbn-1", "Author X", 2000);
        Book b2 = new Book("B", "isbn-2", "Author Y", 2010);
        assertTrue(lib.addBook(b1), "Library should add book1");
        assertTrue(lib.addBook(b2), "Library should add book2");
        assertTrue(!lib.addBook(b1), "Adding duplicate book should return false");
        assertEquals(b1, lib.findBookByIsbn("isbn-1"), "Find by ISBN should return book1");

        boolean loaned = lib.registerLoan("isbn-1", "tester");
        assertTrue(loaned, "registerLoan should succeed when available");
        Book.LoanRecord rec = lib.viewLastLoan("isbn-1");
        assertTrue(rec != null && "tester".equals(rec.getBorrower()), "Last loan record borrower matches");

        boolean undone = lib.undoLastLoan("isbn-1");
        assertTrue(undone, "undoLastLoan should succeed");
        assertTrue(lib.viewLastLoan("isbn-1") == null || lib.viewLastLoan("isbn-1").isUndone(), "After undo, last loan is undone or null");

        assertTrue(lib.removeBook(b2), "removeBook should remove existing book");
        assertTrue(lib.getBooks().size() == 1, "Library should have one book after removal");
    }
}
