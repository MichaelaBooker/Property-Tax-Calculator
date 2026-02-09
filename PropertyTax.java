/* Michaela Booker
 * CSC 135
 * Property Tax
 * Exam2_Booker_Michaela
 * This program calculates property tax 
 * uses a GUI
 */

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
public class PropertyTax extends Application{

     public void start(Stage primaryStage)
    {
        Scene scene = new Scene(new TaxPane(), 300, 150);
        
        primaryStage.setTitle("Property Tax Calculaor");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    public static void main(String[] args) {
        launch(args);
    }
    
}
