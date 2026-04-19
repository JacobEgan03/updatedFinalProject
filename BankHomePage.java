package FinalProject;

import FinalProject.AccountPage;
import FinalProject.loginPage;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

public class BankHomePage extends JFrame implements ActionListener{

    private JButton depositButton;
    private JButton withdrawButton;
    private JButton transferButton;

    private String currentUser;
    private String currentPassword;
    private String currentFullName;
    private String currentCheckingNumber;
    private double currentCheckingBalance;
    private String currentSavingsNumber;
    private double currentSavingsBalance;
    private double currentInterestRate;

    private JLabel checkingAccountBal;
    private JLabel savingsAccBal;
    private JComboBox<String> menuDropdown;

    public BankHomePage(String userName, String password, String fullName, String checkingNumber, 
        double checkingBalance, String savingsNumber, double savingsBalance, double interestRate) {
        
        double displayInterestRate = interestRate * 100;
        
        this.currentUser = userName;
        this.currentPassword = password;
        this.currentFullName = fullName;
        this.currentCheckingNumber = checkingNumber;
        this.currentCheckingBalance = checkingBalance;
        this.currentSavingsNumber = savingsNumber;
        this.currentSavingsBalance = savingsBalance;
        this.currentInterestRate = interestRate;

        
        this.setTitle("Banking Page");
        this.setSize(800, 600);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());

        JLabel fullNameLabel = new JLabel("Hello " + fullName + "!", SwingConstants.LEFT);
        fullNameLabel.setFont(new Font("Arial", Font.BOLD, 28));
        fullNameLabel.setBorder(BorderFactory.createEmptyBorder(20, 75, 20, 150));

        JPanel accountsPanel = new JPanel();
        accountsPanel.setLayout(new BoxLayout(accountsPanel, BoxLayout.Y_AXIS));
        accountsPanel.setBorder(BorderFactory.createEmptyBorder(40, 75, 40, 150));
        
        JPanel checkingPanel = new JPanel();
        checkingPanel.setLayout(new BoxLayout(checkingPanel, BoxLayout.Y_AXIS));

        JLabel checkingLabel = new JLabel("Checkings Account:");
        JLabel checkingAccountNum = new JLabel(checkingNumber);
        this.checkingAccountBal = new JLabel("$" + String.format("%.2f", checkingBalance));

        checkingLabel.setFont(new Font("Arial", Font.BOLD, 20));
        checkingAccountNum.setFont(new Font("Arial", Font.BOLD, 20));
        checkingAccountBal.setFont(new Font("Arial", Font.BOLD, 24));

        checkingLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        checkingAccountNum.setAlignmentX(Component.LEFT_ALIGNMENT);
        checkingAccountBal.setAlignmentX(Component.LEFT_ALIGNMENT);

        checkingPanel.add(checkingLabel);
        checkingPanel.add(Box.createVerticalStrut(10));
        checkingPanel.add(checkingAccountNum);
        checkingPanel.add(Box.createVerticalStrut(10));
        checkingPanel.add(this.checkingAccountBal);

        JPanel savingsPanel = new JPanel();
        savingsPanel.setLayout(new BoxLayout(savingsPanel, BoxLayout.Y_AXIS));

        JLabel savingsLabel = new JLabel("Savings Account");
        JLabel savingsAccountNum = new JLabel(savingsNumber);
        JLabel interestRateLabel = new JLabel("Interest Rate: " + String.format("%.2f", displayInterestRate) + "%");
        this.savingsAccBal = new JLabel("$" + String.format("%.2f", savingsBalance));

        savingsLabel.setFont(new Font("Arial", Font.BOLD, 20));
        savingsAccountNum.setFont(new Font("Arial", Font.BOLD, 20));
        interestRateLabel.setFont(new Font("Arial", Font.BOLD, 20));
        this.savingsAccBal.setFont(new Font("Arial", Font.BOLD, 24));

        savingsLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        savingsAccountNum.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.savingsAccBal.setAlignmentX(Component.LEFT_ALIGNMENT);

        savingsPanel.add(savingsLabel);
        savingsPanel.add(Box.createVerticalStrut(10));
        savingsPanel.add(savingsAccountNum);
        savingsPanel.add(Box.createVerticalStrut(10));
        savingsPanel.add(interestRateLabel);
        savingsPanel.add(Box.createVerticalStrut(10));
        savingsPanel.add(this.savingsAccBal);

