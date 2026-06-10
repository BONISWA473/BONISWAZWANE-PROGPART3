/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.progpart3;

/**
 *
 * @author Noxolo
 */
  
import java.util.Scanner;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import java.io.FileWriter;
import java.io.IOException;

public class PROGPART3{


    // User data
    private static String storedUsername = "";
    private static String storedPassword = "";
    private static String storedCell = "";
    
    // Message storage
    private static JSONArray messageStorage = new JSONArray();
    private static int totalMessages = 0;

    // Populated arrays
    private static String[] sentMessages = new String[100];
    private static String[] disregardedMessages = new String[100];
    private static String[] storedMessages = new String[100];
    private static String[] messageHashes = new String[100];
    private static String[] messageIDs = new String[100];
    private static int sentCount = 0;
    private static int disregardedCount = 0;
    private static int storedCount = 0;
    
//Different options to choose from
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String choice;
        
        do {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Send Message");
            System.out.println("4. Stored Messages");
            System.out.println("5. Quit");
            System.out.print("Choose option: ");
            choice = input.nextLine();
            
            switch (choice) {
                case "1":
                    registerUser();
                    break;
                case "2":
                    loginUser();
                    break;
                case "3":
                    if (storedUsername.isEmpty()) {
                        System.out.println("Please register and login first.");
                    } else {
                        sendMessage();
                    }
                    break;
                case "4":
                    storedMessagesMenu();
                    break;
                case "5":
                    saveToJSON();
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        } while (!choice.equals("5"));
    }

    public static void registerUser() {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Enter username (must contain _ and max 5 chars):");
        String username = input.nextLine();
        if (!checkUserName(username)) {
            System.out.println("Username is incorrectly formatted.");
            return;
        }
        
        System.out.println("Enter password (8+ chars, 1 capital, 1 number, 1 special):");
        String password = input.nextLine();
        if (!checkPasswordComplexity(password)) {
            System.out.println("Password does not meet complexity requirements.");
            return;
        }
        
        System.out.println("Enter SA cell number (e.g. +27831234567):");
        String cell = input.nextLine();
        if (!checkCellPhoneNumber(cell)) {
            System.out.println("Cell number incorrectly formatted.");
            return;
        }
        
        storedUsername = username;
        storedPassword = password;
        storedCell = cell;
        System.out.println("Registration successful!");
    }

    public static void loginUser() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter username: ");
        String username = input.nextLine();
        System.out.print("Enter password: ");
        String password = input.nextLine();
        
