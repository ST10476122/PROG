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
        String password = "Check@e9";
        String phone = "+27712345678";
        logins instance = new logins();
        String expResult = "";
        String result = instance.login(username, password, phone);
        assertEquals(result, expResult);
    }

    @Test
    public void testCheckuserName() {
        System.out.println("checkuserName");
        String userName = "kyl_1";
        logins instance = new logins();
        boolean expResult = false;
        boolean result = instance.checkuserName(userName);
        assertEquals(result, expResult);
    }

    @Test
    public void testCheckpasswordComplexity() {
        System.out.println("checkpasswordComplexity");
        String Password = "Check@e9";
        logins instance = new logins();
        boolean expResult = false;
        boolean result = instance.checkpasswordComplexity(Password);
        assertEquals(result, expResult);
    }

    @Test
    public void testCheckcellPhoneNumber() {
        System.out.println("checkcellPhoneNumber");
        String number = "+277245698762";
        logins instance = new logins();
        boolean expResult = false;
        boolean result = instance.checkcellPhoneNumber(number);
        assertEquals(result, expResult);
    }
    
}
