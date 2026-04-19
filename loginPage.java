package FinalProject;

import FinalProject.AccountPage;
import FinalProject.BankHomePage;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class loginPage extends JFrame implements ActionListener {
    private JButton login;
    private JButton createAccount;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JCheckBox showPassword;

    public loginPage() {

        JPanel mainPage = new JPanel(new BorderLayout());

        this.setTitle("Login");
        this.setSize(800,600);
        this.setDefaultCloseOperation(3);
        this.setLocationRelativeTo((Component)null);

        this.showPassword = new JCheckBox("Show Password");
        this.showPassword.addActionListener(this);

        this.login = new JButton("Login");
        this.createAccount = new JButton("Create Account");

        this.usernameField = new JTextField(20);
        this.passwordField = new JPasswordField(20);

        this.login.addActionListener(this);
        this.createAccount.addActionListener(this);

        JLabel usernameLabel = new JLabel("Username:");
        JLabel passwordLabel = new JLabel("Password:");

        int textSize = 15;
        usernameLabel.setFont(new Font("Arial", Font.BOLD, textSize));
        passwordLabel.setFont(new Font("Arial", Font.BOLD, textSize));

        JPanel centerPanel = new JPanel(new GridBagLayout());

        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 0, 7));

        inputPanel.add(usernameLabel);
        inputPanel.add(this.usernameField);
        inputPanel.add(passwordLabel);
        inputPanel.add(this.passwordField);
        inputPanel.add(new JLabel(""));
        inputPanel.add(this.showPassword);

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(this.login);
        bottomPanel.add(this.createAccount);

        centerPanel.add(inputPanel);
        mainPage.add(centerPanel, BorderLayout.CENTER);
        mainPage.add(bottomPanel, BorderLayout.SOUTH);
        this.add(mainPage);
        this.setVisible(true);
        JOptionPane.showMessageDialog(this, "Welcome to The Bank of Object Orientation!\nPlease either log in or to create an account, enter your desired user name and password then click 'Create Account'");
    }

    public void actionPerformed(ActionEvent e){
        if (e.getSource() == login) {
            String username = usernameField.getText().toLowerCase();
            String password = new String(passwordField.getPassword());

            if (checkLogin(username, password)) {
                JOptionPane.showMessageDialog(this, "Login Successful!");
                openAccountPage(username, password);
            }
            else {
                JOptionPane.showMessageDialog(this, "Invalid username or password.");
            }
        }
        if (e.getSource() == createAccount){
            String username = usernameField.getText().toLowerCase();
            String password = new String(passwordField.getPassword());

            createAccount(username, password); 
        }
        if (e.getSource() == showPassword) {
            if (showPassword.isSelected()) {
                passwordField.setEchoChar((char) 0);
            }
            else {
                passwordField.setEchoChar('•');
            }
        }
    }
    
    public boolean checkLogin(String username, String password) {
        try {
            File file = new File("accounts.txt");
            Scanner fileReader = new Scanner(file);

            while (fileReader.hasNextLine()) {
                String line = fileReader.nextLine();
                String [] parts = line.split(",");

                if (parts.length == 8) {
                    String fileUsername = parts[0];
                    String filePassword = parts[1];

                    if (fileUsername.equalsIgnoreCase(username) && filePassword.equals(password)) {
                        fileReader.close();
                        return true;
                    }
                }
            }
            fileReader.close();
        }
        catch (FileNotFoundException e) {
            System.out.println("No accounts file exists.");
        }
        return false;
    }

    public void createAccount(String username, String password) {

        if (username.isEmpty() || password.isEmpty()){
            JOptionPane.showMessageDialog(this, "Username and password fields cannot be empty.");
            return;
        }
        if (username.contains(" ") || password.contains(" ")){
            JOptionPane.showMessageDialog(this, "Username and password cannot contain spaces.");
            return;
        }

        if (checkDuplicateUsername(username)) {
            JOptionPane.showMessageDialog(this, "Username is already in use.");
            return;
        }

        String fullName = "";
                

        while(fullName.isEmpty()) {
            fullName = JOptionPane.showInputDialog(this, "Enter your full name to finish creating your account: ");

            if (fullName == null) {
                JOptionPane.showMessageDialog(this, "Your name cannot be blank.");
                fullName = "";
            }
            else {
                fullName = fullName.trim();
                if (fullName.isEmpty()){
                    JOptionPane.showMessageDialog(this, "Your name cannot be blank.");  
                }
                else if (!fullName.contains(" ")) {
                    JOptionPane.showMessageDialog(this, "Please enter your full name.");
                    fullName = "";
                }
                else if (!fullName.matches("[a-zA-Z ]+")) {
                    JOptionPane.showMessageDialog(this, "Your name can only contain letters and spaces.");
                    fullName = "";
                }
                else {
                    fullName = fullName.toUpperCase();
                }
            }    
        }

        String checkingAccountNumber = generateUniqueAccountNumber();
        String savingsAccountNumber = generateUniqueAccountNumber();
        while (savingsAccountNumber.equals(checkingAccountNumber)) {
            savingsAccountNumber = generateUniqueAccountNumber();
        }
        double checkingBalance = 0.00;
        double savingsBalance = 0.00;
        double interestRate = 0.05;
        try {
            FileWriter writer = new FileWriter("accounts.txt", true);

            writer.write(username + "," + password + "," + fullName + "," + 
            checkingAccountNumber + "," + checkingBalance + "," + 
            savingsAccountNumber + "," + savingsBalance + "," + interestRate + "\n");
            
            writer.close();

            JOptionPane.showMessageDialog(this, "Account Created Successfully.");
            this.dispose();
            new BankHomePage(username, password, fullName, checkingAccountNumber, checkingBalance, savingsAccountNumber, savingsBalance, interestRate);
        }
        catch (IOException e) {
            JOptionPane.showMessageDialog(this, "There was an error creating this account.");
        }
    }

    public boolean checkDuplicateUsername(String username) {
        try {
            File file = new File("accounts.txt");
            Scanner fileReader = new Scanner(file);

            while (fileReader.hasNextLine()) {
                String line = fileReader.nextLine();

                String[] parts = line.split(",");
                if (parts.length == 8) {
                    String fileUsername = parts[0];
                    if (username.equalsIgnoreCase(fileUsername)) {
                        fileReader.close();
                        return true;
                    }
                }
            }
            fileReader.close();
            return false;
        }
        catch (FileNotFoundException e) {
            return false;
        }
    }

    public String generateAccountNumber() {
        Random random = new Random();
        String accountNumber = "";

        for (int i = 0; i < 12; i ++) {
            int digit = random.nextInt(10);
            accountNumber += digit;
        }
        return accountNumber;
    }

    public String generateUniqueAccountNumber(){
        String accountNumber = generateAccountNumber();

        while (checkDuplicateAccountNumber(accountNumber)){
            accountNumber = generateAccountNumber();
        }

        return accountNumber;
    }

    public boolean checkDuplicateAccountNumber(String newAccountNumber) {
        try{
            File file = new File("accounts.txt");
            Scanner fileReader = new Scanner(file);

            while (fileReader.hasNextLine()) {
                String line = fileReader.nextLine();
                String parts[] = line.split(",");

                String checkingNum = parts[3];
                String savingsNum = parts[5];

                if (newAccountNumber.equals(checkingNum) || newAccountNumber.equals(savingsNum)) {
                    fileReader.close();
                    return true;
                }
            }
            fileReader.close();
            return false;
        }
        catch (FileNotFoundException e) {
            return false;
        }
    }

    public void openAccountPage(String username, String password) {
        try {
            File file = new File("accounts.txt");
            Scanner fileReader = new Scanner(file);

            while (fileReader.hasNextLine()) {
                String line = fileReader.nextLine();
                String[] parts = line.split(",");
                if (parts.length == 8) {
                    String fileUsername = parts[0];
                    String filePassword = parts[1];
                    if (fileUsername.equals(username) && filePassword.equals(password)) {
                        String fullName = parts[2];
                        String checkingNum = parts[3];
                        double checkingBal = Double.parseDouble(parts[4]);
                        String savingsNum = parts[5];
                        double savingsBal = Double.parseDouble(parts[6]);
                        double interestRate = Double.parseDouble(parts[7]);

                        fileReader.close();
                        this.dispose();
                        new BankHomePage(fileUsername, password, fullName, checkingNum, checkingBal, savingsNum, savingsBal, interestRate);

                        return;
                    }
                }
            }
            fileReader.close();
        }
        catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(this, "No accounts file exists.");
        }
    }
    
}
