/* Michaela Booker
 * CSC 135
 * Property Tax
 * Exam2_Booker_Michaela
 * This program calculates property tax 
 * uses a GUI
 */

import javafx.event.ActionEvent;
import javafx.geometry.HPos;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;

public class TaxPane extends GridPane{
    private Label result;
    private TextField property;
    
    public TaxPane(){
    
         Font font = new Font(18);
        
        Label inputLabel = new Label("Actual Property Value:");
        inputLabel.setFont(font);
        GridPane.setHalignment(inputLabel, HPos.RIGHT); 
        
        Label outputLabel = new Label("Property Tax:");
        outputLabel.setFont(font);
        GridPane.setHalignment(outputLabel, HPos.RIGHT);
        
        result = new Label("---");
        result.setFont(font);
        GridPane.setHalignment(result, HPos.CENTER);
        
        property = new TextField();
        property.setFont(font);
        property.setPrefWidth(50);
        property.setAlignment(Pos.CENTER);
        property.setOnAction(this::processReturn);
        
        setAlignment(Pos.CENTER);
        setHgap(20);
        setVgap(10);
        setStyle("-fx-background-color: pink");
        
        add(inputLabel, 0, 0);
        add(property, 1, 0);
        add(outputLabel, 0, 1);
        add(result, 1, 1);
}
    
    public void processReturn(ActionEvent event)
    {
        int prop = Integer.parseInt(property.getText());
        double propTax = (prop *0.0064);
        result.setText(propTax + "");
    }
}
