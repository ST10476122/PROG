/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poepart3;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

/**
 *
 * @author RC_Student_Lab
 */
public class messages {
    public String username;
    public String password;
    public String registeredNumber;
    public String recipientNumber;
    boolean allValid = true;
    
        ArrayList <String> disregardMessage = new ArrayList <String>();
        ArrayList <String> storeMessage = new ArrayList <String>();
        ArrayList <String> sendMessage = new ArrayList <String>();
        ArrayList <String> hashID = new ArrayList <String>();
        ArrayList <String> recipientPhone = new ArrayList <String>();
        ArrayList <String> uniqueID = new ArrayList <String>();
        Random random = new Random();
        
    public boolean checkuserName(String userName){
        return (username.matches("^(?=.*[a-z])(?=.*[0-9])(?=.*[_]).{5}$"));  
    }
    public boolean checkpasswordComplexity(String Password) { 
       return (password.matches("^(?=.*[a-z])(?=.*[0-9])(?=.*[A-Z])(?=.*[@!#$%&_-]).{8,}$"));    
    }
    public boolean checkcellPhoneNumber(String number) {
        return (recipientNumber.matches("^\\+27(?=.*[6-8])(?=.*[0-9]).{9}$"));
    } 
 
    public String message () {
        
        JOptionPane.showMessageDialog(null,"This is the Messages section", "Messages", JOptionPane.INFORMATION_MESSAGE);
        
        do {
        this.username = JOptionPane.showInputDialog(null, "Please enter your username you are registered with " + "\n"
             + "-Please ensure you have complied with requirement of 5 characters in length " +"\n" 
             + "-Please ensure that you have an underscore", "Entering", JOptionPane.INFORMATION_MESSAGE);
        if(!checkuserName(this.username)){
            JOptionPane.showMessageDialog(null, "Username is not correctly formatted" + "\n" 
                + "-Please ensure that your username contains an underscore " + "\n" 
                + "-Please ensure that your username is no longer than five charactes in length", "Failure", JOptionPane.ERROR_MESSAGE); 
            
        }else{ 
            JOptionPane.showMessageDialog(null, "Username successfully verified","Verified", JOptionPane.INFORMATION_MESSAGE);
        }
    }while (!checkuserName(this.username));
        

        do { 
        this.password = JOptionPane.showInputDialog(null,"Please enter your password which you have registered with", "Requested", JOptionPane.INFORMATION_MESSAGE);
        if(!checkpasswordComplexity(this.password)){
            JOptionPane.showMessageDialog(null, "Password is not correctly formatted " + "\n"
                    + "-Please ensure that you password containes at least eight characters, " + "\n"
                    + "-Please ensure that you have a capital letter, " + "\n"
                    + "-Plese ensure your password a number " + "\n"
                    + "-Plese ensure your passworda speacial character" , " Defect ", JOptionPane.ERROR_MESSAGE);
        }else{
            JOptionPane.showMessageDialog(null,"Password is successfully approved","Accepted", JOptionPane.INFORMATION_MESSAGE);
        }
    }while (!checkpasswordComplexity(this.password));
        
        if(!checkuserName(username) && !checkpasswordComplexity(password)){
            JOptionPane.showMessageDialog(null,"You need to be registered if you want to send any messages", "Vaildate", JOptionPane.PLAIN_MESSAGE);
            return "Welcome";
        }    
        
        if (username.equals(username) && password.equals(password)) {
            JOptionPane.showMessageDialog(null, "Welcome to the QuickChatBot", "Message", JOptionPane.PLAIN_MESSAGE);
        }else {
            JOptionPane.showMessageDialog(null, "You have entered incorrect credintials", "Defected", JOptionPane.ERROR_MESSAGE);
        }
    while(true) { 
        String[] options = {"Send Messages", "Message Management", "Exit"};
        int choices =JOptionPane.showOptionDialog(null, "Welcome to chatbot", "Introduction", JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, options, options[2]);
        
        switch (choices){
            case 0 -> sendmessage();
            case 1 -> Messagemanagement();
            case 2 -> System.exit(0);
        }
        return "Welcome";
      }
    }
    public String sendmessage() { // start of method
        
        do{
            this.recipientNumber = JOptionPane.showInputDialog(null, "Enter recipient number beginning with the international code of +27", "Recipient Number", JOptionPane.PLAIN_MESSAGE);
            if(!checkcellPhoneNumber(this.recipientNumber)) {
                JOptionPane.showMessageDialog(null, "Invaild recipient number", "Denied", JOptionPane.ERROR_MESSAGE);
                allValid = false;
            }else {
                JOptionPane.showMessageDialog(null, "Recipient Number has been captured", "Captured",JOptionPane.INFORMATION_MESSAGE);
            }
        } while (!checkcellPhoneNumber(this.recipientNumber));
        
        String messageNumber = JOptionPane.showInputDialog(null, "How many messages would you want to send", "Proceed", JOptionPane.QUESTION_MESSAGE);
        if(messageNumber == null){
            return "Messages";
        }
        
        try{
            int numMessages = Integer.parseInt(messageNumber);
            for(int i = 0; i < numMessages; i++){
               String message = JOptionPane.showInputDialog(null, String.format("Enter your message and no longer than 250 words (%d of %d): " ,i + 1, numMessages)); 
               if (message == null){
                   return " Nice ";
               }
    
            String id = checkMessageId();
            
            String[] options = {"Send", "Store", "Disregard", "Recently Sent Messages"};
            int action = JOptionPane.showOptionDialog(null, "What would your preference be for the next action ", "Message actions", JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null,options, options[2]);
            
            
            switch(action){
                case 0 ->{
                    if (message.length() <= 250 ){
                        JOptionPane.showMessageDialog(null, "Message Approved", "Approved",JOptionPane.INFORMATION_MESSAGE);
                    }else {
                        JOptionPane.showMessageDialog(null, "Sorry your message can not be sent as the message is over 250 characters.", "Rejection", JOptionPane.ERROR_MESSAGE);
                    }
                    sendMessage.add(message);
                    uniqueID.add(id);
                    int number = sendMessage.size();
                    String hash = createMessageHash(id, number, message);
                    hashID.add(hash);
                    recipientPhone.add(this.recipientNumber);
                    JOptionPane.showMessageDialog(null, "Sucessfully sent Message \n Message ID :" + id + "\n Hash ID" + hash + message.toUpperCase());
                    JOptionPane.showMessageDialog(null, printmessages());
                    JOptionPane.showMessageDialog(null, returnTotalMessages());
                    break;
                }
                
                case 1 ->{
                    String storedId = checkMessageId();
                    uniqueID.add(storedId);
  
                    int number = sendMessage.size() + 1;  
                    String hash = createMessageHash(storedId, number, message);
                    hashID.add(hash);

                    sendMessage.add(message);
                    recipientPhone.add(this.recipientNumber);

                    String fullMessageDetails =
                    "Message ID: " + uniqueID +
                    "\nRecipient: " + recipientNumber +
                    "\nHash: " + hashID +
                    "\nContent: " + sendMessage;

                    storeMessage.add(fullMessageDetails);
                    JOptionPane.showMessageDialog(null, "Stored Successfully", "Stored", JOptionPane.INFORMATION_MESSAGE );
                    JOptionPane.showMessageDialog(null, printmessages());
                    JOptionPane.showMessageDialog(null, returnTotalMessages());
                    break;
                    
                }
                
                case 2 ->{
                    disregardMessage.clear();
                    JOptionPane.showMessageDialog(null,"Your message has been disregared", "Disregared Message", JOptionPane.INFORMATION_MESSAGE);
                    uniqueID.add(id);
                    break;
                }
                
                case 3 ->{
                    recentlysentMessages();
                    break;
                }
                
                default -> {
                    return "Nice";
                }
            }
        }
           
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(null, "Invalid number of messages. Please enter a whole number.", "Error", JOptionPane.ERROR_MESSAGE);
        JOptionPane.showMessageDialog(null, printmessages());
        JOptionPane.showMessageDialog(null, returnTotalMessages());
    }
        
        int nextAction = JOptionPane.showOptionDialog(
        null,
        "What would you like to do next?",
        "Next Action",
        JOptionPane.DEFAULT_OPTION,
        JOptionPane.QUESTION_MESSAGE,
        null,
        new String[]{"Send Another Message","Return to Main", "Exit"},
        "Send Another Message"
        );
        
        if(nextAction == 0){
            return sendmessage();
        }
        if (nextAction == 2) {
        System.exit(0);
        } 
        if (nextAction == 1){
            return message();
        }
            return "Done";
    }// end of method
     
    
    public String checkMessageId() {
        String id;
        
        do{
            int firstNum = 1 + random.nextInt(9);
            int remainingNum = random.nextInt(1_000_000_000);
            id = firstNum + String.format("%09d", remainingNum);
                    
        }while(uniqueID.contains(id));
        
        return id;  
    }
    
