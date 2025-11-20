/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package poepart3;

import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

/**
 *
 * @author RC_Student_Lab
 */
public class POEPART3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         logins verify = new logins();
        messages send = new messages ();
        JPanel panel = new JPanel ();
        panel.setLayout(new FlowLayout());


        JFrame frame = new JFrame ("Login and Registration system");
        
        JButton registrationButton = new JButton ("Register");
        JButton loginButton = new JButton ("Login");
        JButton exitButton = new JButton ("Exit");

       
        
        registrationButton.addActionListener(e -> {
            frame.dispose();
        String info = verify.register();
        });
        
        loginButton.addActionListener (e->{
            frame.dispose();
        String log = verify.login(verify.username, verify.password, verify.phone);
        String bot = send.message();
        String msg = send.sendmessage();
        String mssg = send.storeMessage();
        String msgg = send.disregardMessage();
        String msgs = send.printmessages();
        });
        
        exitButton.addActionListener(e -> {
            frame.dispose();
        System.exit(0);
        });
        
        panel.add(registrationButton);
        panel.add(loginButton);
        panel.add(exitButton);
 
        frame.add(panel);
        frame.setSize(400, 150);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
       

    }
    }
    

