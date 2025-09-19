import java.util.List;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Text;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


public class navigation extends Application {
    private Button loginButton;
    private Button registrationButton;
    private Button adminButton;
    private Button buyButton;
    private login loginscene;
    private Stage primaryStage;
    private Scene registrationscene;
    private vm vmscene;

    
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
    	this.primaryStage = primaryStage;
        primaryStage.setTitle("Navigation Bar");
        loginscene = new login(primaryStage);
        loginButton = new Button("Login");
        loginButton.setOnAction(e -> openLogin());
           
        registrationscene = new registration();
        registrationButton = new Button("Registration");
        registrationButton.setOnAction(e-> openRegistration());
        
        adminButton = new Button("Admin");
        adminButton.setOnAction(e -> openAdmin());
        
        
        vm vmscene = new vm(false);
         
        buyButton = new Button("Guest");
        
        buyButton.setOnAction(e -> openVm(vmscene));
        
        Button logManagerButton = new Button("Log Manager");
        logManagerButton.setOnAction(e -> openLogManager());
        
             
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.BOTTOM_CENTER);
        grid.setHgap(10);
        grid.setVgap(20);
        grid.setPadding(new Insets(20));
        
     // Load the background image
        Image backgroundImage = new Image("File:C:\\Users\\Anton\\Desktop\\GUI\\image\\nav.png"); // Make sure the image file is in your project directory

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

        grid.add(loginButton, 0, 0);
        grid.add(registrationButton, 1, 0);
        grid.add(adminButton, 2, 0);
        grid.add(buyButton, 3, 0);
        grid.add(logManagerButton, 4, 0);

        Scene scene = new Scene(grid, 300, 200);
        primaryStage.setTitle("Navigation Bar");
        primaryStage.setScene(scene);
        primaryStage.show();
        
    }
    private void openLogManager() {
        // Create an instance of the LogManager class
        LogManager logManager = new LogManager();

     // Simulate some entries (replace with actual entries from vm class)
        logManager.addMaintenanceEntry("Machine cleaned");
        logManager.addReportEntry("Reported issue with payment");

        // Display the log entries and claims (you can customize this based on your UI)
        System.out.println("Maintenance Entries:");
        logManager.getMaintenanceEntries().forEach(System.out::println);

        System.out.println("\nReport Entries:");
        logManager.getReportEntries().forEach(System.out::println);

        // Get and display claim entries
        List<String> claimEntries = logManager.getClaimEntries();
        System.out.println("\nClaim Entries:");
        claimEntries.forEach(System.out::println);

        // Example: Open a new window to display claims and handle them
        //openClaimManagerWindow(claimEntries);
    }
    
    private void openLogin() {
        Stage loginLayout = new Stage();
        loginLayout.setTitle("Login");

        // Create an instance of the login class
        loginscene = new login(loginLayout);

        // Use the createLoginScene method to get the login scene
        Scene loginScene = loginscene.createLoginScene();

        // Set the scene to the new window
        loginLayout.setScene(loginScene);

        // Set position of the new window, relative to the primary window
        loginLayout.setX(primaryStage.getX() + 200);
        loginLayout.setY(primaryStage.getY() + 100);

        // Show the new window
        loginLayout.show();
    }
    
    private static void openAdmin() {
        Admin admin = new Admin();
        Scene adminScene = admin.createAdminScene();

        Stage adminStage = new Stage();
        adminStage.setScene(adminScene);
        adminStage.show();
    }
    
    private void openRegistration() {
        Stage RegistrationLayout = new Stage();
        RegistrationLayout.setTitle("Registration Form");

        // Create an instance of the login class
        registration registrationPage = new registration();

        // Use the createLoginScene method to get the login scene
        Scene registrationscene = registrationPage.createRegistrationScene();

        // Set the scene to the new window
        RegistrationLayout.setScene(registrationscene);

        // Set position of the new window, relative to the primary window
        RegistrationLayout.setX(primaryStage.getX() + 200);
        RegistrationLayout.setY(primaryStage.getY() + 100);

        // Show the new window
        RegistrationLayout.show();
    }
    
     private void openVm(vm vmscene)  {
        Stage VmLayout = new Stage();
        VmLayout.setTitle(" VM");

     // Use the provided vm instance
        Scene vmScene = vmscene.createVmScene();

        // Set the scene to the new window
        VmLayout.setScene(vmScene);

        // Set position of the new window, relative to the primary window
        VmLayout.setX(primaryStage.getX() + 200);
        VmLayout.setY(primaryStage.getY() + 100);

        // Show the new window
        VmLayout.show();
    }
    
}     
        