    public String storeMessage() {
        
        StringBuilder display = new StringBuilder();
        display.append("\n=== STORED MESSAGES LOG ===\n");
        display.append(String.format("Total Stored Messages: %d\n\n", storeMessage.size()));

        for (int i = 0; i < storeMessage.size(); i++) {
        String fullDetails = storeMessage.get(i);


        display.append("------------------------------\n");
        display.append(String.format("Message Index: %d\n", i + 1));
        display.append(String.format("Content: %s\n", fullDetails));
    }

    JOptionPane.showMessageDialog(null, display.toString(), "Stored Messages", JOptionPane.INFORMATION_MESSAGE);
        int nextAction = JOptionPane.showOptionDialog(null,"What would you like to do next?","Next Action",JOptionPane.DEFAULT_OPTION,JOptionPane.QUESTION_MESSAGE,
        null,
        new String[]{"Send Another Message","Return to Main", "Exit"},
        "Send Another Message"
        );
        if(nextAction == 0){
            return sendmessage();
        }
        if (nextAction == 2) {
        System.exit(0);
        } 
        if (nextAction == 1){
            return message();
        }
        return "Coming soon";
    }
    
    public String disregardMessage (){
      String[] option = {"Deleted Messages", "Disregarding Message"};
      int action = JOptionPane.showOptionDialog(null, "Message management", "Management",JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE,null, option, option[0]);
      
      switch (action) { 
          case 0 -> deletedMessages();
          case 1 -> disregardingMessage();
      }
      int nextAction = JOptionPane.showOptionDialog(
        null,
        "What would you like to do next?",
        "Next Action",
        JOptionPane.DEFAULT_OPTION,
        JOptionPane.QUESTION_MESSAGE,
        null,
        new String[]{"Return to Main", "Exit"},
        "Send Another Message"
        );
        if (nextAction == 1) {
        System.exit(0);
        } 
        if (nextAction == 0){
            return message();
        }        
        return " Disregarded ";
    }
    
