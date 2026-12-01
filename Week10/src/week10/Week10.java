
package week10;


import javax.swing.*;
import java.awt.*;

public class Week10 extends JFrame {

    JTextField nameField;
    JComboBox<String> workshopBox;

    JRadioButton morningButton;
    JRadioButton afternoonButton;
    ButtonGroup sessionGroup;

    JCheckBox materialsBox;

    JLabel totalLabel;
    JLabel warningLabel;

    JTextArea summaryArea;

    JButton confirmButton;
    JButton clearButton;

    public Week10() {

        setTitle("Workshop Registration");
        setSize(500, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        // Participant Name
        JLabel nameLabel = new JLabel("Participant Name:");
        nameLabel.setBounds(30, 30, 130, 25);
        add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(170, 30, 250, 25);
        add(nameField);

        // Workshop
        JLabel workshopLabel = new JLabel("Workshop:");
        workshopLabel.setBounds(30, 75, 130, 25);
        add(workshopLabel);

        String[] workshops = {
            "Select Workshop",
            "Robotics",
            "Design",
            "Coding"
        };

        workshopBox = new JComboBox<>(workshops);
        workshopBox.setSelectedIndex(0);
        workshopBox.setBounds(170, 75, 250, 25);
        add(workshopBox);

        // Session
        JLabel sessionLabel = new JLabel("Session:");
        sessionLabel.setBounds(30, 120, 130, 25);
        add(sessionLabel);

        morningButton = new JRadioButton("Morning");
        morningButton.setBounds(170, 120, 100, 25);
        add(morningButton);

        afternoonButton = new JRadioButton("Afternoon");
        afternoonButton.setBounds(280, 120, 120, 25);
        add(afternoonButton);

        sessionGroup = new ButtonGroup();
        sessionGroup.add(morningButton);
        sessionGroup.add(afternoonButton);

        // Optional Materials
        materialsBox = new JCheckBox("Materials kit (+30 TL)");
        materialsBox.setBounds(170, 165, 200, 25);
        add(materialsBox);

        // Total Fee
        JLabel feeLabel = new JLabel("Total Fee:");
        feeLabel.setBounds(30, 210, 130, 25);
        add(feeLabel);

        totalLabel = new JLabel("0 TL");
        totalLabel.setBounds(170, 210, 150, 25);
        add(totalLabel);

        // Warning
        warningLabel = new JLabel("");
        warningLabel.setForeground(Color.RED);
        warningLabel.setBounds(30, 250, 400, 25);
        add(warningLabel);

        // Buttons
        confirmButton = new JButton("Confirm");
        confirmButton.setBounds(100, 290, 120, 30);
        add(confirmButton);

        clearButton = new JButton("Clear");
        clearButton.setBounds(250, 290, 120, 30);
        add(clearButton);

        // Summary
        JLabel summaryLabel = new JLabel("Registration Summary:");
        summaryLabel.setBounds(30, 340, 200, 25);
        add(summaryLabel);

        summaryArea = new JTextArea();
        summaryArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(summaryArea);
        scrollPane.setBounds(30, 370, 400, 150);
        add(scrollPane);

        // Listeners
        workshopBox.addActionListener(e -> calculateFee());

        materialsBox.addActionListener(e -> calculateFee());

        confirmButton.addActionListener(e -> confirmRegistration());

        clearButton.addActionListener(e -> clearForm());

        setLocationRelativeTo(null);
        setVisible(true);
    }

    // Calculate Total Fee
    public void calculateFee() {

        int total = 0;

        int selectedWorkshop = workshopBox.getSelectedIndex();

        if (selectedWorkshop == 1) {
            total = 150;
        } else if (selectedWorkshop == 2) {
            total = 100;
        } else if (selectedWorkshop == 3) {
            total = 120;
        }

        if (selectedWorkshop != 0 && materialsBox.isSelected()) {
            total += 30;
        }

        totalLabel.setText(total + " TL");
    }

    // Confirm Registration
    public void confirmRegistration() {

        String name = nameField.getText().trim();

        if (name.isEmpty()) {
            warningLabel.setText("Enter participant name.");
            return;
        }

        if (workshopBox.getSelectedIndex() == 0) {
            warningLabel.setText("Select a workshop.");
            return;
        }

        if (!morningButton.isSelected()
                && !afternoonButton.isSelected()) {

            warningLabel.setText("Select a session.");
            return;
        }

        String workshop = workshopBox.getSelectedItem().toString();

        String session;

        if (morningButton.isSelected()) {
            session = "Morning";
        } else {
            session = "Afternoon";
        }

        String kit;

        if (materialsBox.isSelected()) {
            kit = "Yes";
        } else {
            kit = "No";
        }

        String total = totalLabel.getText();

        warningLabel.setText("");

        summaryArea.setText(
            "Name: " + name + "\n"
            + "Workshop: " + workshop + "\n"
            + "Session: " + session + "\n"
            + "Materials kit: " + kit + "\n"
            + "Total fee: " + total
        );
    }

    // Clear Form
    public void clearForm() {

        nameField.setText("");

        workshopBox.setSelectedIndex(0);

        sessionGroup.clearSelection();

        materialsBox.setSelected(false);

        warningLabel.setText("");

        summaryArea.setText("");

        totalLabel.setText("0 TL");
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new Week10();
        });
    }
}

    

