package FinalProject;

import FinalProject.BankHomePage;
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

public class AccountPage extends JFrame implements ActionListener {

    private JLabel currentPasswordLabel; 
    private JButton changePasswordButton;
    private JButton changeUsernameButton;
    private JLabel currentUsernameLabel;
    private JComboBox<String> menuDropdown;

    private String currentUser;
    private String currentPassword;
    private String currentFullName;
    private String currentCheckingNumber;
    private double currentCheckingBalance;
    private String currentSavingsNumber;
    private double currentSavingsBalance;
    private double currentInterestRate;

    public AccountPage(String userName, String password, String fullName, String checkingNumber, 
        double checkingBalance, String savingsNumber, double savingsBalance, double interestRate){
        
        this.currentUser = userName;
        this.currentPassword = password;
        this.currentFullName = fullName;
        this.currentCheckingNumber = checkingNumber;
        this.currentCheckingBalance = checkingBalance;
        this.currentSavingsNumber = savingsNumber;
        this.currentSavingsBalance = savingsBalance;
        this.currentInterestRate = interestRate;

        this.setTitle("Account Page");
        this.setSize(800,600);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());
        
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));

        JLabel nameLabel = new JLabel("Username: ");
        nameLabel.setFont(new Font("Arial", Font.BOLD, 28));
        this.currentUsernameLabel = new JLabel(userName);
        this.currentUsernameLabel.setFont(new Font("Arial", Font.BOLD, 28));
        JLabel passwordLabel = new JLabel("Password: ");
        passwordLabel.setFont(new Font("Arial", Font.BOLD, 28));
        this.currentPasswordLabel = new JLabel(password);
        this.currentPasswordLabel.setFont(new Font("Arial", Font.BOLD, 28));

        nameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.currentUsernameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        passwordLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.currentPasswordLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        this.changePassword = new JButton("Change Password");
        this.changePassword.addActionListener(this);

        infoPanel.add(nameLabel);
        infoPanel.add(Box.createVerticalStrut(15));
        infoPanel.add(this.currentUsernameLabel);
        infoPanel.add(Box.createVerticalStrut(30));
        infoPanel.add(passwordLabel);
        infoPanel.add(Box.createVerticalStrut(15));
        infoPanel.add(this.currentPasswordLabel);

        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        leftPanel.add(infoPanel, BorderLayout.NORTH);

        JPanel optionsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        String[] selections = {"", "Home Page", "Log Out"};
        this.menuDropdown = new JComboBox<>(selections);
        this.menuDropdown.addActionListener(this);

        optionsPanel.add(menuDropdown);

        JPanel bottomPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(20, 75, 20, 75));

        this.changePasswordButton = new JButton("Change Password");
        this.changeUsernameButton = new JButton("Change Username");

        this.changeUsernameButton.addActionListener(this);
        this.changePasswordButton.addActionListener(this);

        bottomPanel.add(this.changeUsernameButton);
        bottomPanel.add(this.changePasswordButton);

        mainPanel.add(bottomPanel, BorderLayout.SOUTH);
        mainPanel.add(leftPanel, BorderLayout.WEST);
        mainPanel.add(optionsPanel, BorderLayout.NORTH);

        this.add(mainPanel);
        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == this.menuDropdown) {
            String selectedOption = (String) this.menuDropdown.getSelectedItem();
            if (selectedOption.equalsIgnoreCase("HOME PAGE")){
                this.dispose();
                new BankHomePage(this.currentUser, this.currentPassword, this.currentFullName, this.currentCheckingNumber, this.currentCheckingBalance, this.currentSavingsNumber, this.currentSavingsBalance, this.currentInterestRate);
            }
            else if (selectedOption.equalsIgnoreCase("LOG OUT")){
                this.dispose();
                new loginPage();
            }
        }
        if (e.getSource() == this.changeUsernameButton) {
            changeUsername();
        }
        if (e.getSource() == this.changePasswordButton) {
            changePassword();
        }
        
    }
    public void changeUsername() {
        String newUsername = JOptionPane.showInputDialog("Enter your new username: ");
        if (newUsername == null){
            return;
        }
        String updatedUserInfo = "";
        boolean userFound = false;

        loginPage usernameTest = new loginPage();
        if (!usernameTest.checkDuplicateUsername(newUsername)) {
            try{
                File file = new File("accounts.txt");
                Scanner fileReader = new Scanner(file);

                while (fileReader.hasNextLine()) {
                    String line = fileReader.nextLine();
                    String[] parts = line.split(",");
                    if (parts.length == 8) {
                        if (this.currentUser.equalsIgnoreCase(parts[0])){
                            userFound = true;
                            parts[0] = newUsername;
                            this.currentUsernameLabel.setText(newUsername);
                            this.currentUser = newUsername;
                        }
                    }
                    updatedUserInfo += String.join(",", parts) + "\n";  
                }
                fileReader.close();

                if (!userFound) {
                    JOptionPane.showMessageDialog(this, "User could not be found.");
                    return;
                }
                try {
                    FileWrite write = new FileWriter("accounts.txt");
                    writer.write(updatedUserInfo);
                    writer.close();
                    JOptionPane.showMessageDialog(this, "Username changed successfully.");
                }
                catch (IOException e) {
                    JOptionPane.ShowMessageDialog(this, "There was an error changing this username.");
                }
                
            }
            catch (FileNotFoundException e) {
                JOptionPane.showMessageDialog(this, "There was an error changing this username.");
            }
            
        }
        else {
            JOptionPane.showMessageDialog(this, "Username is already in use.");
        }
    }
    public void changePassword() {
        String newPassword = JOptionPane.showInputDialog("Enter new password:");
        String updatedUserInfo = "";
        boolean userFound = false;
        if (newPassword = null) {
            return;
        }
        try {
            File file = new File("accounts.txt");
            Scanner fileReader = new Scanner(file);
            while (fileReader.hasNextLine()) {
                String line = fineReader.nextLine();
                String[] parts = line.split(",");
                if (parts.length == 8) {
                    if (this.currentUser.equalsIgnoreCase(parts[0])){
                        userFound = true;
                        parts[1] = newPassword;
                        this.currentPasswordLabel.setText(newPassword);
                        this.currentPassword = newPassword;
                    }
                }
                updatedUserInfo += Sting.join(",", parts) + "\n";
            }
            fileReader.close();
            if (!userFound) {
                JOptionPane.showMessageDialog(this, "There was an error changing the password.");
                return;
            }
            try {
                FileWriter writer = new FileWriter("accounts.txt");
                writer.write(updatedUserInfo);
                writer.close();
                JOptionPane.showMessageDialog(this, "Password updated successfully.");
            }
            catch (IOException e) {
                JOptionPane.showMessageDialog(this, "There was an error changing the password.");
            }
        }
        catch (FileNotFoundException e){
            JOptionPane.showMessageDialog(this, "There was an error changing the password.");
        }
    }
}
