package org.example.LibraryManagement;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PatronManagement {

    private static final Logger logger = LoggerFactory.getLogger(PatronManagement.class);
    //list that contains the patrons

    //patronManagement is aggregated with the Patrons
    //Patrons object is responsible for maintaining the patorns borrowing history
    private List<Patrons> patronsList= new ArrayList<Patrons>();

    public List<Patrons> getPatronsList() {
        return patronsList;
    }

    public void setPatronsList(List<Patrons> patronsList) {
        this.patronsList = patronsList;
    }

    //method to add new patrons
    public void addNewPatron(Patrons patron){
        patronsList.add(patron);
        logger.info("Patron '{}' added sucessfully", patron.getName());
    }


    //method to update the name of the person
    public void updateNameOfPatrons(long memberId, String newname) {
        for (Patrons patron : patronsList) {
            if (patron.getMember_id() == memberId) {
                patron.setName(newname);
                logger.info("Patron '{}' name updated successfully", patron.getMember_id());
                return;
            }
        }
        logger.error("Patron with memberId '{}' not found.", memberId);
        throw new IllegalArgumentException("Patron with memberId "+ memberId + "Not found");

    }
    //method to update the new mobile number
    public void updateMobileNumber(long memberId, long newMobileNumber){
        for(Patrons patron : patronsList){
            if(patron.getMember_id() == memberId){
                patron.setMobileNumber(newMobileNumber);
                logger.info("Patron '{}' mobile number updated successfully.", memberId);
                return;
            }
        }
        logger.error("Patron with memberId '{}' not found.", memberId);
        throw new IllegalArgumentException("Patron with memberId "+ memberId + "Not found");


    }
    //method to update the patron's email id
    public void updateEmail(long memberId, String newEmail){
        for(Patrons patron: patronsList){
            if(patron.getMember_id() == memberId){
                patron.setEmailId(newEmail);
                logger.info("Patron '{}' email updated successfully.", memberId);
                return;
            }
        }
        logger.error("Patron with memberId '{}' not found.", memberId);
        throw new IllegalArgumentException("Patron with memberId "+ memberId + "Not found");
    }

}
