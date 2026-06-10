/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.progpart3;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Noxolo
 */
public class PROGPART3Test {
    
    public PROGPART3Test() {
    }

    @org.junit.jupiter.api.BeforeAll
    public static void setUpClass() throws Exception {
    }

    @org.junit.jupiter.api.AfterAll
    public static void tearDownClass() throws Exception {
    }

    @org.junit.jupiter.api.BeforeEach
    public void setUp() throws Exception {
    }

    @org.junit.jupiter.api.AfterEach
    public void tearDown() throws Exception {
    }
    
  

    /**
     * Test of main method, of class PROGPART3.
     */
    @org.junit.jupiter.api.Test
    public void testMain() {
        System.out.println("main");
        String[] args = null;
        PROGPART3.main(args);
        // TODO review the generated test code and remove the default call to fail.
       // fail("The test case is a prototype.");
    }

    /**
     * Test of registerUser method, of class PROGPART3.
     */
    @org.junit.jupiter.api.Test
    public void testRegisterUser() {
        System.out.println("registerUser");
        PROGPART3.registerUser();
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test of loginUser method, of class PROGPART3.
     */
    @org.junit.jupiter.api.Test
    public void testLoginUser() {
        System.out.println("loginUser");
        PROGPART3.loginUser();
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test of sendMessage method, of class PROGPART3.
     */
    @org.junit.jupiter.api.Test
    public void testSendMessage() {
        System.out.println("sendMessage");
        PROGPART3.sendMessage();
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test of storedMessagesMenu method, of class PROGPART3.
     */
    @org.junit.jupiter.api.Test
    public void testStoredMessagesMenu() {
        System.out.println("storedMessagesMenu");
        PROGPART3.storedMessagesMenu();
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test of displaySenderRecipient method, of class PROGPART3.
     */
    @org.junit.jupiter.api.Test
    public void testDisplaySenderRecipient() {
        System.out.println("displaySenderRecipient");
        PROGPART3.displaySenderRecipient();
        // TODO review the generated test code and remove the default call to fail.
       // fail("The test case is a prototype.");
    }

    /**
     * Test of displayLongestMessage method, of class PROGPART3.
     */
    @org.junit.jupiter.api.Test
    public void testDisplayLongestMessage() {
        System.out.println("displayLongestMessage");
        PROGPART3.displayLongestMessage();
        // TODO review the generated test code and remove the default call to fail.
       // fail("The test case is a prototype.");
    }

    /**
     * Test of searchByMessageID method, of class PROGPART3.
     */
    @org.junit.jupiter.api.Test
    public void testSearchByMessageID() {
        System.out.println("searchByMessageID");
        PROGPART3.searchByMessageID();
        // TODO review the generated test code and remove the default call to fail.
       // fail("The test case is a prototype.");
    }

    /**
     * Test of searchByRecipient method, of class PROGPART3.
     */
    @org.junit.jupiter.api.Test
    public void testSearchByRecipient() {
        System.out.println("searchByRecipient");
        PROGPART3.searchByRecipient();
        // TODO review the generated test code and remove the default call to fail.
       // fail("The test case is a prototype.");
    }

    /**
     * Test of deleteByHash method, of class PROGPART3.
     */
    @org.junit.jupiter.api.Test
    public void testDeleteByHash() {
        System.out.println("deleteByHash");
        PROGPART3.deleteByHash();
        // TODO review the generated test code and remove the default call to fail.
       // fail("The test case is a prototype.");
    }

    /**
     * Test of displayFullReport method, of class PROGPART3.
     */
    @org.junit.jupiter.api.Test
    public void testDisplayFullReport() {
        System.out.println("displayFullReport");
        PROGPART3.displayFullReport();
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test of createMessageHash method, of class PROGPART3.
     */
    @org.junit.jupiter.api.Test
    public void testCreateMessageHash() {
        System.out.println("createMessageHash");
        String id = "";
        int num = 0;
        String message = "";
        String expResult = "";
        String result = PROGPART3.createMessageHash(id, num, message);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test of saveToJSON method, of class PROGPART3.
     */
    @org.junit.jupiter.api.Test
    public void testSaveToJSON() {
        System.out.println("saveToJSON");
        PROGPART3.saveToJSON();
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test of checkUserName method, of class PROGPART3.
     */
    @org.junit.jupiter.api.Test
    public void testCheckUserName() {
        System.out.println("checkUserName");
        String username = "";
        boolean expResult = false;
        boolean result = PROGPART3.checkUserName(username);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test of checkPasswordComplexity method, of class PROGPART3.
     */
    @org.junit.jupiter.api.Test
    public void testCheckPasswordComplexity() {
        System.out.println("checkPasswordComplexity");
        String password = "";
        boolean expResult = false;
        boolean result = PROGPART3.checkPasswordComplexity(password);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test of checkCellPhoneNumber method, of class PROGPART3.
     */
    @org.junit.jupiter.api.Test
    public void testCheckCellPhoneNumber() {
        System.out.println("checkCellPhoneNumber");
        String cell = "";
        boolean True = false;
        boolean expResult = True;
        boolean result = PROGPART3.checkCellPhoneNumber(cell);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }
    
}
