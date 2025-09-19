
import java.util.List;
import java.util.Optional;
import java.util.Arrays;

import javafx.application.Application;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonBar.ButtonData;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.geometry.Pos;

public class vm extends Scene {
	private Alert alert;
	private Alert top;
    private Stage primaryStage;
	
    private static final int MAX_DRINKS_COUNT = 20;
    private static final String[] DRINK_NAMES = {"Coke", "7UP", "Sprite", "Red Bull"};
    private static final double[] DRINK_PRICES = {1.80, 1.80, 1.80, 1.80};
    private int[] availableDrinks = {MAX_DRINKS_COUNT, MAX_DRINKS_COUNT, MAX_DRINKS_COUNT, MAX_DRINKS_COUNT};
    private int[] clickCounts = new int[DRINK_NAMES.length];
    private TextArea yourOrderTextArea = new TextArea();
    
    private double totalCost = 0.0;
    private double accountBalance = 0.0;
    private Label totalCostLabel;
    private TextArea totalTextArea;
    
	private int clickCountCoke = 0;
    private Label clickLabelCoke = new Label("Click Count: " + clickCountCoke);
    private int clickCount7UP = 0;
    private Label clickLabel7UP = new Label("Click Count: " + clickCount7UP);
    private int clickCountSprite = 0;
    private Label clickLabelSprite = new Label("Click Count: " + clickCountSprite);
    private int clickCountRed = 0;
    private Label clickLabelRed = new Label("Click Count: " + clickCountRed);
	private TextArea orderTextArea = new TextArea();
	private Labeled actionStatus= new Label();
	private GridPane grid;
	private double topUpAmount;
	private double updatedBalance;
	private double initialBalance = 0.0;
	private boolean registeredUser = false; // Example, replace with actual user registration status
	private boolean isRegisteredUser;
	private LogManager logManager;  // Declare LogManager

	
    public vm(boolean isRegisteredUser) {
    	super(new VBox(10),600,600);
    	this.isRegisteredUser = isRegisteredUser;
    	
    	this.logManager = new LogManager();
    }
    
    public Scene createVmScene () {
    	
		// Create and configure your login scene
        VBox VmLayout = new VBox(10);
        VmLayout.setAlignment(Pos.CENTER);
    
        grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(25, 25, 25, 25));

        initializeTotalCost();
        ColumnConstraints column1 = new ColumnConstraints();
        column1.setHalignment(HPos.RIGHT);
        grid.getColumnConstraints().add(column1);
        
        Image backgroundImage = new Image("file:C:/Users/Anton/Desktop/GUI/image/back.jpg");

        // Create a BackgroundImage with the loaded image
        BackgroundImage background = new BackgroundImage(
            backgroundImage,
            BackgroundRepeat.NO_REPEAT,
            BackgroundRepeat.NO_REPEAT,
            BackgroundPosition.DEFAULT,
            new BackgroundSize(1.0, 1.0, true, true, false, false)
        		);
        // Set the background to the grid
        grid.setBackground(new Background(background));
    
        // Drinks*/
        Label drinksLabel = new Label("Select Drinks:");
        grid.add(drinksLabel, 0, 0);

        Button button1 = new Button("Coke");
        button1.setOnAction(e -> handleButton(0));
        Button button2 = new Button("7UP");
        button2.setOnAction(e -> handleButton(1));
        Button button3 = new Button("Sprite");
        button3.setOnAction(e -> handleButton(2));
        Button button4 = new Button("RED BULL");
        button4.setOnAction(e -> handleButton(3));
        Button button5 = new Button("Buy");
        button5.setOnAction(e -> handleBuyButton());
        Button button6 = new Button("Cancel");
        
        Button helpButton = new Button("Help");
        helpButton.setOnAction(e -> createAlertScene()); 
        
        Button topupButton = new Button("Top Up/Pay");
        topupButton.setOnAction(e -> createTopScene());
        
        Button claimButton = new Button("Claim");
        claimButton.setOnAction(e -> handleClaimButton());
        grid.add(claimButton, 4, 8);
        GridPane.setHalignment(claimButton, HPos.CENTER);
        claimButton.setPrefWidth(100);
        
               
        grid.add(button1, 0, 2);
        grid.add(button2, 0, 3);
        grid.add(button3, 0, 4);
        grid.add(button4, 0, 5);
        grid.add(button5, 0, 8);
        grid.add(button6, 1, 8);
        grid.add(helpButton, 2, 8);
        grid.add(topupButton, 3, 8);

