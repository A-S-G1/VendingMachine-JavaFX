import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class creditCardInput {

    public static void display(String userName) {
        Stage window = new Stage();
        window.setTitle("Credit Card Details");

        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 20, 20, 20));

        Label cardNumberLabel = new Label("Card Number:");
        TextField cardNumberTextField = new TextField();

        Label cardHolderLabel = new Label("Card Holder Name:");
        TextField cardHolderTextField = new TextField();

        Label expiryDateLabel = new Label("Expiry Date:");
        TextField expiryDateTextField = new TextField();

        Label securityCodeLabel = new Label("Security Code:");
        TextField securityCodeTextField = new TextField();

        Button submitButton = new Button("Submit");
        submitButton.setOnAction(e -> {
            // Validate credit card number using the Luhn algorithm
            if (CreditCardValidator.isValidCreditCard(cardNumberTextField.getText())) {
                // You can handle the credit card details here
                System.out.println("Card Number: " + cardNumberTextField.getText());
                System.out.println("Card Holder: " + cardHolderTextField.getText());
                System.out.println("Expiry Date: " + expiryDateTextField.getText());
                System.out.println("Security Code: " + securityCodeTextField.getText());

                // Close the credit card input window
                window.close();
            } else {
                System.out.println("Invalid credit card number. Please enter a valid card number.");
            }
        });

        VBox layout = new VBox(20);
        layout.getChildren().addAll(
                cardNumberLabel, cardNumberTextField,
                cardHolderLabel, cardHolderTextField,
                expiryDateLabel, expiryDateTextField,
                securityCodeLabel, securityCodeTextField,
                submitButton
        );
        layout.setAlignment(Pos.CENTER);

        Scene scene = new Scene(layout, 400, 300);
        window.setScene(scene);
        window.show();
    }

    public static class CreditCardValidator {

        public static boolean isValidCreditCard(String cardNumber) {
            // Remove any spaces or non-digit characters
            String cleanedCardNumber = cardNumber.replaceAll("\\D", "");

            // Check if the card number is a valid length
            if (cleanedCardNumber.length() < 13 || cleanedCardNumber.length() > 19) {
                return false;
            }

            int sum = 0;
            boolean alternate = false;

            // Iterate over the digits in reverse order
            for (int i = cleanedCardNumber.length() - 1; i >= 0; i--) {
                int digit = Character.getNumericValue(cleanedCardNumber.charAt(i));

                if (alternate) {
                    digit *= 2;

                    if (digit > 9) {
                        digit = digit - 9;
                    }
                }

                sum += digit;
                alternate = !alternate;
            }

            // The card number is valid if the sum is a multiple of 10
            return sum % 10 == 0;
        }
    }
}
