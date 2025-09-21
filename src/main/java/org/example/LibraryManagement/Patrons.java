package org.example.LibraryManagement;

import java.util.ArrayList;
import java.util.List;

public class Patrons {
    private long member_id ;
    private String name;
    private long mobileNumber;
    private String emailId ;
    private List<Books> borrowedBooks;

    public Patrons(long member_id, String name, long mobileNumber, String emailId) {
        this.member_id = member_id;
        this.name = name;
        this.mobileNumber = mobileNumber;
        this.emailId = emailId;
        borrowedBooks = new ArrayList<>();

    }

    public List<Books> getBorrowedBooks() {

        return borrowedBooks;
    }

    public void setBorrowedBooks(List<Books> borrowedBooks) {
        this.borrowedBooks = borrowedBooks;
    }

    public long getMember_id() {
        return member_id;
    }

    public void setMember_id(long member_id) {
        this.member_id = member_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(long mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public void borrowbooks(Books book){
        borrowedBooks.add(book);
        //book.setAvailable(false);
        //add book to the borrowed list

    }
    public void returnBook(Books book){
        if(borrowedBooks.contains(book)){
            borrowedBooks.remove(book);
           // book.setAvailable(true);
        }


    }

    @Override
    public String toString() {
        return "Patron{" +
                "member_id=" + member_id +
                ", name='" + name + '\'' +
                ", emailId='" + emailId + '\'' +
                ", borrowedBooks=" + borrowedBooks.size() +
                '}';
    }



}