    public String disregardingMessage(){
        System.exit(0);
        return " Disregarded ";
    }
    
    public int returnTotalMessages() {
        return sendMessage.size();
    }
    
    public String generateUniqueID() {
    String newID;
    
    do {
    long idValue = random.nextLong(9000000000L) + 1000000000L;
    newID = String.valueOf(idValue);
    } while (uniqueID.contains(newID));
        uniqueID.add(newID);
        return newID;
    }

    public String createMessageHash(String messageID, int messageNum, String msg) {
        String firstTwoId = messageID.length() >= 2 ? messageID.substring(0, 2) : messageID;
        return (firstTwoId + ":" + messageNum).toUpperCase();
}
    
    public String printmessages() {
    if (sendMessage.isEmpty()) {
        JOptionPane.showMessageDialog(null,
            "No Message was sent",
            "Empty",
            JOptionPane.ERROR_MESSAGE);
        return "Fail";
    }

    StringBuilder display = new StringBuilder("\n--- MESSAGES ---\n");

    int listSize = sendMessage.size();

    for (int i = 0; i < listSize; i++) {
        display.append("\n--- MESSAGE ").append(i + 1)
               .append(" of ").append(listSize).append(" ---\n");

        display.append("Hash ID: ")
               .append(hashID.size() > i ? hashID.get(i) : "[N/A - Missing]")
               .append("\n");

        display.append("Message ID: ")
               .append(uniqueID.size() > i ? uniqueID.get(i) : "[N/A - Missing]")
               .append("\n");

        display.append("Recipient: ")
               .append(recipientPhone.size() > i ? recipientPhone.get(i) : "[N/A - Missing Recipient]")
               .append("\n");

        display.append("Content: ").append(sendMessage.get(i)).append("\n");
    }

    // ⭐ YOU WERE MISSING THIS ⭐
    JOptionPane.showMessageDialog(null,
            display.toString(),
            "Sent Messages",
            JOptionPane.INFORMATION_MESSAGE);

    return "Great";
    }
    
