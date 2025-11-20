/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poepart3;

import javax.swing.JOptionPane;

/**
 *
 * @author RC_Student_Lab
 */
public class logins {
     public String name;
    public String lastname;
    public String username;
    public String password;
    public String phone;
    public String fname;
    public String lname;
    boolean allValid = true;
    
    public String register () {
        
    this.fname = JOptionPane.showInputDialog(null, "Please enter your first name");
     
    this.lname = JOptionPane.showInputDialog(null, "Please enter your last name");
    
    do {
    this.username = JOptionPane.showInputDialog(null,"Please create your username with a requirement of 5 characters in length and a underscore", "Information input", JOptionPane.INFORMATION_MESSAGE);
        if(!checkuserName(username)){
         JOptionPane.showMessageDialog(null, "Username is not correctly formatted, please ensure that your username contains an underscore and is no longer than five charactes in length"," Error ", JOptionPane.ERROR_MESSAGE);
          allValid = false;
        }else{
            JOptionPane.showMessageDialog(null, "Username successfully captured","Successful ", JOptionPane.INFORMATION_MESSAGE);
        }
    }while (!checkuserName(username));
    
    do{
    this.password = JOptionPane.showInputDialog(null, "Please create your password with a requirement of 8 charcters in length with special characters, captal letters, numbers", "Information input", JOptionPane.INFORMATION_MESSAGE);
        if(!checkpasswordComplexity(password)){
            JOptionPane.showMessageDialog(null,  "Password is not correctly formatted, please ensure that you password containes at least eight characters, a capital letter, a number and a speacial character","Fault", JOptionPane.ERROR_MESSAGE);
            allValid = false;
        }else{
            JOptionPane.showMessageDialog(null,"Password is successfully captured"," Correct ", JOptionPane.INFORMATION_MESSAGE);
        }
    }while (!checkpasswordComplexity(password));
    
    do{
    this.phone = JOptionPane.showInputDialog(null, "Please enter your cell phone number with the South African international code +27" , "Information input", JOptionPane.INFORMATION_MESSAGE);
        if(!checkcellPhoneNumber(phone)){
            JOptionPane.showMessageDialog(null, "Phone number is incorrectly formatted or does not contain international code","Incorrect", JOptionPane.ERROR_MESSAGE);        
            allValid = false;
        }else{
            JOptionPane.showMessageDialog(null, "Cell phone number is successfully added"," Approved ", JOptionPane.INFORMATION_MESSAGE);
        }
    }while (!checkcellPhoneNumber(phone));
        
        JOptionPane.showMessageDialog(null, "You have successfully Registered", "Registered", JOptionPane.INFORMATION_MESSAGE);
        return "Succesfull";
        
        
    }
    
    public String login (String username, String password, String phone) {
        
    this.fname = JOptionPane.showInputDialog(null, "Please enter your first name you have registered with");
     
    this.lname = JOptionPane.showInputDialog(null, "Please enter your last name you have registered with");
    
    do{
    this.username = JOptionPane.showInputDialog(null,"Please enter your username " + "\n"
            + "-Please ensure you have complied with requirement of 5 characters in length  " +"\n"
            + "-Please ensure that you have an underscore", "Information input", JOptionPane.INFORMATION_MESSAGE);
        if(!checkuserName(this.username)){
         JOptionPane.showMessageDialog(null, "Username is not correctly formatted, " + "\n"
                 + "-Please ensure that your username contains an underscore " + "\n"
                 + "-Please ensure that your username is no longer than five charactes in length", "Failure", JOptionPane.ERROR_MESSAGE);
          allValid = false;
        }else{
            JOptionPane.showMessageDialog(null, "Username successfully captured","Verified", JOptionPane.INFORMATION_MESSAGE);
        }
    }while (!checkuserName(this.username));
    
    do{
    this.password = JOptionPane.showInputDialog(null, "Please enter your password with a requirement of 8 charcters in length with special characters, captal letters, numbers", "Information input", JOptionPane.INFORMATION_MESSAGE);
        if(!checkpasswordComplexity(this.password)){
            JOptionPane.showMessageDialog(null,"Password is not correctly formatted, " + "\n"
                    + "-Please ensure that you password containes at least eight characters, " + "\n"
                    + "-Please ensure that you have a capital letter, " + "\n"
                    + "-Plese ensure your password a number " + "\n"
                    + "-Plese ensure your passworda speacial character" , " Defect ", JOptionPane.ERROR_MESSAGE);
            allValid = false;
        }else{
            JOptionPane.showMessageDialog(null,"Password is successfully captured","Accepted", JOptionPane.INFORMATION_MESSAGE);
        }
    }while (!checkpasswordComplexity(this.password));
    
    do{
    this.phone = JOptionPane.showInputDialog(null, "Please enter your cell phone number with the South African international code +27", "Information input", JOptionPane.INFORMATION_MESSAGE);
        if(!checkcellPhoneNumber(this.phone)){
            JOptionPane.showMessageDialog(null, "Phone number is incorrectly formatted or " + "\n"
                    + "-Please ensure that the phone number entered does contain international code of +27" + "\n"
                    + "-Please ensure that you enter 9(nine) digits after entering the international code" ,
                     " Malfuction ", JOptionPane.ERROR_MESSAGE);        
            allValid = false;
        }else{
            JOptionPane.showMessageDialog(null, "Cell phone number is successfully added","Confirmed", JOptionPane.INFORMATION_MESSAGE);
        }
    }while (!checkcellPhoneNumber(this.phone));
     
        
        JOptionPane.showMessageDialog(null,"Login successful");
        JOptionPane.showMessageDialog(null,"Welcome"+ " " + this.fname + " " + this.lname + " "+"It is great to see you");
        JOptionPane.showMessageDialog(null,"Username: " + this.username + "\n" + "Password: " + this.password + "\n"
                + "Cell Phone Number: " + this.phone);
        JOptionPane.showMessageDialog(null,"You will be redirected to the messages section thank you for login in :) ");

        
        return "Time to login";
    }
   
    public boolean checkuserName(String userName){
        return (username.matches("^(?=.*[a-z])(?=.*[0-9])(?=.*[_]).{5}$"));  
    }
    public boolean checkpasswordComplexity(String Password) { 
       return (password.matches("^(?=.*[a-z])(?=.*[0-9])(?=.*[A-Z])(?=.*[@!#$%&_-]).{8,}$"));    
    }
    public boolean checkcellPhoneNumber(String number) {
        return (phone.matches("^\\+27(?=.*[6-8])(?=.*[0-9]).{9}$"));
    }     
    
    
}
