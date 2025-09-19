
import javafx.geometry.Pos;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.image.Image;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class login extends Scene {

	private Stage primaryStage;
    private VBox loginLayout;
    private vm vmscene;
    private boolean isRegisteredUser;
    private String[] userInfo; // Array to store user information
	private login registrationScene;


	public login (Stage primaryStage) {
		super(new VBox(10),300,200);
		this.primaryStage = primaryStage;
		userInfo = new String[4]; // Assuming we have four pieces of user information
	}
	public Scene createLoginScene () {
			// Create and configure your login scene
	        VBox loginLayout = new VBox(10);
	        loginLayout.setAlignment(Pos.CENTER);
	        		
	        Button userButton = new Button("User");
	        Button passwordButton = new Button("Password");
	        TextField userTextField = new TextField(); // Initialize the user TextField
	        userTextField.setPromptText("Enter user name"); // Set a prompt text
	        PasswordField passwordTextField = new PasswordField(); // Initialize the password TextField
	        passwordTextField.setPromptText("Enter your password"); // Set a prompt text
	        Button submitButton = new Button ("Submit");
	        submitButton.setOnAction(e -> handleLogin(userTextField.getText(), passwordTextField.getText()));
	        
	        GridPane grid = new GridPane();
	        grid.setAlignment(Pos.BOTTOM_CENTER);
	        grid.setHgap(10);
	        grid.setVgap(50);
	        grid.setPadding(new Insets(10));

        // Load the background image
	        Image backgroundImage = new Image("file:C:/Users/Anton/Desktop/GUI/image/login2.jpg");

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

	        grid.add(userButton, 0, 0);
	        grid.add(userTextField, 1, 0);
	        grid.add(submitButton, 1, 2);
	        grid.add(passwordButton, 0, 1);
	        grid.add(passwordTextField, 1, 1);
        
	        userButton.setPrefWidth(150);
	        passwordButton.setPrefWidth(150);
	        submitButton.setPrefWidth(100);
	        userTextField.setPrefWidth(250);
	        passwordTextField.setPrefWidth(250);

	        loginLayout.getChildren().addAll(grid );
	        
	        return new Scene(loginLayout, 300, 200);
	    }
	public void setUserInfo1(String[] userInfo) {
        this.userInfo = userInfo;

        // Update the UI or perform actions based on the user information
        // For example, display a welcome message
        String firstName = userInfo[0].split(":")[1].trim();
        Label welcomeLabel = new Label("Welcome, " + firstName);
        loginLayout.getChildren().add(welcomeLabel);
    }
	
	    public boolean handleLogin(String username, String password) {
	        // Check if the entered username and password match
	        if ("Anton".equals(username) && "12345".equals(password)) {
	        	// Store user information in the Login class
	            userInfo[0] = "First Name: Anton";	     
	            userInfo[3] = "Password: 12345";
	        	
	        	// Open the VM window
	            openVmWindow(true);
	         // Set user information in the registration class
	            registrationScene.setUserInfo1(userInfo);
	            return true;
	        } else {
	            // Show an alert for unsuccessful login
	            showAlert("Login Failed", "Invalid username or password. Please try again.");
	            
	            return false;
	            
	        }
	        
	        
	    }

	    private void openVmWindow(boolean isRegisteredUser) {
	    	
	    	if (primaryStage != null) {
	    	// Create a stage for the VM window
	        Stage vmStage = new Stage();
	        vmStage.setTitle("Vending Machine");

	        // Create an instance of the VM class and get the VM scene
	        vm vmScene = new vm(isRegisteredUser);
	        Scene vmSceneObject = vmScene.createVmScene();

	        // Set the scene to the new window
	        vmStage.setScene(vmSceneObject);

	        // Set position of the new window, relative to the primary window
	        vmStage.setX(primaryStage.getX() + 200);
	        vmStage.setY(primaryStage.getY() + 100);

	        // Show the VM window
	        vmStage.show();

	        // Close the login window (optional)
	        ((Stage) loginLayout.getScene().getWindow()).close();
	    	}else {
	            System.out.println("Primary stage is null. Cannot open VM window.");
	        }
	    	
	    }

	    private void showAlert(String message, String string) {
	        Alert alert = new Alert(AlertType.WARNING);
	        alert.setTitle("Warning");
	        alert.setHeaderText(null);
	        alert.setContentText(message);
	        alert.showAndWait();
	    }
	    
	    public void setUserInfo(String[] userInfo) {
	        this.userInfo = userInfo;
	    }
	}

	
	
	
	
	
	
             
        
        
        
        


