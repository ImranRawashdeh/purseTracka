package com.finance;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class FinanceTracker {

    private List<Transaction> transactions = new ArrayList<>();

    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }

    public BigDecimal getTotalIncome() {

        BigDecimal total = BigDecimal.ZERO;

        for (Transaction transaction : transactions) {

            if (transaction.getType().equals("INCOME")) {

                total = total.add(transaction.getAmount());
            }
        }

        return total;
    }

    public BigDecimal getTotalExpenses() {

        BigDecimal total = BigDecimal.ZERO;

        for (Transaction transaction : transactions) {

            if (transaction.getType().equals("EXPENSE")) {

                total = total.add(transaction.getAmount());
            }
        }

        return total;
    }

    public BigDecimal getBalance() {

        return getTotalIncome().subtract(getTotalExpenses());
    }

    public List<Transaction> getTransactions() {

        return transactions;
    }
}