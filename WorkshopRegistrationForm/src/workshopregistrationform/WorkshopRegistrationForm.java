
package workshopregistrationform;
import javax.swing.*;
import java.awt.*;

public class WorkshopRegistrationForm extends JFrame {

    private JTextField nameField;
    private JComboBox<String> workshopBox;
    private JRadioButton morningButton;
    private JRadioButton afternoonButton;
    private JCheckBox materialCheckBox;
    private JLabel totalLabel;
    private JLabel warningLabel;
    private JTextArea summaryArea;

    public WorkshopRegistrationForm() {

        setTitle("Workshop Registration");
        setSize(700, 420);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel formPanel = new JPanel(new GridLayout(6, 2, 10, 10));

        nameField = new JTextField();

        String[] workshops = {
                "Select workshop",
                "Robotics - 150 TL",
                "Design - 100 TL",
                "Coding - 120 TL"
        };

        workshopBox = new JComboBox<>(workshops);

        morningButton = new JRadioButton("Morning");
        afternoonButton = new JRadioButton("Afternoon");

        ButtonGroup sessionGroup = new ButtonGroup();
        sessionGroup.add(morningButton);
        sessionGroup.add(afternoonButton);

        JPanel sessionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        sessionPanel.add(morningButton);
        sessionPanel.add(afternoonButton);

        materialCheckBox = new JCheckBox("Materials kit (+30 TL)");

        totalLabel = new JLabel("0 TL");

        warningLabel = new JLabel(" ");
        warningLabel.setForeground(Color.RED);

        JButton confirmButton = new JButton("Confirm");
        JButton clearButton = new JButton("Clear");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(confirmButton);
        buttonPanel.add(clearButton);

        formPanel.add(new JLabel("Participant name"));
        formPanel.add(nameField);

        formPanel.add(new JLabel("Workshop"));
        formPanel.add(workshopBox);

        formPanel.add(new JLabel("Session"));
        formPanel.add(sessionPanel);

        formPanel.add(new JLabel("Optional materials"));
        formPanel.add(materialCheckBox);

        formPanel.add(new JLabel("Total fee"));
        formPanel.add(totalLabel);

        formPanel.add(warningLabel);
        formPanel.add(buttonPanel);

        summaryArea = new JTextArea();
        summaryArea.setEditable(false);
        summaryArea.setBorder(BorderFactory.createTitledBorder("Registration summary"));

        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(new JScrollPane(summaryArea), BorderLayout.EAST);

        add(mainPanel);

        workshopBox.addActionListener(e -> updateTotal());

        materialCheckBox.addActionListener(e -> updateTotal());

        confirmButton.addActionListener(e -> {

            String name = nameField.getText().trim();

            if (name.isEmpty()) {
                warningLabel.setText("Enter participant name.");
                return;
            }

            if (workshopBox.getSelectedIndex() == 0) {
                warningLabel.setText("Select a workshop.");
                return;
            }

            if (!morningButton.isSelected() && !afternoonButton.isSelected()) {
                warningLabel.setText("Select a session.");
                return;
            }

            warningLabel.setText(" ");

            String workshop;

            if (workshopBox.getSelectedIndex() == 1) {
                workshop = "Robotics";
            } else if (workshopBox.getSelectedIndex() == 2) {
                workshop = "Design";
            } else {
                workshop = "Coding";
            }

            String session;

            if (morningButton.isSelected()) {
                session = "Morning";
            } else {
                session = "Afternoon";
            }

            String kit;

            if (materialCheckBox.isSelected()) {
                kit = "Yes";
            } else {
                kit = "No";
            }

            summaryArea.setText(
                    "Name: " + name +
                    "\nWorkshop: " + workshop +
                    "\nSession: " + session +
                    "\nMaterials kit: " + kit +
                    "\nTotal fee: " + totalLabel.getText()
            );
        });

        clearButton.addActionListener(e -> {

            nameField.setText("");
            workshopBox.setSelectedIndex(0);

            sessionGroup.clearSelection();

            materialCheckBox.setSelected(false);

            totalLabel.setText("0 TL");

            warningLabel.setText(" ");

            summaryArea.setText("");
        });

        setVisible(true);
    }

    private void updateTotal() {

        int total = 0;

        if (workshopBox.getSelectedIndex() == 1) {
            total = 150;
        } else if (workshopBox.getSelectedIndex() == 2) {
            total = 100;
        } else if (workshopBox.getSelectedIndex() == 3) {
            total = 120;
        }

        if (materialCheckBox.isSelected() && total > 0) {
            total += 30;
        }

        totalLabel.setText(total + " TL");
    }

    public static void main(String[] args) {
        new WorkshopRegistrationForm();
    }
}