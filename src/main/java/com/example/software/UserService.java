package com.example.software;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Service class to handle user operations such as borrowing items, checking loans, and managing overdue items.
 */
public class UserService {
    /**
     * Singleton repository instance for accessing users, books, and loans.
     */
    private final Repository repo = Repository.getInstance();

    /**
     * Fine service for computing fines (currently unused, but available for future use).
     */
    private final FineService fineService = new FineService();


    /**
     * Allows a user to borrow an item if it is not already borrowed.
     *
     * @param user the user who wants to borrow the item
     * @param item the item to be borrowed
     * @return true if the borrow is successful; false if the item is already borrowed
     */
    public boolean borrowItem(User user, Item item) {
        if (item.getStatus() == Status.Not_borrowed) {
            Loan loan = new Loan(user, item);
            repo.addLoan(loan);
            return true;
        }
        return false;
    }

    /**
     * Returns a list of loans belonging to a specific user.
     *
     * @param user the user to get loans for
     * @return an ArrayList of loans for the given user
     */
    public ArrayList<Loan> getUserLoans(User user) {
        ArrayList<Loan> loans = new ArrayList<>();
        for (Loan loan : repo.getLoans()) {
            if (loan.getUser().equals(user)) {
                loans.add(loan);
            }
        }
        return loans;
    }


    /**
     * Returns a list of all library items (currently only books).
     *
     * @return ObservableList of items available in the library
     */
    public ObservableList<Item> getLibraryItems() {
        return FXCollections.observableArrayList(repo.getItems());
    }


    /**
     * Checks a user's loans and marks them as overdue if their due date has passed.
     *
     * @param user the user whose loans should be checked
     */
    public void checkAndUpdateOverdue(User user) {
        LocalDate now = LocalDate.now();
        for (Loan loan : getUserLoans(user)) {
            if (now.isAfter(loan.getItem().getDueDate())) {
                loan.setOverdue(true);
                updateUserStatus(user);
            }
        }
        applyFine(user);
    }

    /**
     * Returns a list of overdue loans for a specific user.
     *
     * @param user the user to get overdue loans for
     * @return List of loans that are overdue
     */
    public List<Loan> overDueLoans(User user) {
        List<Loan> l = new ArrayList<>();
        List<Loan> loans = getUserLoans(user);
        for (Loan loan : loans) {
            if (loan.getOverdue()) {
                l.add(loan);
            }
        }
        return l;
    }

    public boolean payLoan(String isbn) {
        boolean b = repo.removeLoan(isbn);
        return b;
    }

    public boolean payFine(String isbn) {
        boolean b = repo.removeLoan(isbn);
        return b;
    }

    public void applyFine(User user) {
        user.setBalance(0);
        List<Loan> l = overDueLoans(user);
        updateUserStatus(user);
        FineService fineService = new FineService();
        for (Loan loan : l) {
            if (loan.getItem() instanceof Book) {
                fineService.setStrategy(new BookFineStrategy());
                double fine = fineService.computeFine(loan);
                user.setBalance(user.getBalance() + fine);
            } else if (loan.getItem() instanceof CD) {
                fineService.setStrategy(new CDFineStrategy());
                double fine = fineService.computeFine(loan);
                user.setBalance(user.getBalance() + fine);
            }
        }
    }

    public void updateUserStatus(User user) {
        List<Loan> loans = getUserLoans(user);
        List<Loan> loansOverDue = overDueLoans(user);
        if (!loansOverDue.isEmpty()) {
            user.setStatus(UserStatus.BLOCKED);
        } else if (!loans.isEmpty()) {
            user.setStatus(UserStatus.ACTIVE);
        } else {
            user.setStatus(UserStatus.INACTIVE);
        }
    }

    public void addUserToWaitingList(User user, Item item) {
        repo.addToWaitingList(user, item);
    }

    public void printAllWaitingUsers(User user) {
        repo.printWaitingList(user);
    }

    public void removeUserFromWaitingList(User user) {
        repo.removeFromWaitingList(user);
    }

    public void checkItemInWaitingList(Item item) {
        HashMap<User, Item> waitingList = repo.getWaitingList();
        User foundUser = null;
        for (Map.Entry<User, Item> entry : waitingList.entrySet()) {
            if (entry.getValue().equals(item)) {
                foundUser = entry.getKey();
                break;
            }
        }
        if (foundUser != null) {
            String message = "The book: " + item.getTitle() + " you wanted to borrow has now been returned. You may proceed to borrow it if you'd like.";
            EmailNotifier notifier = new EmailNotifier();
            notifier.notify(foundUser, message);
            waitingList.remove(foundUser);

        }
    }

    public boolean searchLoan(String isbn, User user) {
        if (repo.searchLoan(isbn).getUser().equals(user)) {
            return true;
        }
        return false;
    }


}
