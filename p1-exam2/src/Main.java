public class Main {
    public static void main(String[] args) {
        System.out.println("=== DEMO: Biblioteca y LinkedList ===\n");

        Library library = new Library("Biblioteca Central");

        Book book1 = new Book("El Quijote", "978-84-376-0494-7", "Miguel de Cervantes", 1605);
        Book book2 = new Book("Cien años de soledad", "978-84-376-0495-4", "Gabriel García Márquez", 1967);
        Book book3 = new Book("1984", "978-84-376-0496-1", "George Orwell", 1949);
        Book book4 = new Book("El amor en los tiempos del cólera", "978-84-376-0497-8", "Gabriel García Márquez", 1985);

        System.out.println("-> Agregar libros (incluye intento duplicado)");
        System.out.println("add book1: " + library.addBook(book1));
        System.out.println("add book2: " + library.addBook(book2));
        System.out.println("add book3: " + library.addBook(book3));
        System.out.println("add book4: " + library.addBook(book4));
        System.out.println("add book1 again (debe dar false): " + library.addBook(book1));

        System.out.println("\n" + library);
        System.out.println(library.getStatistics());

        System.out.println("\n-> Buscar por ISBN (978-84-376-0495-4):");
        Book found = library.findBookByIsbn("978-84-376-0495-4");
        System.out.println("  Encontrado: " + found);

        System.out.println("\n-> Buscar por título parcial ('amor'):");
        LinkedList<Book> byTitle = library.findBooksByTitle("amor");
        for (int i = 0; i < byTitle.size(); i++) System.out.println("  - " + byTitle.get(i));

        System.out.println("\n-> Buscar por autor ('García Márquez'):");
        LinkedList<Book> byAuthor = library.findBooksByAuthor("García Márquez");
        for (int i = 0; i < byAuthor.size(); i++) System.out.println("  - " + byAuthor.get(i));

        System.out.println("\n-> Libros disponibles inicialmente:");
        for (int i = 0; i < library.getAvailableBooks().size(); i++) System.out.println("  - " + library.getAvailableBooks().get(i));

        System.out.println("\n-> Registrar préstamo (ISBN: 978-84-376-0494-7) por 'user123'");
        boolean loanOk = library.registerLoan("978-84-376-0494-7", "user123");
        System.out.println("  registro ok: " + loanOk);
        System.out.println("  último préstamo: " + library.viewLastLoan("978-84-376-0494-7"));

        System.out.println("\n-> Intentar deshacer último préstamo:");
        boolean undoOk = library.undoLastLoan("978-84-376-0494-7");
        System.out.println("  undo ok: " + undoOk);
        System.out.println("  último préstamo tras undo: " + library.viewLastLoan("978-84-376-0494-7"));

        System.out.println("\n-> Usar lend() directo en un Book (sin borrower):");
        Book b1984 = library.findBookByIsbn("978-84-376-0496-1");
        System.out.println("  antes disponible: " + b1984.isAvailable());
        b1984.lend();
        System.out.println("  después disponible: " + b1984.isAvailable());
        b1984.returnBook();
        System.out.println("  tras return: " + b1984.isAvailable());

        System.out.println("\n-> Remover libro 1984:");
        System.out.println("  remove result: " + library.removeBook(b1984));
        System.out.println("  total ahora: " + library.getBooks().size());

        System.out.println("\n--- Pruebas LinkedList genérica ---");
        LinkedList<Integer> nums = new LinkedList<>();
        System.out.println("add 1,2,3");
        nums.add(1); nums.add(2); nums.add(3);
        System.out.println("size: " + nums.size());
        System.out.print("contents: "); nums.printList();
        System.out.println("contains 2: " + nums.contains(2));
        System.out.println("get(1): " + nums.get(1));
        System.out.println("remove(2): " + nums.remove(2));
        System.out.print("after remove: "); nums.printList();
        System.out.println("clear()"); nums.clear();
        System.out.println("isEmpty: " + nums.isEmpty());

        System.out.println("\nDemo completo.");

        System.out.println("\n--- Pruebas Stack ---");
        Stack<Integer> stack = new Stack<>();
        stack.push(10); stack.push(20); stack.push(30);
        System.out.println("stack size: " + stack.size());
        System.out.println("stack peek: " + stack.peek());
        System.out.println("stack pop: " + stack.pop());
        System.out.println("stack pop: " + stack.pop());
        System.out.println("stack pop: " + stack.pop());
        System.out.println("stack isEmpty: " + stack.isEmpty());

        System.out.println("\n--- Pruebas Queue ---");
        Queue<String> queue = new Queue<>();
        queue.enqueue("a"); queue.enqueue("b"); queue.enqueue("c");
        System.out.println("queue size: " + queue.size());
        System.out.println("queue peek: " + queue.peek());
        System.out.println("queue dequeue: " + queue.dequeue());
        System.out.println("queue dequeue: " + queue.dequeue());
        System.out.println("queue dequeue: " + queue.dequeue());
        System.out.println("queue isEmpty: " + queue.isEmpty());
    }
}

