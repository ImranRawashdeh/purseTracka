package com.finance.views;

import com.finance.FinanceTracker;
import com.finance.Transaction;

import java.text.NumberFormat;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

import javafx.collections.FXCollections;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.Insets;

public class TransactionHistoryView {

    private final FinanceTracker tracker;

    private final TableView<Transaction> table =
            new TableView<>();

    public TransactionHistoryView(FinanceTracker tracker) {
        this.tracker = tracker;
    }

    public Parent createView() {

        VBox content = new VBox(20);
        content.setPadding(new Insets(35));
        content.getStyleClass().add("main-content");

        Label title = new Label("Transaction History");
        title.getStyleClass().add("page-title");

        Label subtitle = new Label(
                "Review all your recorded income and expenses."
        );
        subtitle.getStyleClass().add("subtitle");

        // Create table columns
        TableColumn<Transaction, String> dateColumn =
                new TableColumn<>("Date");

        dateColumn.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(
                        data.getValue().getDate().format(
                                DateTimeFormatter.ofPattern("MM/dd/yyyy")
                        )
                )
        );

        TableColumn<Transaction, String> descriptionColumn =
                new TableColumn<>("Description");

        descriptionColumn.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(
                        data.getValue().getDescreption()
                )
        );

        TableColumn<Transaction, String> typeColumn =
                new TableColumn<>("Type");

        typeColumn.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(
                        data.getValue().getType()
                )
        );

        TableColumn<Transaction, String> amountColumn =
                new TableColumn<>("Amount");

        amountColumn.setCellValueFactory(data -> {

            Transaction transaction = data.getValue();

            String amount = NumberFormat
                    .getCurrencyInstance(Locale.US)
                    .format(transaction.getAmount());

            return new javafx.beans.property.SimpleStringProperty(
                    amount
            );
        });

        table.getColumns().addAll(
                dateColumn,
                descriptionColumn,
                typeColumn,
                amountColumn
        );

        table.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY
        );

        table.getStyleClass().add("finance-table");

        // Load existing transactions
        refreshTable();

        VBox tableCard = new VBox(table);
        tableCard.setPadding(new Insets(20));
        tableCard.getStyleClass().add("card");

        VBox.setVgrow(table, Priority.ALWAYS);
        VBox.setVgrow(tableCard, Priority.ALWAYS);

        content.getChildren().addAll(
                title,
                subtitle,
                tableCard
        );

        return content;
    }

    public void refreshTable() {

        table.setItems(
                FXCollections.observableArrayList(
                        tracker.getTransactions()
                )
        );
    }
}
