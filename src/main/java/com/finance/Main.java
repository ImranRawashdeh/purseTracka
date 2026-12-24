package com.finance;

import com.finance.views.DashboardView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        // Create our finance tracker
        FinanceTracker tracker = new FinanceTracker();

        // Pass the tracker into the dashboard
        DashboardView dashboard = new DashboardView(tracker);

        Scene scene = new Scene(
                dashboard.createView(),
                1200,
                750
        );

        scene.getStylesheets().add(
                getClass()
                        .getResource("/styles/dark-theme.css")
                        .toExternalForm()
        );

        stage.setTitle("PurseTracker");
        stage.setMinWidth(950);
        stage.setMinHeight(650);

        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}