        GridPane.setHalignment(button1, HPos.CENTER);
        GridPane.setHalignment(button2, HPos.CENTER);
        GridPane.setHalignment(button3, HPos.CENTER);
        GridPane.setHalignment(button4, HPos.CENTER);
        GridPane.setHalignment(button5, HPos.CENTER);
        GridPane.setHalignment(button6, HPos.CENTER);
        GridPane.setHalignment(helpButton, HPos.CENTER);

        button1.setPrefWidth(150);
        button2.setPrefWidth(150);
        button3.setPrefWidth(150);
        button4.setPrefWidth(150);
        button5.setPrefWidth(100);
        button6.setPrefWidth(100);
        helpButton.setPrefWidth(100);
        topupButton.setPrefWidth(100);
        
        // Order details
        Label costLabel = new Label("Price");
        grid.add(costLabel, 2, 1);
        
        Label cokeLabel = new Label("1.80 €");
        grid.add(cokeLabel, 2, 2);
        
        Label upLabel = new Label("1.80 €");
        grid.add(upLabel, 2, 3);
        
        Label spriteLabel = new Label("1.80 €");
        grid.add(spriteLabel, 2, 4);
        
        Label redLabel = new Label("1.80 €");
        grid.add(redLabel, 2, 5);
        
        Label orderLabel = new Label("Your Order:");
        grid.add(orderLabel, 0, 6);        

        TextArea orderTextArea = new TextArea();
        yourOrderTextArea.setEditable(false);
        grid.add(yourOrderTextArea, 1, 6);
        
        totalCostLabel = new Label("Total Cost:");
        grid.add(totalCostLabel, 0, 7);
                        
        grid.add(clickLabelCoke, 1, 2);
        grid.add(clickLabel7UP, 1, 3);
        grid.add(clickLabelSprite, 1, 4);
        grid.add(clickLabelRed, 1, 5);
        grid.add(actionStatus, 2, 0);
       
        orderLabel.setPrefWidth(250);
        orderTextArea.setPrefWidth(100);
        
        totalTextArea.setPrefWidth(100);
        clickLabelCoke.setPrefWidth(200);
        clickLabel7UP.setPrefWidth(200);
        clickLabelSprite.setPrefWidth(200);
        clickLabelRed.setPrefWidth(200);
        actionStatus.setPrefWidth(250);
        
        initializeTotalCost();
        
        VmLayout.getChildren().addAll(grid);
        
