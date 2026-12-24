package com.finance.views;

import com.finance.FinanceTracker;
import com.finance.Transaction;

import java.math.BigDecimal;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;

public class TransactionView {

    private final FinanceTracker tracker;

    private final Runnable onTransactionAdded;

    private TextField descriptionField;
    private TextField amountField;

    private ToggleGroup transactionType;

    public TransactionView(
            FinanceTracker tracker,
            Runnable onTransactionAdded) {

        this.tracker = tracker;
        this.onTransactionAdded = onTransactionAdded;
    }

    public Parent createView() {

        VBox content = new VBox(20);
        content.setPadding(new Insets(40));
        content.getStyleClass().add("main-content");

        Label title = new Label("Add Transaction");
        title.getStyleClass().add("page-title");

        Label subtitle = new Label(
                "Record your income and expenses."
        );
        subtitle.getStyleClass().add("subtitle");

        // Transaction type selection
        Label typeLabel = new Label("TRANSACTION TYPE");
        typeLabel.getStyleClass().add("card-label");

        transactionType = new ToggleGroup();

        RadioButton incomeButton = new RadioButton("Income");
        incomeButton.setToggleGroup(transactionType);
        incomeButton.setUserData("INCOME");
        incomeButton.setSelected(true);

        RadioButton expenseButton = new RadioButton("Expense");
        expenseButton.setToggleGroup(transactionType);
        expenseButton.setUserData("EXPENSE");



        incomeButton.getStyleClass().add("form-radio");
        expenseButton.getStyleClass().add("form-radio");

        HBox typeButtons = new HBox(
                20,
                incomeButton,
                expenseButton
        );

        // Description
        Label descriptionLabel = new Label("DESCRIPTION");
        descriptionLabel.getStyleClass().add("card-label");

        descriptionField = new TextField();
        descriptionField.setPromptText("e.g. Monthly salary/rent");
        descriptionField.getStyleClass().add("form-field");

        // Change description example based on transaction type
        transactionType.selectedToggleProperty().addListener(
                (observable, oldValue, newValue) -> {

                    if (newValue != null) {

                        String selectedType = newValue
                                .getUserData()
                                .toString();

                        if (selectedType.equals("INCOME")) {

                            descriptionField.setPromptText(
                                    "e.g. Monthly Salary, Freelance Work"
                            );

                        } else {

                            descriptionField.setPromptText(
                                    "e.g. Rent, Groceries, Utilities"
                            );
                        }
                    }
                }
        );

        // Amount
        Label amountLabel = new Label("AMOUNT ($)");
        amountLabel.getStyleClass().add("card-label");

        amountField = new TextField();
        amountField.setPromptText("Enter amount");
        amountField.getStyleClass().add("form-field");

        // Add button
        Button addButton = new Button("Add Transaction");
        addButton.getStyleClass().add("add-button");
        addButton.setOnAction(event -> addTransaction());

        VBox form = new VBox(
                12,
                typeLabel,
                typeButtons,
                descriptionLabel,
                descriptionField,
                amountLabel,
                amountField,
                addButton
        );

        form.setPadding(new Insets(30));
        form.setMaxWidth(550);
        form.getStyleClass().add("card");

        content.getChildren().addAll(
                title,
                subtitle,
                form
        );

        return content;
    }

    private void addTransaction() {

        String description = descriptionField.getText().trim();
        String amountText = amountField.getText().trim();

        if (description.isEmpty() || amountText.isEmpty()) {

            showAlert(
                    "Missing Information",
                    "Please enter both a description and amount."
            );

            return;
        }

        try {

            BigDecimal amount = new BigDecimal(amountText);

            if (amount.compareTo(BigDecimal.ZERO) <= 0) {

                showAlert(
                        "Invalid Amount",
                        "Amount must be greater than zero."
                );

                return;
            }

            String type = transactionType
                    .getSelectedToggle()
                    .getUserData()
                    .toString();

            Transaction transaction = new Transaction(
                    description,
                    amount,
                    type
            );

            tracker.addTransaction(transaction);

            showAlert(
                    "Success",
                    "Transaction successfully added!"
            );

            descriptionField.clear();
            amountField.clear();

        } catch (NumberFormatException exception) {

            showAlert(
                    "Invalid Amount",
                    "Please enter a valid numerical amount."
            );
        }
    }

    private void showAlert(String title, String message) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }
}
