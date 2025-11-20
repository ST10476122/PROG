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
public class loginsNGTest {

    @Test
    public void testRegister() {
        System.out.println("register");
        logins instance = new logins();
        String expResult = "";
        String result = instance.register();
        assertEquals(result, expResult);
        fail("The test case is a prototype.");
    }

    @Test
    public void testLogin() {
        System.out.println("login");
        String username = "kyl_1";
        String password = "Ch&&sec@ke99!";
        String phone = "+27712345678";
        logins instance = new logins();
        String expResult = "";
        String result = instance.login(username, password, phone);
        assertEquals(result, expResult);
    }
    @Test
    public void testCheckuserName() {
        System.out.println("checkuserName");
        logins instance = new logins();
        String correctusername = "kyl_1";
        boolean expResult = true;
        boolean result = instance.checkuserName(correctusername);
        assertEquals(result, expResult);
        System.out.println("Welcome back " + correctusername + "it is great to see you");
        String incorrectusername = "kyle!!!!!!!!!";
        boolean expResultFalse = false;
        boolean resultFalse = instance.checkuserName(incorrectusername);
        assertEquals(resultFalse, expResultFalse);
        System.out.println("Username is not correctly formatted, please ensure that your username contains an underscore and is no more thsn five characters in length");
    }
    @Test
    public void testCheckpasswordComplexity() {
        System.out.println("checkpasswordComplexity");
        logins instance = new logins();
        String password = "Ch&&sec@ke99";
        boolean expResult = true;
        boolean result = instance.checkpasswordComplexity(password);
        assertEquals(result, expResult);
        System.out.println("Password successfully captured");
        String incorrectpassword = "password";
        boolean expResultFalse = false;
        boolean resultFalse = instance.checkpasswordComplexity(incorrectpassword);
        assertEquals(resultFalse, expResultFalse);
        System.out.println("Password is not correctly formatted, please ensure that the password contains at leats eight characters, a capital letter, a number and a special character");
    }
    @Test
    public void testCheckcellPhoneNumber() {
        System.out.println("checkcellPhoneNumber");
        logins instance = new logins();
        String number = "+27838968976";
        boolean expResult = true;
        boolean result = instance.checkcellPhoneNumber(number);
        assertEquals(result, expResult);
        String incorrectnumber = "08966553";
        boolean expResultFalse = false;
        boolean resultFalse = instance.checkcellPhoneNumber(incorrectnumber);
        assertEquals(resultFalse, expResultFalse);
        System.out.println("Cell number is incorrectly formatted or does not contain an international code, please coreect the number and try again");
    }

    
}
