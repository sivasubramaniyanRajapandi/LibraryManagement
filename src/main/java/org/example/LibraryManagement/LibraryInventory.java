package org.example.LibraryManagement;

import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LibraryInventory {


   private static final Logger logger = LoggerFactory.getLogger(LibraryInventory.class);

    // an array list to store the book objects
    //total no of the books available in the store
    List<Books> booksList=new ArrayList<Books>();

    //getters and the setters for the books list

    public List<Books> getBooksList() {

        return booksList;

    }

    public void setBooksList(List<Books> booksList) {
        this.booksList = booksList;
    }


    //suppose if we are going to initialize it with the empty books

    public LibraryInventory(){
        this.booksList = new ArrayList<>();
    }

    //suppose if we are going to initialize it with the list of books

    public LibraryInventory(List<Books> booksList) {
        this.booksList = booksList;
    }

    //library inventory is aggreated with the books
    //it has the functionality to add, remove and update books

    //method to add the books in the inventory
    public void addBooks(Books book){
        booksList.add(book);
        logger.info("Book '{}' added successfully to inventory.", book.getTitle());
    }

    //method to remove the books in the inventory
    public void removeBooks(Books book){
        booksList.remove(book);
        logger.info("Book '{}' removed successfully from inventory.", book.getTitle());
    }

    //method to update the books in the inventory
    public void updattitle(Books book, String title){
        book.setTitle(title);
        logger.info("Book '{}' title updated successfully.", book.getISBN());
    }
    //method to update the author name of the books
    public void updateauthor(Books book, String author){
        book.setAuthor(author);
        logger.info("Book '{}' author updated successfully.", book.getISBN());
    }


    //method to update the ISBN of the books
    public void updateISBN(Books book, long ISBN){
        book.setISBN(ISBN);
        logger.info("Book '{}' ISBN updated successfully.", book.getTitle());

    }

    //method to update the publicationYear
    public void updatepublicationYear(Books book, int publicationYear){
        book.setPublicationYear(publicationYear);
        logger.info("Book '{}' publication year updated successfully.", book.getTitle());
    }

    //method to search the books
    public List<Books> searchBooksByTitle(String title){
        List<Books> result = new ArrayList<>();
        for(Books book : booksList){
            if(book.getTitle().equalsIgnoreCase(title) ) {
                result.add(book);
            }
        }
        logger.info("Found {} books with title '{}'.", result.size(), title);
        return result;
    }
    public List<Books> searchBooksByAuthor(String authorname){
        List<Books> result = new ArrayList<>();
       // String normaizedSearchname = authorname.replaceAll("\\s+","").toLowerCase();
       // System.out.println("the NormalizedsearchName after replacing all the spaces is "+ normaizedSearchname);
        for(Books book : booksList){
            if(book.getAuthor().equalsIgnoreCase(authorname)){
                result.add(book);
            }

        }
        logger.info("Found {} books by author '{}'.", result.size(), authorname);
        return result;
    }
    public Books SearchBookByISBN(long ISBN)throws BookNotFoundException{
        for(Books book: booksList){
            if(book.getISBN() == ISBN){
                return book;
            }
        }
        logger.error("Book with ISBN '{}' not found in inventory.", ISBN);
        throw new BookNotFoundException("Books with the ISBN"+ ISBN +" not found");

    }

    //can we add the methods to take care of whether a book is available or not

  /*  public boolean isBookAvailableForCheckout(Books book){

        if(book.isAvailable()){
            System.out.println("Book is available for checkout/lending");
            return true;
        } else {
            System.out.println("Book is not available for checkout/lending");
            return false;
        }
    }*/









}