        accountsPanel.add(checkingPanel);
        accountsPanel.add(Box.createVerticalStrut(50));
        accountsPanel.add(savingsPanel);

        JPanel transactioPanel = new JPanel(new GridLayout(1, 3, 10, 10));
        transactioPanel.setBorder(BorderFactory.createEmptyBorder(20, 75, 20, 75));

        this.depositButton = new JButton("Deposit");
        this.withdrawButton = new JButton("Withdraw");
        this.transferButton = new JButton("Transfer");

        this.depositButton.addActionListener(this);
        this.withdrawButton.addActionListener(this);
        this.transferButton.addActionListener(this);

        transactioPanel.add(depositButton);
        transactioPanel.add(withdrawButton);
        transactioPanel.add(transferButton);

        JPanel optionsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        String[] selections = {"", "Account", "Log Out"};
        this.menuDropdown = new JComboBox<>(selections);
        this.menuDropdown.addActionListener(this);

        optionsPanel.add(menuDropdown);
        

        mainPanel.add(fullNameLabel, BorderLayout.NORTH);
        mainPanel.add(accountsPanel);
        mainPanel.add(transactioPanel, BorderLayout.SOUTH);
        mainPanel.add(optionsPanel, BorderLayout.NORTH);

        this.add(mainPanel);
        this.setVisible(true);
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == depositButton) {
            String[] accountOptions = {"Checking", "Savings"};
            String accountType = (String) JOptionPane.showInputDialog(this, "Which account do you want to deposit to?",
                "Select Account",
                JOptionPane.QUESTION_MESSAGE,
                null, accountOptions, accountOptions[0]);
            
            if (accountType == null) {
                return;
            }
            String depositAmount = JOptionPane.showInputDialog(this, "Enter amount to deposit into your " + accountType + ":");
            
            if (depositAmount == null) {
                return;
            }
            deposit(this.currentUser, depositAmount, accountType);
        }
        if (e.getSource() == withdrawButton) {
            String[] accountOptions = {"Checking", "Savings"};
            String accountType = (String) JOptionPane.showInputDialog(this, "Which account do you want to withdraw from?",
                "Select Account",
                JOptionPane.QUESTION_MESSAGE,
                null, accountOptions, accountOptions[0]);
            
            if (accountType == null) {
                return;
            }
            String withdrawAmount = JOptionPane.showInputDialog(this, "Enter amount to withdraw from your " + accountType + ":");

            if (withdrawAmount == null) {
                return;
            }
            withdraw(this.currentUser, withdrawAmount, accountType);
        }
        if (e.getSource() == transferButton) {
            int transferType = getTransferType();

            String transferAmount = JOptionPane.showInputDialog(this, "Enter transfer amount: ");

            transfer(this.currentUser, transferAmount, transferType);
        }
        if (e.getSource() == menuDropdown) {
            String selectedOption = (String) menuDropdown.getSelectedItem();
            if (selectedOption.equalsIgnoreCase("ACCOUNT")){
                this.dispose();
                new AccountPage(this.currentUser, this.currentPassword, this.currentFullName, this.currentCheckingNumber, this.currentCheckingBalance, 
                    this.currentSavingsNumber, this.currentSavingsBalance, this.currentInterestRate);
            }
            else if (selectedOption.equalsIgnoreCase("log out")){
                this.dispose();
                new loginPage();
            }
        }  
    }

    public void deposit(String userName, String depositAmount, String accountType) {
        try {
            double depositAm = Double.parseDouble(depositAmount);
            if (depositAm <= 0) {
                JOptionPane.showMessageDialog(this, "Deposit amount must be greater than $0.");
                return;
            }
            File file = new File("accounts.txt");
            Scanner fileReader = new Scanner(file);
            double currentBalance = 0.0;
            String updatedUserInfo = "";

            boolean userFound = false;
            

            while (fileReader.hasNextLine()) {
                
                String line = fileReader.nextLine();
                String[] parts = line.split(",");
                String currentUser = parts[0];
                if (parts.length == 8) {
                    if (userName.equalsIgnoreCase(currentUser)){
                        userFound = true;

                        if (accountType.equalsIgnoreCase("checking")) {
                            currentBalance = Double.parseDouble(parts[4]);
                            double newBalance = currentBalance + depositAm;
                            this.currentCheckingBalance = newBalance;
                            parts[4] = String.valueOf(newBalance);
                            this.checkingAccountBal.setText("$" + String.format("%.2f", newBalance));
                        }
                        else if (accountType.equalsIgnoreCase("savings")) {
                            currentBalance = Double.parseDouble(parts[6]);
                            double newBalance = currentBalance + depositAm;
                            this.currentSavingsBalance = newBalance;
                            parts[6] = String.valueOf(newBalance);
                            this.savingsAccBal.setText("$" + String.format("%.2f", newBalance));
                        }

                    }
                }
                updatedUserInfo += String.join(",", parts) + "\n";        
            }
            fileReader.close();

                if (!userFound) {
                    JOptionPane.showMessageDialog(this, "Error: User not found");
                    return;
                }
                try {
                FileWriter writer = new FileWriter("accounts.txt");
                writer.write(updatedUserInfo);
                writer.close();
                JOptionPane.showMessageDialog(this, "Deposit Successful!");
                }
                catch (IOException e){
                    JOptionPane.showMessageDialog(this, "There was an error updating this account.");
                }
            
        }
        catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid deposit amount.");
        }
        
        catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(this, "There was an error updating this account.");
        }
    }

    public void withdraw(String userName, String withdrawAmount, String accountType) {
        Double fixedWithdrawAmount = Double.parseDouble(withdrawAmount);
        boolean needsVerification = false;
        if (fixedWithdrawAmount <= 0) {
            JOptionPane.showMessageDialog(this, "Withdraw amount must be greater than $0.");
            return;
        }
        if (fixedWithdrawAmount >= 500) {
            needsVerification = true;
        }
        try {
            File file = new File("accounts.txt");
            Scanner fileReader = new Scanner(file);
            double currentUserBalance =  0.0;
            String updatedUserInfo = "";
            boolean userFound = false;

            while (fileReader.hasNextLine()){
                String line = fileReader.nextLine();
                String[] parts = line.split(",");
                if (parts.length == 8) {
                    if (userName.equalsIgnoreCase(parts[0])) {
                        userFound = true;
                        if (needsVerification) {
                        String verifiedPassword = JOptionPane.showInputDialog(this, "Please verify your password before making this withdraw:");
                    
                        if (!verifiedPassword.equals(parts[1])) {
                            JOptionPane.showMessageDialog(this, "Incorrect password, the withdraw is canceled.");
                            fileReader.close();
                            return;
                            }
                        }   
                        if (accountType.equalsIgnoreCase("CHECKING")) {
                            currentUserBalance = Double.parseDouble(parts[4]);
                            if (currentUserBalance >= fixedWithdrawAmount){
                                double updatedBalance = currentUserBalance - fixedWithdrawAmount;
                                this.currentCheckingBalance = updatedBalance;
                                String stringUpdatedBal = String.valueOf(updatedBalance);
                                parts[4] = stringUpdatedBal;
                                this.checkingAccountBal.setText("$" + String.format("%.2f", updatedBalance));
                            }
                            else {
                                JOptionPane.showMessageDialog(this, "You do not have sufficient funds for this withdraw.");
                                fileReader.close();
                                return;
                            }
                        }
                        else if (accountType.equalsIgnoreCase("SAVINGS")) {
                            currentUserBalance = Double.parseDouble(parts[6]);
                            if (currentUserBalance >= fixedWithdrawAmount){
                                double updatedBalance = currentUserBalance - fixedWithdrawAmount;
                                this.currentSavingsBalance = updatedBalance;
                                String stringUpdatedBal = String.valueOf(updatedBalance);
                                parts[6] = stringUpdatedBal;
                                this.savingsAccBal.setText("$" + String.format("%.2f", updatedBalance));
                            }
                            else {
                                JOptionPane.showMessageDialog(this, "You do not have sufficient funds for this withdraw.");
                                fileReader.close();
                                return;
                            }

                        }
                    }
                        

                }
                updatedUserInfo += String.join(",", parts) + "\n";
            }
            fileReader.close();

            if (!userFound) {
                JOptionPane.showMessageDialog(this, "There was an error finding this user.");
                return;
            }
            try {
                FileWriter writer = new FileWriter("accounts.txt");
                writer.write(updatedUserInfo);
                writer.close();
                JOptionPane.showMessageDialog(this, "Deposit Successful!");
            }
            catch (IOException e){
                    JOptionPane.showMessageDialog(this, "There was an error updating this account.");
                }

        }
        catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid deposit amount.");
        }
        catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(this, "There was an error updating this account.");
        }
    }

    public void transfer(String userName, String transferAmount, int transferType) {
        if (transferType ==2) {
            return;
        }
        double fixedTransferAmount = Double.parseDouble(transferAmount);
        String updatedUserInfo = "";
        if (fixedTransferAmount <= 0) {
            JOptionPane.showMessageDialog(this, "Transfer amount must be greater than 0.");
            return;
        }
        try {
            File file = new File("accounts.txt");
            Scanner fileReader = new Scanner(file);
            boolean userFound = false;
            double currentCheckingBalance = 0.0;
            double currentSavingsBalance = 0.0;
            while (fileReader.hasNextLine()){
                String line = fileReader.nextLine();
                String[] parts = line.split(",");
                if (parts.length == 8) {
                    if (userName.equals(parts[0])){ //0 = Checking -> saving | 1 = Savings -> Checking
                        userFound = true;
                        currentCheckingBalance = Double.parseDouble(parts[4]);
                        currentSavingsBalance = Double.parseDouble(parts[6]);

                        if (transferType == 0) {
                            if (currentCheckingBalance - fixedTransferAmount >= 0){
                                Double newCheckingBalance = currentCheckingBalance -  fixedTransferAmount;
                                this.currentCheckingBalance = newCheckingBalance;
                                Double newSavingsBalance = currentSavingsBalance + fixedTransferAmount;
                                this.currentSavingsBalance = newSavingsBalance;
                                parts[4] = String.valueOf(newCheckingBalance);
                                parts[6] = String.valueOf(newSavingsBalance);
                                this.checkingAccountBal.setText("$" + String.format("%.2f", newCheckingBalance));
                                this.savingsAccBal.setText("$" + String.format("%.2f", newSavingsBalance));

                            }
                            else {
                                JOptionPane.showMessageDialog(this, "You do not have sufficient funds in your checking account for this transfer.");
                                fileReader.close();
                                return;
                            }
                        }
                        else if (transferType == 1) {
                            if (currentSavingsBalance - fixedTransferAmount >= 0) {
                                Double newCheckingBalance = currentCheckingBalance +  fixedTransferAmount;
                                this.currentCheckingBalance = newCheckingBalance;
                                Double newSavingsBalance = currentSavingsBalance - fixedTransferAmount;
                                this.currentSavingsBalance = newSavingsBalance;
                                parts[4] = String.valueOf(newCheckingBalance);
                                parts[6] = String.valueOf(newSavingsBalance);
                                this.checkingAccountBal.setText("$" + String.format("%.2f", newCheckingBalance));
                                this.savingsAccBal.setText("$" + String.format("%.2f", newSavingsBalance));
                            }
                        }

                    }
                }
                updatedUserInfo += String.join(",", parts) + "\n";
            }
            fileReader.close();

            if (!userFound) {
                JOptionPane.showMessageDialog(this, "There was an error finding this user.");
                return;
            }
            try {
                FileWriter writer = new FileWriter("accounts.txt");
                writer.write(updatedUserInfo);
                writer.close();
                JOptionPane.showMessageDialog(this, "Deposit Successful!");
            }
            catch (IOException e){
                    JOptionPane.showMessageDialog(this, "There was an error updating this account.");
                }
        }
        catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid deposit amount.");
        }
        catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(this, "There was an error updating this account.");
        }
    }

    public int getTransferType(){
        String[] options = {"Checking to Savings", "Savings to Checking"};
        String transferSelection = (String) JOptionPane.showInputDialog(this, "Which account do you want to deposit to?",
                "Select Account",
                JOptionPane.QUESTION_MESSAGE,
                null, options, options[0]);
        if (transferSelection == null){
            JOptionPane.showMessageDialog(this, "Transfer Canceled.");
            return 2;
        }
        if (transferSelection.equalsIgnoreCase(options[0])){
            return 0;
        }
        else if (transferSelection.equalsIgnoreCase(options[1])){
            return 1;
        }
        else {
            return 2;
        }
            
    }
}
