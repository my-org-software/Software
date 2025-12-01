package com.example.software;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Librarian {
    private List<Observer> observers = new ArrayList<>();

    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    private void notifyObservers(User user, String message) {
        for (Observer o : observers) {
            o.notify(user, message);
        }
    }

    // Check all loans for overdue
    public void checkOverdue(List<Loan> loans) {
        for (Loan loan : loans) {
            if (!loan.isReturned() && loan.getDueDate().isBefore(LocalDate.now())) {
                loan.setOverdue(true); // add fine if not returned
                notifyObservers(loan.getUser(), "Your book '" + loan.getItem().getTitle() + "' is overdue!");
            }
        }
    }
}