    public String recentlysentMessages(){
    if (sendMessage.isEmpty()) {
        JOptionPane.showMessageDialog(null, "No messages have been sent recently.", "Empty", JOptionPane.INFORMATION_MESSAGE);
        return "Fail";
    }
    // Determine the index of the last sent message
    int lastIndex = sendMessage.size() - 1;

    StringBuilder display = new StringBuilder();
    display.append("\n=== RECENTLY SENT MESSAGE ===\n")
           .append(String.format("Sender: %s\n", this.username)); 
    String messageId = (uniqueID.size() > lastIndex) ? uniqueID.get(lastIndex) : "[N/A]";
    String messageHash = (hashID.size() > lastIndex) ? hashID.get(lastIndex) : "[N/A]";
    String recipient = (recipientPhone.size() > lastIndex) ? recipientPhone.get(lastIndex) : "[N/A]";
    String messageContent = sendMessage.get(lastIndex);

    display.append("\n------------------------------\n")
           .append(String.format("Message ID: %s\n", messageId))
           .append(String.format("Message Hash: %s\n", messageHash))
           .append(String.format("Recipient Number: %s\n", recipient))
           .append(String.format("Content: %s\n", messageContent));

    JOptionPane.showMessageDialog(
        null,display.toString(), "Recent Message Details", JOptionPane.INFORMATION_MESSAGE );
    JOptionPane.showMessageDialog(null, display.toString(), "Stored Messages", JOptionPane.INFORMATION_MESSAGE);
        int nextAction = JOptionPane.showOptionDialog(
        null,
        "What would you like to do next?",
        "Next Action",
        JOptionPane.DEFAULT_OPTION,
        JOptionPane.QUESTION_MESSAGE,
        null,
        new String[]{"Return to Main", "Exit"},
        "Send Another Message"
        );
        if (nextAction == 1) {
        System.exit(0);
        } 
        if (nextAction == 0){
            return message();
        }
    return "Message displayed."; 
    }
    
    public String Messagemanagement () {
      String[] option = {"Search Message", "Delete by Hash", "Show all sent messages", "Show longest message"};
      int action = JOptionPane.showOptionDialog(null, "Message management", "Management",JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE,null, option, option[0]);
      
      switch (action) { 
          case 0 -> searchMessage();
          case 1 -> deleteByHash();
          case 2 -> showallsentMessages ();
          case 3 -> longestMessage();
              
    }
      return "Nice";
}
    
    public String searchMessage(){
      String[] option = {"Search by Recipient","Search ID", "Exit"};
      int action = JOptionPane.showOptionDialog(null, "Message management", "Management",JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE,null, option, option[0]);
      
      switch (action) { 
          case 0 -> searchMessagesByRecipient();
          case 1 -> searchById();
          case 2 -> Exit();
    }
      return "Nice";
    }
    public void Exit(){
        System.exit(0);
    }
    
