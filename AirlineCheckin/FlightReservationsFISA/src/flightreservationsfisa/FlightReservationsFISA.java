
package flightreservationsfisa;

import java.awt.Button;
import java.awt.TextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JFrame;

public class FlightReservationsFISA extends JFrame implements ActionListener, KeyListener{
    
    JFrame frame_1 = new JFrame();
    JFrame frame_2 = new JFrame();
    
    Button btnA1 = new Button("A1");
    Button btnA2 = new Button("A2");
    Button btnA3 = new Button("A3");
    Button btnA4 = new Button("A4");
    Button btnB1 = new Button("B1");
    Button btnB2 = new Button("B2");
    Button btnB3 = new Button("B3");
    Button btnB4 = new Button("B4");
    
    
    TextField passengerField = new TextField();
    Communicator communicator = new Communicator();
    String passengerName;
    String seatName;
    
    
    public FlightReservationsFISA() {
        
        frame_1.setVisible(true);
        frame_1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame_1.setSize(400, 300);
        frame_1.setLocation(100,100);
        frame_1.setTitle("Airplane");
        
        frame_1.add(btnA1);
        frame_1.add(btnA2);
        frame_1.add(btnA3);
        frame_1.add(btnA4);
        frame_1.add(btnB1);
        frame_1.add(btnB2);
        frame_1.add(btnB3);
        frame_1.add(btnB4);
        frame_1.setLayout(null);
        
        btnA1.setBounds(100,40,100,40);
        btnA1.addActionListener(this);
        
        
        btnA2.setBounds(100,80,100,40);
        btnA2.addActionListener(this);
        
        btnA3.setBounds(100,120,100,40);
        btnA3.addActionListener(this);
        
        btnA4.setBounds(100,160,100,40);
        btnA4.addActionListener(this);
        
        btnB1.setBounds(200,40,100,40);
        btnB1.addActionListener(this);
        
        btnB2.setBounds(200,80,100,40);
        btnB2.addActionListener(this);
        
        btnB3.setBounds(200,120,100,40);
        btnB3.addActionListener(this);
        
        btnB4.setBounds(200,160,100,40);
        btnB4.addActionListener(this);
        
        frame_2.setVisible(false);
        frame_2.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame_2.setSize(700, 100);
        frame_2.setLocation(1000,100);
        frame_2.setTitle("Passenger");
        frame_2.add(passengerField);
        frame_2.setLayout(null);
        passengerField.setBounds(50, 0, 600, 50);
        
        passengerField.addKeyListener(this);
       
        
    }

    
    public static void main(String[] args) {
      FlightReservationsFISA myThis = new FlightReservationsFISA();
    }

    @Override
    public void actionPerformed(ActionEvent event) {
        if (event.getSource() == btnA1) {
            frame_1.setVisible(false);
            frame_2.setVisible(true);
            btnA1.setVisible(false);
            seatName = "A1";
        }
        if (event.getSource() == btnA2) {
            frame_1.setVisible(false);
            frame_2.setVisible(true);
            btnA2.setVisible(false);
            seatName = "A2";
        }
        if (event.getSource() == btnA3) {
            frame_1.setVisible(false);
            frame_2.setVisible(true);
            btnA3.setVisible(false);
            seatName = "A3";
        }
        if (event.getSource() == btnA4) {
            frame_1.setVisible(false);
            frame_2.setVisible(true);
            btnA4.setVisible(false);
            seatName = "A4";
        }
        if (event.getSource() == btnB1) {
            frame_1.setVisible(false);
            frame_2.setVisible(true);
            btnB1.setVisible(false);
            seatName = "B1";
        }
        if (event.getSource() == btnB2) {
            frame_1.setVisible(false);
            frame_2.setVisible(true);
            btnB2.setVisible(false);
            seatName = "B2";
        }
        if (event.getSource() == btnB3) {
            frame_1.setVisible(false);
            frame_2.setVisible(true);
            btnB3.setVisible(false);
            seatName = "B3";
        }
        if (event.getSource() == btnB4) {
            frame_1.setVisible(false);
            frame_2.setVisible(true);
            btnB4.setVisible(false);
            seatName = "B4";
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
        
    }

    @Override
    public void keyPressed(KeyEvent e) {
    if (e.getKeyCode() == KeyEvent.VK_ENTER) {
        passengerName = passengerField.getText();
        System.out.println("Passenger name entered: " + passengerName);
        System.out.println("Seat Allocated: " + seatName);
        // Optional: hide frame_2 or send data to server here
        passengerField.setText(""); // clear input after enter
        frame_1.setVisible(true);
        frame_2.setVisible(false);
        
        communicator.sendToServer(passengerName, seatName);
    }
}

    @Override
    public void keyReleased(KeyEvent e) {
        
    }

    
    
}
