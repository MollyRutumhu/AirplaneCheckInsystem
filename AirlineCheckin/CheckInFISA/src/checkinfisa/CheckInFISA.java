
package checkinfisa;


import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.application.Application;
import static javafx.application.Application.launch;
import javafx.scene.Scene;
import javafx.scene.control.TextArea;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class CheckInFISA {
    
    
    public static void main(String[] args) {
       
        OwnCode ownCode = new OwnCode();
        //ownCode.myMainMethod();
        Application.launch(OwnCode.class, args);
        
    }

    
    
}
