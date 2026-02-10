package checkinfisa;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.TextArea;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class OwnCode extends Application {

    private TextArea seatDisplay;

    @Override
    public void start(Stage stage) {
        seatDisplay = new TextArea();
        seatDisplay.setEditable(false);
        seatDisplay.setWrapText(true);

        GridPane layout = new GridPane();
        layout.add(seatDisplay, 0, 0);

        Scene scene = new Scene(layout, 700, 300);
        stage.setTitle("CheckIn");
        stage.setScene(scene);
        stage.show();

        // Start network I/O in background
        new Thread(this::connectToServer, "CheckIn-Connector").start();
    }

    private void connectToServer() {
        Socket socket ;
        try {
             socket = new Socket("localhost", 1742);
             DataOutputStream toServer = new DataOutputStream(socket.getOutputStream());
             DataInputStream fromServer = new DataInputStream(socket.getInputStream()); 

             toServer.writeUTF("CheckIn");
            
             String passengerSeatOutput = fromServer.readUTF();
             
             System.out.println(passengerSeatOutput);

            // Update UI on JavaFX Application Thread
            Platform.runLater(() -> seatDisplay.setText(passengerSeatOutput));

        } catch (IOException ex) {
            Logger.getLogger(OwnCode.class.getName()).log(Level.SEVERE, null, ex);
            
        }
    }
    }

