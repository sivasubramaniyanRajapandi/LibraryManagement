package org.example.LibraryManagement;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;



public class LendingProcess {

    private static final Logger logger = LoggerFactory.getLogger(LendingProcess.class);
    private LibraryInventory libraryInventory;
    private PatronManagement patronManagement;



    public LendingProcess(LibraryInventory libraryInventory, PatronManagement patronManagement){
        this.libraryInventory=libraryInventory;
        this.patronManagement=patronManagement;

    }

    public LibraryInventory getLibraryInventory() {
        return libraryInventory;
    }

    public void setLibraryInventory(LibraryInventory libraryInventory) {
        this.libraryInventory = libraryInventory;
    }

    public PatronManagement getPatronManagement() {
        return patronManagement;
    }

    public void setPatronManagement(PatronManagement patronManagement) {
        this.patronManagement = patronManagement;
    }
    //method to checkout the books and make the book not available for not lending again
    public boolean bookCheckout(Books book, Patrons patron){
        if (book.isAvailable()){
            patron.borrowbooks(book);
            logger.info("Book '{}' checked out by Patron '{}'",book.getTitle(),patron.getMember_id());
            book.setAvailable(false);
            return true;
        }
        logger.warn("Book '{}' is not available for checkout ",book.getTitle());
        return false;
    }

    public boolean bookreturn(Books book, Patrons patron){
        if(book != null){
            patron.returnBook(book);

            book.setAvailable(true);
            logger.info("Book '{}' returned by Patron '{}' ", book.getTitle(), patron.getMember_id());
            return true;
        }

        logger.warn("Book '{}' was not borrowed by patron '{}'", book.getTitle(),patron.getMember_id());

        return false;


    }

}