    public String searchById(){
        String uniqueId = JOptionPane.showInputDialog(null,"Enter unique Id");
        if (uniqueID == null){
            return " ";
        }
        if (uniqueID.isEmpty()){
            JOptionPane.showMessageDialog(null, "Unique ID was not found");
        }
        
        int id = uniqueID.indexOf(uniqueId);
        
        if(id == -1){
            JOptionPane.showMessageDialog(null, "The position is not found");
        }
        
        StringBuilder display = new StringBuilder ("\n **** Message Details ***\n");
        
        display.append("Message: ").append(id).append(":\n")
               .append("Message HASHID: ").append(hashID.get(id)).append(":\n")
               .append("Message ID : ").append(uniqueID.get(id)).append(":  \n")
               .append("Message content: ").append(sendMessage.get(id)).append(" :\n")
               .append("Recipient: ").append(recipientPhone.get(id)).append(":\n");
       
        JOptionPane.showMessageDialog(null, display.toString()); String searchTerm = JOptionPane.showInputDialog(null, 
        "Enter the Message ID or a keyword to search for:", 
        "Search All Messages", 
        JOptionPane.QUESTION_MESSAGE
    );
    
    if (searchTerm == null || searchTerm.trim().isEmpty()) {
        return "Search cancelled" ;
    }
    
    String search = searchTerm.trim();
    StringBuilder results = new StringBuilder();
    int count = 0;
    results.append("=== SENT MESSAGES SEARCH ===\n");
    for (int i = 0; i < sendMessage.size(); i++) {
        String messageId = (uniqueID.size() > i) ? uniqueID.get(i) : "N/A";
        String recipient = (recipientPhone.size() > i) ? recipientPhone.get(i) : "N/A";
        String content = sendMessage.get(i);
        
        if (messageId.equalsIgnoreCase(search) || content.toLowerCase().contains(search.toLowerCase())) {
            results.append("------------------------------\n")
                   .append(String.format("TYPE: SENT \n"))
                   .append(String.format("Message ID: ", messageId))
                   .append(String.format("Recipient: ", recipient))
                   .append(String.format("Content: ", content));
                   count++;
        }
    }   
    // --- 3. SEARCH STORED MESSAGES (storeMessage) ---
    results.append("\n=== STORED MESSAGES SEARCH ===\n");
    // Iterate through the stored message list
    for (int i = 0; i < storeMessage.size(); i++) {
        // The stored message is one detailed string (ID | Recipient | Content)
        String storedDetails = storeMessage.get(i);
        // Check for match: search the whole bundled string
        if (storedDetails.toLowerCase().contains(search.toLowerCase())) {
            results.append("------------------------------\n");
            results.append(String.format("TYPE: STORED \n"));
            // Display the full bundled string saved in Case 1 of sendmessage()
            results.append(String.format("Details: \n", storedDetails));
            count++;
    }
    }
    
    int nextAction = JOptionPane.showOptionDialog(
        null,
        "What would you like to do next?",
        "Next Action",
        JOptionPane.DEFAULT_OPTION,
        JOptionPane.QUESTION_MESSAGE,
        null,
        new String[]{"Search Again","Return to Main", "Exit"},
        "Send Another Message"
        );
        
        if(nextAction == 0){
            return searchById();
        }
        if (nextAction == 2) {
        System.exit(0);
        } 
        if (nextAction == 1){
            return message();
        }        
        return "Nice";
    }
    
