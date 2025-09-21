package org.example.LibraryManagement;

public class DriverClass {
    public static void main(String[] args) throws BookNotFoundException {
        Books book1=new Books ("Atomic Habits", "James Clear",
                        9781847941831l,2022);

        Books book2=new Books("The Mountain is You","Brianna Wiest",9781949759228l,2024);


        Patrons patron1=new Patrons(770849l,
                "sivasubramaniyan",7708495689l,"sivaraja202000@gmail.com");

        Patrons patron2=new Patrons(9445956l,"someon1",9445987594l,"someon12900@gamil.com");

        //adding books to the library inventory

        LibraryInventory libraryInventory=new LibraryInventory();

        libraryInventory.addBooks(book1);
        libraryInventory.addBooks(book2);

        //adding patrons into the PatronsList
        PatronManagement patronManagement=new PatronManagement();

        patronManagement.addNewPatron(patron1);
        patronManagement.addNewPatron(patron2);

        //making the patrons to borrow the books
        patron1.borrowbooks(book1);
        patron2.borrowbooks(book2);

        patron1.getBorrowedBooks();
        patron2.getBorrowedBooks();

        System.out.println(patron1);
        System.out.println(patron2);

        //methods  to return the books

        //patron1.returnBook(book1);
        //patron2.returnBook(book2);

        System.out.println(patron1);
        System.out.println(patron2);


        LendingProcess lendingProcess=new LendingProcess(libraryInventory,patronManagement);

        lendingProcess.bookCheckout(book1,patron1);
        lendingProcess.bookCheckout(book2,patron2);


























    }

}


