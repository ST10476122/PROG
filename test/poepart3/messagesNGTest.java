/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/EmptyTestNGTest.java to edit this template
 */
package poepart3;

import static org.testng.Assert.*;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 *
 * @author RC_Student_Lab
 */
public class messagesNGTest {

    @Test
    public void testCheckuserName() {
        System.out.println("checkuserName");
        String userName = "kyl_1";
        messages instance = new messages();
        boolean expResult = true;
        boolean result = instance.checkuserName(userName);
        assertEquals(result, expResult);
    }

    @Test
    public void testCheckpasswordComplexity() {
        System.out.println("checkpasswordComplexity");
        String Password = "Ch&&sec@ke99!";
        messages instance = new messages();
        boolean expResult = true;
        boolean result = instance.checkpasswordComplexity(Password);
        assertEquals(result, expResult);
    }

    @Test
    public void testCheckcellPhoneNumber() {
        System.out.println("checkcellPhoneNumber");
        String number = "+27739862649";
        messages instance = new messages();
        boolean expResult = true;
        boolean result = instance.checkcellPhoneNumber(number);
        assertEquals(result, expResult);
    }

    @Test
    public void testMessage() {
        System.out.println("message");
        messages instance = new messages();
        String expResult = "";
        String result = instance.message();
        assertEquals(result, expResult);
    }

    @Test
    public void testSendmessage() {
        System.out.println("sendmessage");
        messages instance = new messages();
        String expResult = "Hi";
        String result = instance.sendmessage();
        assertEquals(result, expResult);
    }

    @Test
    public void testCheckMessageId() {
        System.out.println("checkMessageId");
        messages instance = new messages();
        String expResult = "8867393649";
        String result = instance.checkMessageId();
        assertEquals(result, expResult);
    }

    @Test
    public void testStoreMessage() {
        System.out.println("storeMessage");
        messages instance = new messages();
        String expResult = "Hello";
        String result = instance.storeMessage();
        assertEquals(result, expResult);
    }

    @Test
    public void testDisregardMessage() {
        System.out.println("disregardMessage");
        messages instance = new messages();
        String expResult = "";
        String result = instance.disregardMessage();
        assertEquals(result, expResult);
    }

    @Test
    public void testDisregardingMessage() {
        System.out.println("disregardingMessage");
        messages instance = new messages();
        String expResult = "";
        String result = instance.disregardingMessage();
        assertEquals(result, expResult);
    }

    @Test
    public void testReturnTotalMessages() {
        System.out.println("returnTotalMessages");
        messages instance = new messages();
        int expResult = 5;
        int result = instance.returnTotalMessages();
        assertEquals(result, expResult);
    }

    @Test
    public void testGenerateUniqueID() {
        System.out.println("generateUniqueID");
        messages instance = new messages();
        String expResult = "7808678900";
        String result = instance.generateUniqueID();
        assertEquals(result, expResult);
    }

    @Test
    public void testCreateMessageHash() {
        System.out.println("createMessageHash");
        String messageID = "";
        int messageNum = 3;
        String msg = "Hi";
        messages instance = new messages();
        String expResult = "Hi";
        String result = instance.createMessageHash(messageID, messageNum, msg);
        assertEquals(result, expResult);
    }

    @Test
    public void testPrintmessages() {
        System.out.println("printmessages");
        messages instance = new messages();
        String expResult = "";
        String result = instance.printmessages();
        assertEquals(result, expResult);
    }

    @Test
    public void testRecentlysentMessages() {
        System.out.println("recentlysentMessages");
        messages instance = new messages();
        String expResult = "";
        String result = instance.recentlysentMessages();
        assertEquals(result, expResult);
    }

    @Test
    public void testMessagemanagement() {
        System.out.println("Messagemanagement");
        messages instance = new messages();
        String expResult = "";
        String result = instance.Messagemanagement();
        assertEquals(result, expResult);
    }

    @Test
    public void testSearchMessage() {
        System.out.println("searchMessage");
        messages instance = new messages();
        String expResult = "";
        String result = instance.searchMessage();
        assertEquals(result, expResult);
    }

    @Test
    public void testExit() {
        System.out.println("Exit");
        messages instance = new messages();
        instance.Exit();
    }

    @Test
    public void testSearchById() {
        System.out.println("searchById");
        messages instance = new messages();
        String expResult = "6789354678";
        String result = instance.searchById();
        assertEquals(result, expResult);
    }

    @Test
    public void testSearchMessagesByRecipient() {
        System.out.println("searchMessagesByRecipient");
        messages instance = new messages();
        String expResult = "+27736789786";
        String result = instance.searchMessagesByRecipient();
        assertEquals(result, expResult);
    }

    @Test
    public void testDeleteByHash() {
        System.out.println("deleteByHash");
        messages instance = new messages();
        String expResult = "29:3";
        String result = instance.deleteByHash();
        assertEquals(result, expResult);
    }

    @Test
    public void testDeletedMessages() {
        System.out.println("deletedMessages");
        messages instance = new messages();
        String expResult = "";
        String result = instance.deletedMessages();
        assertEquals(result, expResult);
    }

    @Test
    public void testLongestMessage() {
        System.out.println("longestMessage");
        messages instance = new messages();
        String expResult = "";
        String result = instance.longestMessage();
        assertEquals(result, expResult);
    }
    
}