        return new Scene(VmLayout, 700, 500);
    }
    
    private void handleBuyButton() {
    	System.out.println("Initial Balance: " + initialBalance);
        System.out.println("Total Cost: " + totalCost);

        // Calculate the change
        double change = initialBalance - totalCost;

        // Check if the account has enough money to make the purchase
        if (initialBalance >= totalCost) {
            if (isRegisteredUser) {
                showAlert("Purchase successful! You received a discount of €0.10 for each drink.\n" +
                        "Change: €" + String.format("%.2f", change));
            } else {
                // Show a message that the machine doesn't give change for unregistered users
                showAlert("Purchase successful! This machine doesn't give change for unregistered users.");
            }
            // ... (existing code)
        } else {
            showAlert("Insufficient funds. Please top up your account.");
        }
        }
                      
    private void createAlertScene() {
        alert = new Alert(AlertType.INFORMATION);
        alert.initModality(Modality.APPLICATION_MODAL);
        alert.initOwner(primaryStage);
        alert.setTitle("Help Information");
        alert.setHeaderText(null);
        alert.setContentText("Hello, this is short description of Vending Machine interface:"
        		+ "\n\n1. If you wont to pick some drink pres on button with the needed name of drink, on the right side you "
        		+ "will see the number of drinks you picked."
        		+ "\n2. Next to the number of drinks you will see the price"
        		+ "\n3. Under the buttons you will see field 'Youre order' here you will see all you choose"
        		+ "\n4. Under the field 'Youre order' you will see field 'TotalCost' with total price of your order"
        		+ "\n5. Button 'TOP UP' for TOP UP your balance"
        		+ "\n6. Button 'Done' for finis your order and pay"
        		+ "\n7. Button 'Cancel' for canceling order ");

        alert.showAndWait();
    }
    
    public void createTopScene() {
        // Create a TextInputDialog for top-up
        TextInputDialog topUpDialog = new TextInputDialog("0");
        topUpDialog.setTitle("Top-Up Balance");
        topUpDialog.setHeaderText("Enter the amount to top up:");

        // Show the dialog and wait for the user's input
        Optional<String> result = topUpDialog.showAndWait();

        // Process the user's input
        result.ifPresent(amount -> {
            try {
                // Parse the entered amount
                topUpAmount = Double.parseDouble(amount);

             // Update the initial balance
                initialBalance += topUpAmount;
             // Display the updated balance
                actionStatus.setText("Your Balance: " + initialBalance);
            } catch (NumberFormatException e) {
                // Handle invalid input (non-numeric)
                Alert alert = new Alert(AlertType.ERROR);
                alert.setTitle("Invalid Input");
                alert.setHeaderText(null);
                alert.setContentText("Please enter a valid numeric amount for top-up.");
                alert.showAndWait();
            }
        });
    }

    
    private void handleButton(int drinkIndex) {
    	
    	if (clickCounts[drinkIndex] < MAX_DRINKS_COUNT && availableDrinks[drinkIndex] > 0) {
            // Increment the click count
            clickCounts[drinkIndex]++;

            // Update the label with the new click count and available count
            availableDrinks[drinkIndex]--;
            updateClickLabel(drinkIndex);

            // Add the selected drink to the "Your Order" text area
            addToOrderTextArea(DRINK_NAMES[drinkIndex], DRINK_PRICES[drinkIndex]);

            // Update the "Your Order" text area
            updateOrderTextArea();
        } else {
            showAlert("Maximum limit reached or no more available for " + DRINK_NAMES[drinkIndex] + "!");
        }
     }
    
    
    
    private void updateOrderTextArea() {
        // You might want to update the "Your Order" text area here
        // For example, you can set the text directly or update it based on the contents of yourOrderTextArea
        // For now, let's assume that yourOrderTextArea is a TextArea in your UI
        yourOrderTextArea.setText(yourOrderTextArea.getText());
    }
    
    private void updateClickLabel(int drinkIndex) {
        Label clickLabel = getClickLabel(drinkIndex);
        clickLabel.setText("Click count: " + clickCounts[drinkIndex] + " (Available: " + availableDrinks[drinkIndex] + ")");
    }

    private Label getClickLabel(int drinkIndex) {
        switch (drinkIndex) {
            case 0:
                return clickLabelCoke;
            case 1:
                return clickLabel7UP;
            case 2:
                return clickLabelSprite;
            case 3:
                return clickLabelRed;
            default:
                throw new IllegalArgumentException("Invalid drink index");
        }
    }
    
    private void showAlert(String message) {
        Alert alert = new Alert(AlertType.WARNING);
        alert.setTitle("Warning");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
 // Add this method to initialize the total cost label and text area
    private void initializeTotalCost() {
    	// Create the total text area
        totalTextArea = new TextArea();
        totalTextArea.setEditable(false);

        // Add the total text area to the grid
        grid.add(totalTextArea, 1, 7);

        // Set the preferred width for the total text area
        totalTextArea.setPrefWidth(100);
    }
 // Add this method to update the total text area
    private void updateTotalTextArea() {
        totalTextArea.setText("Total: $" + totalCost);
    }
    
 // Modify addToOrderTextArea to update the total cost
    private void addToOrderTextArea(String drinkName, double price) {
        yourOrderTextArea.appendText(drinkName + ": €" + price + "\n");

        // Check if there is enough money in the account for a discount
        if (isRegisteredUser && accountBalance >= price) {
            // Apply a discount of 10 cents for each drink
            totalCost += (price - 0.10);
            // Deduct the cost from the account balance
            accountBalance -= price;
        } else {
            // If not enough money, add the full price to the total cost
            totalCost += price;
        }

        // Update the total cost
        updateTotalTextArea();
    }
    
    private void handleClaimButton() {
        // Create a TextInputDialog for entering the complaint
        TextInputDialog claimDialog = new TextInputDialog();
        claimDialog.setTitle("Make a Claim");
        claimDialog.setHeaderText("Enter your complaint:");
        claimDialog.setContentText("Complaint:");

        // Show the dialog and wait for the user's input
        Optional<String> result = claimDialog.showAndWait();

        // Process the user's input
        result.ifPresent(complaint -> {
            // Log the complaint in the maintenance log
            String logEntry = "User Complaint: " + complaint;
            logManager.addMaintenanceEntry(logEntry);

            // Show a confirmation dialog
            Alert confirmationAlert = new Alert(AlertType.INFORMATION);
            confirmationAlert.setTitle("Claim Submitted");
            confirmationAlert.setHeaderText(null);
            confirmationAlert.setContentText("Your claim has been submitted successfully.");
            confirmationAlert.showAndWait();
        });
    }

    
    
}
    
    

         
    








