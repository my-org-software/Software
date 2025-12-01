package com.example.software;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class UserService {
    private final Repository repo = Repository.getInstance();
    private final FineService fineService = new FineService();

    public boolean borrowItem(User user, Item item) {
        if (item.getStatus() == Status.Not_borrowed) {
            Loan loan = new Loan(user, item);
            repo.addLoan(loan);
            return true;
        }
        return false;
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

    public void checkAndUpdateOverdue(User user) {
        List<Loan> l = getUserLoans(user);
        LocalDate now = LocalDate.now();
        for (Loan loan : l) {
            System.out.println("Remiring :"+loan.getRemiringLoan()+'\n'+"---->"+loan.getOverdue()+'\n');
            if (now.isAfter(loan.getItem().getDueDate())) {
                System.out.println("*************");
                loan.setOverdue(true);
            }
        }
    }

    public List<Loan> overDueLoans() {
        List<Loan> l = new ArrayList<>();
        List<Loan> loans = repo.getLoans();
        for (Loan loan : loans) {
            if (loan.getOverdue()) {
                l.add(loan);
            }
        }
        return l;
    }


}
