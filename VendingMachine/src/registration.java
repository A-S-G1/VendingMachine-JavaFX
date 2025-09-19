
import javafx.geometry.Pos;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Labeled;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

public class registration extends Scene {
	
	private String[] userInfo; // Array to store user information
	
	private login loginScene; // Reference to the login class
	private Labeled passwordTextField;
	private Labeled firstnameTextField;

	public void setLoginScene(login loginScene) {
        this.loginScene = loginScene;
    }
	
	
	
	public registration () {
		super(new VBox(10),900,670);		
		userInfo = new String[4]; // Assuming we have four pieces of user information
	}
		
		public Scene createRegistrationScene () {
			VBox RegistrationLayout = new VBox();
	        RegistrationLayout.setAlignment(Pos.CENTER);
			
	        Text firstnameLable = new Text("First Name");
	        TextField firstnameTextField = new TextField(); // Initialize the first name TextField
	        firstnameTextField.setPromptText("Enter your First Name"); // Set a prompt text
		
	        Text lastnameLable = new Text("Last Name");
	        TextField lastnameTextField = new TextField(); // Initialize the last name TextField
	        lastnameTextField.setPromptText("Enter your Last Name"); // Set a prompt text
		
	        Text passwordLable = new Text("Password");
	        TextField passwordTextField = new TextField(); // Initialize the password TextField
	        passwordTextField.setPromptText("Password"); // Set a prompt text
          
	        Text phoneNumberText = new Text("Phone Number:");
	        TextField phoneNumberField = new TextField();
	        phoneNumberField.setPromptText("0873977205"); // Set a prompt text
        
	        Text ComboBoxText = new Text("Pick Date of your birth:");
	        ComboBox<String> list1 = new ComboBox<>();
	        list1.getItems().addAll("1", "2", "3", "4", "5", "6", "7", "8",
	        		"9", "10", "11", "12", "13", "14", "15", "16", "17",
	        		"18", "19", "20", "21", "22", "23", "24", "25", "26", "27",
	        		"28", "29", "30", "31");
	        list1.setValue("1"); //default value set to 1
	        list1.setPromptText("Date");
	        list1.setEditable(true);
	        list1.setVisibleRowCount(10); //Display 10 at a time
		
	        ComboBox<String> list2 = new ComboBox<>();
	        list2.getItems().addAll("January", "February", "March", "April", "May", "June", "July", "August",
	        		"September", "October", "November", "December");
	        list2.setValue("January"); //default value set to January
	        list2.setPromptText("Month");
	        list2.setEditable(true);
	        list2.setVisibleRowCount(5); //Display 5 at a time
		
			ComboBox<String> list3 = new ComboBox<>();
			list3.getItems().addAll("2005", "2004", "2003", "2002", "2001", "2000", "1999", "1998",
					"1997", "1996", "1995", "1994", "1993", "1992", "1991", "1990", "1989", "1988", "1987", "1986");
			list3.setValue("2004"); //default value set to 2004
			list3.setPromptText("Year");
			list3.setEditable(true);
			list3.setVisibleRowCount(5); //Display 5 at a time
		
		
			Text genderText = new Text("Gender:");
			RadioButton maleButton = new RadioButton("Male");
	        maleButton.setUserData("Male");
	
	        RadioButton femailButton = new RadioButton("Female");
	        femailButton.setUserData("Female");
	        
	        Text emailLable = new Text("Email");
	        TextField emailTextField = new TextField(); // Initialize the email TextField
	        emailTextField.setPromptText("Enter your Email"); // Set a prompt text
	        
	        Text citylLable = new Text("City");
	        TextField cityTextField = new TextField(); // Initialize the city TextField
	        cityTextField.setPromptText("Enter City of your living"); // Set a prompt text
	        
	        Text streetLable = new Text("Street");
	        TextField streetTextField = new TextField(); // Initialize the street TextField
	        streetTextField.setPromptText("Enter Street of your living"); // Set a prompt text
	        
	        Text postLable = new Text("Post Code");
	        TextField postTextField = new TextField(); // Initialize the post code TextField
	        postTextField.setPromptText("Enter your Post Code"); // Set a prompt text
	        
	        Text CountryLable = new Text("Country");
	        CheckBox box1 = new CheckBox("Irland");
			CheckBox box2 = new CheckBox("Ukraine");
			CheckBox box3 = new CheckBox("Spaine");
			
			Text CountyLable = new Text("County");
	        CheckBox box4 = new CheckBox("Cork");
			CheckBox box5 = new CheckBox("Limerick");
			CheckBox box6 = new CheckBox("Mayo");
	        
			Button submitButton = new Button("Submit");
			submitButton.setOnAction(e -> {
				// Validate email
	            String email = emailTextField.getText();
	            if (!isValidEmail(email)) {
	                showAlert("Invalid email address. Please enter a valid email.");
	                return;
	            }

	            // Store user information in the array
	            userInfo[0] = "First Name: " + firstnameTextField.getText();
	            userInfo[3] = "Password: " + passwordTextField.getText();

	            // Open the credit card input window
	            creditCardInput.display(userInfo[0]); // Passing the user's first name to the credit card window
	            // Pass user information to the login class
	            loginScene.setUserInfo(userInfo);
	        });
	      	                            
	        GridPane grid = new GridPane();
	        grid.setAlignment(Pos.BOTTOM_CENTER);
	        grid.setHgap(20);
	        grid.setVgap(20);
	        grid.setPadding(new Insets(10));
	
	        // Load the background image
	        Image backgroundImage = new Image("file:C:/Users/Anton/Desktop/GUI/image/wall.jpg");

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
	
	        grid.add(firstnameLable, 0, 0);
	        grid.add(firstnameTextField, 1, 0);
	        grid.add(lastnameLable, 0, 1);
	        grid.add(lastnameTextField, 1, 1);
	        
	        grid.add(passwordLable, 0, 2);
	        grid.add(passwordTextField, 1, 2);
	        grid.add(phoneNumberText, 0, 3);
	        grid.add(phoneNumberField, 1, 3);
	        
	        grid.add(ComboBoxText, 0, 4);
	        grid.add(list1, 1, 4);
	        grid.add(list2, 1, 5);
	        grid.add(list3, 1, 6);
	        
	        grid.add(genderText, 0, 7);
	        grid.add(maleButton, 1, 7);
	        grid.add(femailButton, 2, 7);
	        
	        grid.add(emailLable, 0, 8);
	        grid.add(emailTextField, 1, 8);
        
	        grid.add(citylLable, 0, 9);
	        grid.add(cityTextField, 1, 9);
	        
	        grid.add(streetLable, 0, 10);
	        grid.add(streetTextField, 1, 10);
	        
	        grid.add(postLable, 0, 11);
	        grid.add(postTextField, 1, 11);
	        
	        grid.add(CountryLable, 0, 12);
	        grid.add(box1, 1, 12);
	        grid.add(box2, 2, 12);
	        grid.add(box3, 3, 12);
	
	        grid.add(CountyLable, 0, 13);
	        grid.add(box4, 1, 13);
	        grid.add(box5, 2, 13);
	        grid.add(box6, 3, 13);
	        
	        grid.add(submitButton, 5, 14);	      
	        
	        RegistrationLayout.getChildren().addAll(grid, submitButton );
	        return new Scene(RegistrationLayout, 900, 670);
	    }
		
		private boolean isValidEmail(String email) {
	        // Regular expression for a simple email validation
	        String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
	        Pattern pattern = Pattern.compile(emailRegex);
	        Matcher matcher = pattern.matcher(email);
	        return matcher.matches();
		}
	    
		public void registerUser() {
	        // Store user information in the array
	        userInfo[0] = "First Name: " + firstnameTextField.getText();
	        userInfo[3] = "Password: " + passwordTextField.getText();

	        // Trigger the login process by calling the login class method
	        loginScene.handleLogin(userInfo[0], userInfo[3]);
	    }
		private void showAlert(String message) {
	        Alert alert = new Alert(Alert.AlertType.INFORMATION);
	        alert.setTitle("Registration Status");
	        alert.setHeaderText(null);
	        alert.setContentText(message);

	        alert.showAndWait();
	    }
	        
	}
	
    
    
        

