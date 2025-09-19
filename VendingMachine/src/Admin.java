import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Admin {
    

    public Admin() {
        
    }

    public Scene createAdminScene() {
        VBox adminLayout = new VBox(10);

        Button addDrinksButton = new Button("Add Drinks");
        addDrinksButton.setOnAction(e -> addDrinks());

        Button removeCoinsButton = new Button("Remove Coins");
        removeCoinsButton.setOnAction(e -> removeCoins());

        Button showTotalSoldButton = new Button("Show Total Sold");
        showTotalSoldButton.setOnAction(e -> showTotalSold());

        Button showTotalRevenueButton = new Button("Show Total Revenue");
        showTotalRevenueButton.setOnAction(e -> showTotalRevenue());

        Button showTotalLeftChangeButton = new Button("Show Total Left Change");
        showTotalLeftChangeButton.setOnAction(e -> showTotalLeftChange());

        Button showUserSpendingButton = new Button("Show User Spending");
        showUserSpendingButton.setOnAction(e -> showUserSpending());

        Button showAmountRemovedButton = new Button("Show Amount Removed");
        showAmountRemovedButton.setOnAction(e -> showAmountRemoved());

        Button generateReportButton = new Button("Generate Report");
        generateReportButton.setOnAction(e -> generateReport());

        adminLayout.getChildren().addAll(
                addDrinksButton, removeCoinsButton, showTotalSoldButton,
                showTotalRevenueButton, showTotalLeftChangeButton,
                showUserSpendingButton, showAmountRemovedButton, generateReportButton
        );

        return new Scene(adminLayout, 400, 400);
    }

    private void addDrinks() {
        // Implement logic to add drinks using information from VendingMachine
        System.out.println("The number of all drinks is refreshed");
    }

    private void removeCoins() {
        // Implement logic to remove coins using information from VendingMachine
        System.out.println("The coins in collected");
    }

    private void showTotalSold() {
        // Implement logic to show total drinks sold using information from VendingMachine
        System.out.println("Showing total drinks sold ");
    }

    private void showTotalRevenue() {
        // Implement logic to show total revenue using information from VendingMachine
        System.out.println("Showing total revenue ");
    }

    private void showTotalLeftChange() {
        // Implement logic to show total left change using information from VendingMachine
        System.out.println("Showing total left change ");
    }

    private void showUserSpending() {
        // Implement logic to show user spending using information from VendingMachine
        System.out.println("Showing user spending ");
    }

    private void showAmountRemoved() {
        // Implement logic to show amount removed using information from VendingMachine
        System.out.println("Showing amount removed ");
    }

    private void generateReport() {
        // Implement logic to generate a report using information from VendingMachine
        System.out.println("Generating report ");
    }
}