    public String searchMessagesByRecipient() {
    String searchRecipient = JOptionPane.showInputDialog(null,
            "Enter the recipient number to search for:");

    if (searchRecipient == null || searchRecipient.trim().isEmpty()) {
        return "Search cancelled.";
    }

    StringBuilder display = new StringBuilder();
    display.append(String.format("=== Search Results for: %s ===\n\n", searchRecipient));

    int matchCount = 0;

    for (int i = 0; i < recipientPhone.size(); i++) {

        if (recipientPhone.get(i).equals(searchRecipient)) {

            matchCount++;

            String messageId = (uniqueID.size() > i) ? uniqueID.get(i) : "N/A";
            String content   = (sendMessage.size() > i) ? sendMessage.get(i) : "N/A";
            String hash      = (hashID.size() > i) ? hashID.get(i) : "N/A";

            display.append("------------------------------\n");
            display.append(String.format("Match #%d\n", matchCount));
            display.append(String.format("Hash ID: %s\n", hash));
            display.append(String.format("Message ID: %s\n", messageId));
            display.append(String.format("Content: %s\n\n", content));
        }
    }

    if (matchCount > 0) {
        JOptionPane.showMessageDialog(null,
                display.toString(),
                "Found " + matchCount + " Message(s)",
                JOptionPane.INFORMATION_MESSAGE);
    } else {
        JOptionPane.showMessageDialog(null,
                "No messages found for that recipient.",
                "Search Failed",
                JOptionPane.WARNING_MESSAGE);
    }

    // ---- GLOBAL STATS REPORT ----
    int totalSent   = sendMessage.size();
    int totalStored = storeMessage.size();

    String totalMessageReport = 
            "=== GLOBAL MESSAGE REPORT ===\n" +
            "Total Messages Sent: " + totalSent + "\n" +
            "Total Messages Stored: " + totalStored + "\n" +
            String.format("Total Messages Found for %s: %d\n", searchRecipient, matchCount);

    JOptionPane.showMessageDialog(null,
            totalMessageReport,
            "Global Message Report",
            JOptionPane.INFORMATION_MESSAGE);


    int nextAction = JOptionPane.showOptionDialog(
            null,
            "What would you like to do next?",
            "Next Action",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            null,
            new String[]{"Search Again", "Return to Main", "Exit"},
            "Search Again");

    if (nextAction == 0) return searchMessagesByRecipient();
    if (nextAction == 1) return message();
    if (nextAction == 2) System.exit(0);

    return "Search done.";
}
    
    public String deleteByHash(){    
        if (hashID.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hashID to use to delete message details");
        }
        String hash = JOptionPane.showInputDialog(null, "Enter hashID to delete a message");
        if(hash == null){
            return "";
        }
        int index = hashID.indexOf(hash);
        if (index != -1){
            sendMessage.remove(index);        
            recipientPhone.remove(index); 
            uniqueID.remove(index);           
            hashID.remove(index);   
            JOptionPane.showMessageDialog(null, "Message succesfully deleted",null, JOptionPane.DEFAULT_OPTION);
        }else {
            JOptionPane.showMessageDialog(null, "No message exist with this hash",null, JOptionPane.ERROR_MESSAGE);
        }
        int nextAction = JOptionPane.showOptionDialog(
        null,
        "What would you like to do next?",
        "Next Action",
        JOptionPane.DEFAULT_OPTION,
        JOptionPane.QUESTION_MESSAGE,
        null,
        new String[]{"Delete another message","Return to Main", "Exit"},
        "Send Another Message"
        );
        
        if(nextAction == 0){
            return deleteByHash();
        }
        if (nextAction == 2) {
        System.exit(0);
        } 
        if (nextAction == 1){
            return message();
        }        
        return "nice";
    }
    