        if (username.equals(storedUsername) && password.equals(storedPassword)) {
            System.out.println("Welcome " + storedUsername + ", it is great to see you again.");
        } else {
            System.out.println("Username or password incorrect.");
        }
    }

    public static void sendMessage() {
        Scanner input = new Scanner(System.in);
        
        System.out.println("How many messages would you like to send?");
        int numMessages = input.nextInt();
        input.nextLine(); // consume newline
        
        for (int i = 0; i < numMessages; i++) {
            System.out.println("Enter recipient phone number for message " + (i + 1) + ":");
            String recipient = input.nextLine();
            
            System.out.println("Enter message " + (i + 1) + " (max 250 chars):");
            String message = input.nextLine();
            
            if (message.length() > 250) {
                System.out.println("Please enter a message of less than 250 characters.");
                if (disregardedCount < 100) {
                    disregardedMessages[disregardedCount] = message;
                    disregardedCount++;
                }
                i--; // retry this message
                continue;
            }
            
            // Generate ID and Hash
            String messageID = String.valueOf((int)(Math.random() * 1000000000));
            String messageHash = createMessageHash(messageID, i + 1, message);
            
            // Ask what to do with message
            System.out.println("Choose: 1) Send 2) Store 3) Disregard");
            String choice = input.nextLine();
            
            JSONObject msgObj = new JSONObject();
            msgObj.put("MessageID", messageID);
            msgObj.put("MessageHash", messageHash);
            msgObj.put("Sender", storedUsername);
            msgObj.put("Recipient", recipient);
            msgObj.put("Message", message);
            
            switch (choice) {
                case "1": // Send
                    if (sentCount < 100) {
                        sentMessages[sentCount] = message;
                        messageHashes[sentCount] = messageHash;
                        messageIDs[sentCount] = messageID;
                        sentCount++;
                        System.out.println("\nMessage Sent!");
                    } else {
                        System.out.println("Sent messages array full.");
                    }
                    break;
                case "2": // Store
                    if (storedCount < 100) {
                        storedMessages[storedCount] = message;
                        messageStorage.add(msgObj);
                        storedCount++;
                        System.out.println("\nMessage Stored.");
                    } else {
                        System.out.println("Stored messages array full.");
                    }
                    break;
                case "3": // Disregard
                    if (disregardedCount < 100) {
                        disregardedMessages[disregardedCount] = message;
                        disregardedCount++;
                        System.out.println("\nMessage Disregarded.");
                    }
                    break;
                default:
                    System.out.println("Invalid choice. Disregarding message.");
                    if (disregardedCount < 100) {
                        disregardedMessages[disregardedCount] = message;
                        disregardedCount++;
                    }
            }
            totalMessages++;
        }
    }

    public static void storedMessagesMenu() {
        Scanner input = new Scanner(System.in);
        String choice;
        
        do {
            System.out.println("\n--- Stored Messages Menu ---");
            System.out.println("a) Display sender and recipient of all stored messages");
            System.out.println("b) Display the longest stored message");
            System.out.println("c) Search for a message ID");
            System.out.println("d) Search for all messages for a recipient");
            System.out.println("e) Delete a message using hash");
            System.out.println("f) Display full report");
            System.out.println("g) Back to main menu");
            System.out.print("Choose option: ");
            choice = input.nextLine();
            
            switch (choice.toLowerCase()) {
                case "a":
                    displaySenderRecipient();
                    break;
                case "b":
                    displayLongestMessage();
                    break;
                case "c":
                    searchByMessageID();
                    break;
                case "d":
                    searchByRecipient();
                    break;
                case "e":
                    deleteByHash();
                    break;
                case "f":
                    displayFullReport();
                    break;
                case "g":
                    System.out.println("Returning to main menu...");
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        } while (!choice.equalsIgnoreCase("g"));
    }

    // Part 3 - 2a: Display sender and recipient
    public static void displaySenderRecipient() {
        if (messageStorage.size() == 0) {
            System.out.println("No stored messages found.");
            return;
        }
        System.out.println("\n--- Senders and Recipients ---");
        for (int i = 0; i < messageStorage.size(); i++) {
            JSONObject msg = (JSONObject) messageStorage.get(i);
            System.out.println("Sender: " + msg.get("Sender") + 
                               " | Recipient: " + msg.get("Recipient"));
        }
    }

    // Display longest stored message
    public static void displayLongestMessage() {
        if (storedCount == 0) {
            System.out.println("No messages have been stored.");
            return;
        }
        String longest = "";
        for (int i = 0; i < storedCount; i++) {
            if (storedMessages[i]!= null && storedMessages[i].length() > longest.length()) {
                longest = storedMessages[i];
            }
        }
        System.out.println("\nLongest stored message: " + longest);
    }

    // Search by Message ID
    public static void searchByMessageID() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Message ID to search: ");
        String id = input.nextLine();
        
        for (int i = 0; i < messageStorage.size(); i++) {
            JSONObject msg = (JSONObject) messageStorage.get(i);
            if (msg.get("MessageID").equals(id)) {
                System.out.println("Recipient: " + msg.get("Recipient"));
                System.out.println("Message: " + msg.get("Message"));
                return;
            }
        }
        System.out.println("Message ID not found.");
    }

    // Search by Recipient
    public static void searchByRecipient() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter recipient phone number: ");
        String rec = input.nextLine();
        
        System.out.println("\nMessages for " + rec + ":");
        boolean found = false;
        for (int i = 0; i < messageStorage.size(); i++) {
            JSONObject msg = (JSONObject) messageStorage.get(i);
            if (msg.get("Recipient").equals(rec)) {
                System.out.println("- " + msg.get("Message"));
                found = true;
            }
        }
        if (!found) System.out.println("No messages found for this recipient.");
    }

    // Delete by Hash
    public static void deleteByHash() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Message Hash to delete: ");
        String hash = input.nextLine();
        
        for (int i = 0; i < messageStorage.size(); i++) {
            JSONObject msg = (JSONObject) messageStorage.get(i);
            if (msg.get("MessageHash").equals(hash)) {
                messageStorage.remove(i);
                System.out.println("Message deleted successfully.");
                return;
            }
        }
        System.out.println("Message hash not found.");
    }

    // Display full report
    public static void displayFullReport() {
        if (messageStorage.size() == 0) {
            System.out.println("No stored messages found.");
            return;
        }
        System.out.println("\n--- FULL MESSAGE REPORT ---");
        for (int i = 0; i < messageStorage.size(); i++) {
            JSONObject msg = (JSONObject) messageStorage.get(i);
            System.out.println("Message ID: " + msg.get("MessageID"));
            System.out.println("Message Hash: " + msg.get("MessageHash"));
            System.out.println("Sender: " + msg.get("Sender"));
            System.out.println("Recipient: " + msg.get("Recipient"));
            System.out.println("Message: " + msg.get("Message"));
            System.out.println("-----------------------");
        }
    }

    public static String createMessageHash(String id, int num, String message) {
        String[] words = message.trim().split("\\s+");
        String firstWord = words.length > 0? words[0] : "empty";
        String lastWord = words.length > 0? words[words.length - 1] : "empty";
        return id.substring(0, 2) + ":" + num + ":" + firstWord + lastWord;
    }

    public static void saveToJSON() {
        try (FileWriter file = new FileWriter("storedMessages.json")) {
            file.write(messageStorage.toJSONString());
            System.out.println("Messages saved to storedMessages.json");
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    public static boolean checkUserName(String username) {
        return username.contains("_") && username.length() <= 5;
    }

    public static boolean checkPasswordComplexity(String password) {
        return password.length() >= 8 
                && password.matches(".*[A-Z].*") 
                && password.matches(".*[0-9].*") 
                && password.matches(".*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>\\/?].*");
    }

    public static boolean checkCellPhoneNumber(String cell) {
        return cell.matches("\\+27\\d{9}");
    }
}
   