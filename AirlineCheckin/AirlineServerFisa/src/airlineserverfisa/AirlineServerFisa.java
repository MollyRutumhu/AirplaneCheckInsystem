
package airlineserverfisa;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.logging.Level;
import java.util.logging.Logger;

public class AirlineServerFisa {

    public static void main(String[] args) {
        String identifier;
        String[][] passengerOnSeat = new String[4][2];
        String passengerName, seatName;
        String passengerSeatOutput = "";
        try {
            
            ServerSocket serverSocket = new ServerSocket(1742);
            while(true){
                
            Socket socket = serverSocket.accept();
            
            DataOutputStream toClient = new DataOutputStream(socket.getOutputStream()); //sending to client
            DataInputStream fromClient = new DataInputStream(socket.getInputStream());  //recieving from client
            
            identifier = fromClient.readUTF();
            
            if (identifier.equalsIgnoreCase("Reservations")) {
                
                System.out.println("reservations code");
                passengerName = fromClient.readUTF();
                seatName = fromClient.readUTF();
                
                if (seatName.equalsIgnoreCase("A1")) {
                    passengerOnSeat[0][0] = passengerName;
                    passengerSeatOutput = printArray(passengerOnSeat);
                    
                }
                if (seatName.equalsIgnoreCase("A2")) {
                    passengerOnSeat[1][0] = passengerName;
                    passengerSeatOutput = printArray(passengerOnSeat);
                }
                if (seatName.equalsIgnoreCase("A3")) {
                    passengerOnSeat[2][0] = passengerName;
                    passengerSeatOutput = printArray(passengerOnSeat);
                }
                if (seatName.equalsIgnoreCase("A4")) {
                    passengerOnSeat[3][0] = passengerName;
                    passengerSeatOutput = printArray(passengerOnSeat);
                }
                if (seatName.equalsIgnoreCase("B1")) {
                    passengerOnSeat[0][1] = passengerName;
                    passengerSeatOutput = printArray(passengerOnSeat);
                }
                if (seatName.equalsIgnoreCase("B2")) {
                    passengerOnSeat[1][1] = passengerName;
                    passengerSeatOutput = printArray(passengerOnSeat);
                }
                if (seatName.equalsIgnoreCase("B3")) {
                    passengerOnSeat[2][1] = passengerName;
                    passengerSeatOutput = printArray(passengerOnSeat);
                }
                if (seatName.equalsIgnoreCase("B4")) {
                    passengerOnSeat[3][1] = passengerName;
                    passengerSeatOutput = printArray(passengerOnSeat);
                }
                
                
            }else if (identifier.equalsIgnoreCase("CheckIn")){
                
                System.out.println("Check In code");    
                toClient.writeUTF(passengerSeatOutput);
                
                
                
            }
                
            fromClient.close();
            socket.close();
            }
        } catch (IOException ex) {
            Logger.getLogger(AirlineServerFisa.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private static String printArray(String[][] passengerOnSeat) {
        String output = "";
        for (int i = 0; i < passengerOnSeat.length; i++) {
            for (int j = 0; j < passengerOnSeat[i].length; j++) {
                System.out.println("Passenger position = " + passengerOnSeat[i][j]);
                //passengerSeatOutput[0] = passengerSeatOutput[0].concat(passengerOnSeat[i][j] + "\n" );
                output = output.concat(passengerOnSeat[i][j] + "\n");
            }
 
        }
        
        return output;
    }

 
    
   
    
}