    public String deletedMessages() {
    // 1. Check if the deleted messages array is empty
    if (disregardMessage.isEmpty()) {
        JOptionPane.showMessageDialog(null, "No messages have been deleted/disregarded.", "Empty Log", JOptionPane.INFORMATION_MESSAGE);
        return "Empty";
    }

    // Initialize StringBuilder to construct the display message
    StringBuilder display = new StringBuilder();
    display.append("\n=== DELETED MESSAGE LOG (CONTENT ONLY) ===\n");
    display.append(String.format("Sender: %s\n", this.username)); // Display sender for context

    // 2. Loop through all deleted messages
    for (int i = 0; i < disregardMessage.size(); i++) {
        
        // The disregardMessage array only stores the content string
        String deletedContent = disregardMessage.get(i);
        
        // Append formatted message content
        display.append("\n------------------------------\n");
        display.append(String.format("Deleted Message #%d:\n", i + 1));
        display.append(String.format("Content: %s\n", deletedContent));
    }

    // 3. Display the final result using JOptionPane
    JOptionPane.showMessageDialog(
        null, 
        display.toString(), 
        "All Deleted Messages", 
        JOptionPane.INFORMATION_MESSAGE
    );
    
    int nextAction = JOptionPane.showOptionDialog(
        null,
        "What would you like to do next?",
        "Next Action",
        JOptionPane.DEFAULT_OPTION,
        JOptionPane.QUESTION_MESSAGE,
        null,
        new String[]{"Search Again","Return to Main", "Exit"},
        "Send Another Message"
        );
        
        if(nextAction == 0){
            return deletedMessages();
        }
        if (nextAction == 2) {
        System.exit(0);
        } 
        if (nextAction == 1){
            return message();
        }        
    return "Deleted Log displayed.";
} 
    public String longestMessage() {

    if (sendMessage.isEmpty()) {
        JOptionPane.showMessageDialog(null, "No messages have been sent yet.", "No Messages", JOptionPane.WARNING_MESSAGE);
        return "No Messages";
    }
    int longestIndex = 0;
    int longestLength = sendMessage.get(0).length();

    for (int i = 1; i < sendMessage.size(); i++) {
        if (sendMessage.get(i).length() > longestLength) {
            longestLength = sendMessage.get(i).length();
            longestIndex = i;
        }
    }

    String messageId = uniqueID.get(longestIndex);
    String content = sendMessage.get(longestIndex);
    String number = recipientPhone.get(longestIndex);
    String hash = hashID.get(longestIndex);

    StringBuilder display = new StringBuilder();
    display.append("=== Longest Message ===\n")
           .append("------------------------------\n")
           .append("Recipient: " + number + "\n")
           .append("Message ID: " + messageId + "\n")
           .append("Hash ID: " + hash + "\n")
           .append("Length: " + content.length() + " characters\n")
           .append("Content:\n" + content + "\n")
           .append("------------------------------\n");

    JOptionPane.showMessageDialog(null, display.toString(), "Longest Message", JOptionPane.INFORMATION_MESSAGE);
    int nextAction = JOptionPane.showOptionDialog(
        null,
        "What would you like to do next?",
        "Next Action",
        JOptionPane.DEFAULT_OPTION,
        JOptionPane.QUESTION_MESSAGE,
        null,
        new String[]{"Return to Main", "Exit"},
        "Send Another Message"
    );

    if (nextAction == 1) {
        System.exit(0);
    }

    if (nextAction == 0) {
        return message(); // Go back to main menu
    }

    return "Done";
    }
    public String showallsentMessages (){
        if(sendMessage.isEmpty()){
        JOptionPane.showMessageDialog(null,"No messages have been sent.","Empty Message List",JOptionPane.INFORMATION_MESSAGE);
        return "Fail";
    }
    StringBuilder display=new StringBuilder();
    display.append("=========== ALL SENT MESSAGES ===========\n\n");
    for(int i=0;i<sendMessage.size();i++){
        String messageId=(uniqueID.size()>i)?uniqueID.get(i):"[N/A]";
        String messageHash=(hashID.size()>i)?hashID.get(i):"[N/A]";
        String recipient=(recipientPhone.size()>i)?recipientPhone.get(i):"[N/A]";
        String content=sendMessage.get(i);
        display.append(String.format("Message #%d\n",i+1));
        display.append("-----------------------------------------\n");
        display.append(String.format("Sender: %s\n",this.username));
        display.append(String.format("Message ID: %s\n",messageId));
        display.append(String.format("Message Hash: %s\n",messageHash));
        display.append(String.format("Recipient Number: %s\n",recipient));
        display.append(String.format("Content: %s\n\n",content));
    }
    JTextArea textArea=new JTextArea(display.toString(),25,50);
    textArea.setEditable(false);
    JScrollPane scrollPane=new JScrollPane(textArea);
    JOptionPane.showMessageDialog(null,scrollPane,"All Sent Messages",JOptionPane.INFORMATION_MESSAGE);
    int nextAction=JOptionPane.showOptionDialog(null,"What would you like to do next?","Next Action",JOptionPane.DEFAULT_OPTION,JOptionPane.QUESTION_MESSAGE,null,new String[]{"Return to Main","Exit"},"Return to Main");
    if(nextAction==1){
        System.exit(0);
        return "Exit";
    }
    return message();
 
        
    }
}
