import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Set;

public class StudentGUI extends JFrame {

    // Create the student Set object
    private StudentSet studentSet = new StudentSet();

    // GUI's components
    private JTable studentTable;
    private DefaultTableModel tableModel;

    private JTextField rollnoField;
    private JTextField nameField;
    private JTextField addressField;

    private JLabel statusLabel;
    private JLabel countLabel;

    // Track the current student display order
    private String currentOrder = "Original";

    // GUI constructor
    public StudentGUI() {

        // Create the main application window
        setTitle("CSC372 - Student Management System");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Create the visual heading
        JLabel titleLabel = new JLabel(
                "Student Management System", SwingConstants.CENTER);

        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));

        // Create the sorting buttons
        JButton originalButton = new JButton("Original Order");
        JButton nameButton = new JButton("Sort by Name");
        JButton rollnoButton = new JButton("Sort by Roll Number");

        JPanel sortPanel = new JPanel(new FlowLayout());

        sortPanel.add(originalButton);
        sortPanel.add(nameButton);
        sortPanel.add(rollnoButton);

        // Create the top panel
        JPanel topPanel = new JPanel(new BorderLayout());

        topPanel.add(titleLabel, BorderLayout.NORTH);
        topPanel.add(sortPanel, BorderLayout.CENTER);

        add(topPanel, BorderLayout.NORTH);

        // Create the student table
        String[] columns = {"Roll Number", "Student Name", "Address"};

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        studentTable = new JTable(tableModel);

        studentTable.setRowHeight(25);
        studentTable.setFillsViewportHeight(true);
        studentTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scrollPane = new JScrollPane(studentTable);

        add(scrollPane, BorderLayout.CENTER);

        // Create student input fields
        rollnoField = new JTextField(8);
        nameField = new JTextField(18);
        addressField = new JTextField(20);

        JPanel inputPanel = new JPanel(new FlowLayout());

        inputPanel.add(new JLabel("Roll Number:"));
        inputPanel.add(rollnoField);

        inputPanel.add(new JLabel("Name:"));
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Address:"));
        inputPanel.add(addressField);

        // Create student management buttons
        JButton addButton = new JButton("Add Student");
        JButton removeButton = new JButton("Remove Student");
        JButton clearButton = new JButton("Clear Fields");
        JButton exitButton = new JButton("Exit Program");

        JPanel buttonPanel = new JPanel(new FlowLayout());

        buttonPanel.add(addButton);
        buttonPanel.add(removeButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(exitButton);

        // Create status and student count labels
        statusLabel = new JLabel("Displaying students in original order.");
        countLabel = new JLabel("Total Students: 10");

        JPanel statusPanel = new JPanel(new BorderLayout(10, 5));

        statusPanel.add(statusLabel, BorderLayout.CENTER);
        statusPanel.add(countLabel, BorderLayout.EAST);

        // Create the bottom panel
        JPanel bottomPanel = new JPanel(new BorderLayout());

        bottomPanel.setBorder(
                BorderFactory.createEmptyBorder(5, 10, 10, 10));

        bottomPanel.add(inputPanel, BorderLayout.NORTH);
        bottomPanel.add(buttonPanel, BorderLayout.CENTER);
        bottomPanel.add(statusPanel, BorderLayout.SOUTH);

        add(bottomPanel, BorderLayout.SOUTH);

        // Original order button
        originalButton.addActionListener(e -> {

            currentOrder = "Original";
            refreshTable();

            statusLabel.setText(
                    "Displaying students in original order.");
        });

        // Sort by name button
        nameButton.addActionListener(e -> {

            currentOrder = "Name";
            refreshTable();

            statusLabel.setText(
                    "Students sorted alphabetically by name.");
        });

        // Sort by roll number button
        rollnoButton.addActionListener(e -> {

            currentOrder = "Roll Number";
            refreshTable();

            statusLabel.setText(
                    "Students sorted numerically by roll number.");
        });

        // Student management button actions
        addButton.addActionListener(e -> addStudent());

        removeButton.addActionListener(e -> removeStudent());

        clearButton.addActionListener(e -> {

            clearFields();
            statusLabel.setText("Input fields cleared.");
        });

        exitButton.addActionListener(e -> System.exit(0));

        // Allow users to select a student from the table
        studentTable.getSelectionModel()
                .addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {

                int selectedRow = studentTable.getSelectedRow();

                if (selectedRow != -1) {

                    rollnoField.setText(
                            tableModel.getValueAt(
                                    selectedRow, 0).toString());

                    nameField.setText(
                            tableModel.getValueAt(
                                    selectedRow, 1).toString());

                    addressField.setText(
                            tableModel.getValueAt(
                                    selectedRow, 2).toString());
                }
            }
        });

        // Display the original student records
        refreshTable();
    }

    // Refresh the student table based on the selected order
    private void refreshTable() {

        Set<Student> displayedStudents;

        if (currentOrder.equals("Name")) {

            displayedStudents = studentSet.sortByName();

        } else if (currentOrder.equals("Roll Number")) {

            displayedStudents = studentSet.sortByRollno();

        } else {

            displayedStudents = studentSet.getStudents();
        }

        // Clear the current table rows
        tableModel.setRowCount(0);

        // Display each student object
        for (Student student : displayedStudents) {

            tableModel.addRow(new Object[] {
                    student.getRollno(),
                    student.getName(),
                    student.getAddress()
            });
        }

        // Update the total student count
        countLabel.setText(
                "Total Students: " + studentSet.getStudentCount());
    }

    // Add a new student
    private void addStudent() {

        try {

            int rollno = Integer.parseInt(
                    rollnoField.getText().trim());

            String name = nameField.getText().trim();
            String address = addressField.getText().trim();

            // Validate the student's information
            if (rollno <= 0 || name.isEmpty() || address.isEmpty()) {

                statusLabel.setText(
                        "Error: Enter valid information in all fields.");

                return;
            }

            // Attempt to add the student
            if (studentSet.addStudent(rollno, name, address)) {

                refreshTable();
                clearFields();

                statusLabel.setText("Student successfully added.");

            } else {

                statusLabel.setText(
                        "Error: Student roll number already exists.");
            }

        } catch (NumberFormatException e) {

            statusLabel.setText(
                    "Error: Roll number must be a valid integer.");
        }
    }

    // Remove an existing student
    private void removeStudent() {

        try {

            int rollno = Integer.parseInt(
                    rollnoField.getText().trim());

            if (studentSet.removeStudent(rollno)) {

                refreshTable();
                clearFields();

                statusLabel.setText("Student successfully removed.");

            } else {

                statusLabel.setText(
                        "Error: Student roll number not found.");
            }

        } catch (NumberFormatException e) {

            statusLabel.setText(
                    "Error: Enter a valid student roll number.");
        }
    }

    // Clear the student input fields
    private void clearFields() {

        studentTable.clearSelection();

        rollnoField.setText("");
        nameField.setText("");
        addressField.setText("");
    }

    // Main method
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            StudentGUI gui = new StudentGUI();

            gui.setVisible(true);
        });
    }
}