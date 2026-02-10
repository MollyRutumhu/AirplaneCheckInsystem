
package flightreservationsfisa;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.logging.Level;
import java.util.logging.Logger;

class Communicator {

    void sendToServer(String passengerName, String seatName) {
        Socket socket;
        try {
            socket = new Socket("localhost",1742);
            DataOutputStream toServer = new DataOutputStream(socket.getOutputStream()); //sending to Server
            DataInputStream fromServer = new DataInputStream(socket.getInputStream());  //recieving from Server
            
            toServer.writeUTF("Reservations");
            toServer.writeUTF(passengerName);
            toServer.writeUTF(seatName);
            
        } catch (IOException ex) {
            Logger.getLogger(FlightReservationsFISA.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    
}
