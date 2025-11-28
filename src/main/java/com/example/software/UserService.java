package com.example.software;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.ArrayList;

public class UserService {
    private final Repository repo = Repository.getInstance();
    public String borrowItem(User user, Item item) {
        if (item.getStatus() == Status.Not_borrowed) {
            item.borrow();
            Loan loan = new Loan(user, item);
            repo.addLoan(loan);
            user.addLoan(loan);
            return "SUCCESS";
        }
        return "ALREADY_BORROWED";
    }

    public ArrayList<Loan> getUserLoans(User user) {
        ArrayList<Loan> loans = new ArrayList<>();
        for (Loan loan : repo.getLoans()) {
            if (loan.getUser().equals(user)) {
                loans.add(loan);
            }
        }
        return loans;
    }
    public ObservableList<Item> getLibraryItems() {
        return FXCollections.observableArrayList(repo.getBooks());
    }
}
