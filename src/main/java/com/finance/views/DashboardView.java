package com.finance.views;

import com.finance.FinanceTracker;

import java.text.NumberFormat;
import java.util.Locale;

import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class DashboardView {

    private final FinanceTracker tracker;

    private final BorderPane root = new BorderPane();

    // Dashboard financial values
    private Label balanceValue;
    private Label incomeValue;
    private Label expensesValue;

    private final NumberFormat currencyFormat =
            NumberFormat.getCurrencyInstance(Locale.US);

    // Constructor
    public DashboardView(FinanceTracker tracker) {
        this.tracker = tracker;
    }

    public Parent createView() {

        root.setLeft(createSidebar());
        root.setCenter(createDashboard());

        refreshDashboard();

        return root;
    }

    private VBox createSidebar() {

        VBox sidebar = new VBox(15);
        sidebar.setPadding(new Insets(30, 20, 20, 20));
        sidebar.setPrefWidth(220);
        sidebar.getStyleClass().add("sidebar");

        Label logo = new Label("◈ PURSETRACKER");
        logo.getStyleClass().add("logo");

        Label navigation = new Label("MENU");
        navigation.getStyleClass().add("section-label");

        Button dashboard = navButton("▦  Dashboard");
        Button transactions = navButton("↔  Transactions");
        Button budgets = navButton("◷  Budgets");
        Button analytics = navButton("▥  Analytics");
        Button history = navButton("▤  History");

        dashboard.setOnAction(event ->
                showDashboard()
        );

        transactions.setOnAction(event ->
                showTransactions()
        );
        history.setOnAction(event ->
                showHistory()
        );

        dashboard.getStyleClass().add("nav-active");

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        Button settings = navButton("⚙  Settings");

        sidebar.getChildren().addAll(
                logo,
                navigation,
                dashboard,
                transactions,
                budgets,
                analytics,
                history,
                spacer,
                settings
        );

        return sidebar;
    }

    private Button navButton(String name) {

        Button button = new Button(name);
        button.getStyleClass().add("nav-button");
        button.setMaxWidth(Double.MAX_VALUE);

        return button;
    }

    private VBox createDashboard() {

        VBox content = new VBox(25);
        content.setPadding(new Insets(35));
        content.getStyleClass().add("main-content");

        Label title = new Label("Dashboard");
        title.getStyleClass().add("page-title");

        Label subtitle = new Label(
                "Here's your financial overview."
        );

        subtitle.getStyleClass().add("subtitle");

        HBox cards = new HBox(18);

        VBox balanceCard = createCard(
                "TOTAL BALANCE",
                "Current balance"
        );

        VBox incomeCard = createCard(
                "TOTAL INCOME",
                "All recorded income"
        );

        VBox expensesCard = createCard(
                "TOTAL EXPENSES",
                "All recorded expenses"
        );

        cards.getChildren().addAll(
                balanceCard,
                incomeCard,
                expensesCard
        );

        cards.getChildren().forEach(node ->
                HBox.setHgrow(node, Priority.ALWAYS)
        );

        Label recentTitle = new Label("Recent Transactions");
        recentTitle.getStyleClass().add("card-title");

        Label placeholder = new Label(
                "Your transactions will appear here."
        );

        placeholder.getStyleClass().add("subtitle");

        VBox transactionsCard = new VBox(
                15,
                recentTitle,
                placeholder
        );

        transactionsCard.getStyleClass().add("card");
        transactionsCard.setPadding(new Insets(20));

        content.getChildren().addAll(
                title,
                subtitle,
                cards,
                transactionsCard
        );

        return content;
    }

    private VBox createCard(
            String heading,
            String description
    ) {

        Label title = new Label(heading);
        title.getStyleClass().add("card-label");

        Label value = new Label("$0.00");
        value.getStyleClass().add("card-value");

        Label info = new Label(description);
        info.getStyleClass().add("card-description");

        // Store references to the three financial labels
        switch (heading) {

            case "TOTAL BALANCE":
                balanceValue = value;
                break;

            case "TOTAL INCOME":
                incomeValue = value;
                break;

            case "TOTAL EXPENSES":
                expensesValue = value;
                break;
        }

        VBox card = new VBox(12, title, value, info);
        card.setPadding(new Insets(22));
        card.getStyleClass().add("card");

        return card;
    }

    // Update dashboard using actual financial data
    public void refreshDashboard() {

        balanceValue.setText(
                currencyFormat.format(tracker.getBalance())
        );

        incomeValue.setText(
                currencyFormat.format(tracker.getTotalIncome())
        );

        expensesValue.setText(
                currencyFormat.format(tracker.getTotalExpenses())
        );
    }
    private void showDashboard() {

        root.setCenter(createDashboard());

        refreshDashboard();
    }

    private void showTransactions() {

        TransactionView transactionView =
                new TransactionView(
                        tracker,
                        this::showDashboard
                );

        root.setCenter(transactionView.createView());
    }

    private void showHistory() {

        TransactionHistoryView historyView =
                new TransactionHistoryView(tracker);

        root.setCenter(historyView.createView());
    }
}