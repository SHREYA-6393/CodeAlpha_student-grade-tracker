import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class StudentGradeTrackerGUI extends JFrame {

    // Colors used across the UI
    private static final Color PRIMARY = new Color(63, 81, 181);      // Indigo
    private static final Color PRIMARY_DARK = new Color(48, 63, 159);
    private static final Color BACKGROUND = new Color(245, 246, 250);
    private static final Color DANGER = new Color(211, 47, 47);
    private static final Color SUCCESS = new Color(56, 142, 60);

    private static final Font LABEL_FONT = new Font("Segoe UI", Font.PLAIN, 14);
    private static final Font FIELD_FONT = new Font("Segoe UI", Font.PLAIN, 14);

    private JTextField idField;
    private JTextField nameField;
    private JTextField rollField;
    private JTextField subjectField;
    private JTextField marksField;

    private JTable table;
    private DefaultTableModel tableModel;

    private JLabel totalLabel;
    private JLabel averageLabel;
    private JLabel highestLabel;
    private JLabel lowestLabel;

    private StudentManager manager;

    public StudentGradeTrackerGUI() {

        manager = new StudentManager();

        setTitle("Student Grade Tracker");
        setSize(950, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(BACKGROUND);

        // =========================
        // Header
        // =========================

        JLabel header = new JLabel("Student Grade Tracker", SwingConstants.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 24));
        header.setForeground(Color.WHITE);
        header.setOpaque(true);
        header.setBackground(PRIMARY);
        header.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));

        add(header, BorderLayout.NORTH);

        // =========================
        // Left side: Form + Buttons
        // =========================

        JPanel leftPanel = new JPanel(new BorderLayout(10, 10));
        leftPanel.setBackground(BACKGROUND);
        leftPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 0));

        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 12));
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(PRIMARY, 1),
                        "Student Details"),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)));

        idField = new JTextField();
        nameField = new JTextField();
        rollField = new JTextField();
        subjectField = new JTextField();
        marksField = new JTextField();

        formPanel.add(makeLabel("Student ID"));
        formPanel.add(makeField(idField));

        formPanel.add(makeLabel("Student Name"));
        formPanel.add(makeField(nameField));

        formPanel.add(makeLabel("Roll Number"));
        formPanel.add(makeField(rollField));

        formPanel.add(makeLabel("Subject"));
        formPanel.add(makeField(subjectField));

        formPanel.add(makeLabel("Marks (0 - 100)"));
        formPanel.add(makeField(marksField));

        leftPanel.add(formPanel, BorderLayout.CENTER);

        // Button panel below the form
        JPanel buttonPanel = new JPanel(new GridLayout(3, 2, 8, 8));
        buttonPanel.setBackground(BACKGROUND);

        JButton addButton = makeButton("Add", SUCCESS);
        JButton updateButton = makeButton("Update", PRIMARY);
        JButton deleteButton = makeButton("Delete", DANGER);
        JButton searchButton = makeButton("Search", PRIMARY_DARK);
        JButton clearButton = makeButton("Clear", new Color(97, 97, 97));
        JButton reportButton = makeButton("Report", new Color(230, 126, 34));

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(searchButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(reportButton);

        leftPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(leftPanel, BorderLayout.WEST);

        // =========================
        // Button Actions
        // =========================

        addButton.addActionListener(e -> addStudent());
        updateButton.addActionListener(e -> updateStudent());
        deleteButton.addActionListener(e -> deleteStudent());
        searchButton.addActionListener(e -> searchStudent());
        clearButton.addActionListener(e -> clearFields());
        reportButton.addActionListener(e -> showReport());

        // =========================
        // Table (center, gets the most space)
        // =========================

        tableModel = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // edit through the form, not the table
            }
        };

        tableModel.addColumn("ID");
        tableModel.addColumn("Name");
        tableModel.addColumn("Roll No");
        tableModel.addColumn("Subject");
        tableModel.addColumn("Marks");
        tableModel.addColumn("Grade");

        table = new JTable(tableModel);
        table.setRowHeight(28);
        table.setFont(FIELD_FONT);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setSelectionBackground(new Color(197, 202, 233));
        table.setSelectionForeground(Color.BLACK);
        table.setShowGrid(true);
        table.setGridColor(new Color(224, 224, 224));

        table.getTableHeader().setReorderingAllowed(false);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        table.getTableHeader().setBackground(PRIMARY);
        table.getTableHeader().setForeground(Color.WHITE);

        // Center the ID, Marks and Grade columns
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        table.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
        table.getColumnModel().getColumn(4).setCellRenderer(centerRenderer);
        table.getColumnModel().getColumn(5).setCellRenderer(centerRenderer);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(10, 0, 10, 10),
                BorderFactory.createLineBorder(new Color(200, 200, 200))));
        scrollPane.getViewport().setBackground(Color.WHITE);

        add(scrollPane, BorderLayout.CENTER);

        // Fill the form when a row is clicked
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
                int row = table.getSelectedRow();
                idField.setText(tableModel.getValueAt(row, 0).toString());
                nameField.setText(tableModel.getValueAt(row, 1).toString());
                rollField.setText(tableModel.getValueAt(row, 2).toString());
                subjectField.setText(tableModel.getValueAt(row, 3).toString());
                marksField.setText(tableModel.getValueAt(row, 4).toString());
            }
        });

        // =========================
        // Stats bar (bottom)
        // =========================

        JPanel statsPanel = new JPanel(new GridLayout(1, 4, 10, 0));
        statsPanel.setBackground(BACKGROUND);
        statsPanel.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));

        totalLabel = makeStatLabel("Total Students: 0");
        averageLabel = makeStatLabel("Average: -");
        highestLabel = makeStatLabel("Highest: -");
        lowestLabel = makeStatLabel("Lowest: -");

        statsPanel.add(totalLabel);
        statsPanel.add(averageLabel);
        statsPanel.add(highestLabel);
        statsPanel.add(lowestLabel);

        add(statsPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    // =========================
    // Small UI helpers
    // =========================

    private JLabel makeLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(LABEL_FONT);
        return label;
    }

    private JTextField makeField(JTextField field) {
        field.setFont(FIELD_FONT);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(189, 189, 189)),
                BorderFactory.createEmptyBorder(4, 6, 4, 6)));
        return field;
    }

    private JButton makeButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return button;
    }

    private JLabel makeStatLabel(String text) {
        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setFont(new Font("Segoe UI", Font.BOLD, 14));
        label.setOpaque(true);
        label.setBackground(Color.WHITE);
        label.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(PRIMARY, 1),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)));
        return label;
    }

    // =========================
    // Actions
    // =========================

    private void addStudent() {

        try {

            int id = Integer.parseInt(idField.getText().trim());
            String name = nameField.getText().trim();
            String roll = rollField.getText().trim();
            String subject = subjectField.getText().trim();
            double marks = Double.parseDouble(marksField.getText().trim());

            if (name.isEmpty() || roll.isEmpty() || subject.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Please fill in all fields.",
                        "Missing Data", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (marks < 0 || marks > 100) {
                JOptionPane.showMessageDialog(this,
                        "Marks must be between 0 and 100.",
                        "Invalid Marks", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (manager.idExists(id)) {
                JOptionPane.showMessageDialog(this,
                        "A student with ID " + id + " already exists.",
                        "Duplicate ID", JOptionPane.WARNING_MESSAGE);
                return;
            }

            manager.addStudent(new Student(id, name, roll, subject, marks));

            refreshTable();
            clearFields();

            JOptionPane.showMessageDialog(this, "Student added successfully.");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "ID and Marks must be valid numbers.",
                    "Invalid Input", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateStudent() {

        try {

            int id = Integer.parseInt(idField.getText().trim());
            double marks = Double.parseDouble(marksField.getText().trim());

            if (marks < 0 || marks > 100) {
                JOptionPane.showMessageDialog(this,
                        "Marks must be between 0 and 100.",
                        "Invalid Marks", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (!manager.idExists(id)) {
                JOptionPane.showMessageDialog(this,
                        "No student found with ID " + id + ".",
                        "Not Found", JOptionPane.WARNING_MESSAGE);
                return;
            }

            manager.updateStudent(
                    id,
                    nameField.getText().trim(),
                    rollField.getText().trim(),
                    subjectField.getText().trim(),
                    marks);

            refreshTable();

            JOptionPane.showMessageDialog(this, "Student updated.");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "ID and Marks must be valid numbers.",
                    "Invalid Input", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteStudent() {

        try {

            int id = Integer.parseInt(idField.getText().trim());

            if (!manager.idExists(id)) {
                JOptionPane.showMessageDialog(this,
                        "No student found with ID " + id + ".",
                        "Not Found", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int choice = JOptionPane.showConfirmDialog(this,
                    "Delete student with ID " + id + "?",
                    "Confirm Delete", JOptionPane.YES_NO_OPTION);

            if (choice != JOptionPane.YES_OPTION) {
                return;
            }

            manager.deleteStudent(id);

            refreshTable();
            clearFields();

            JOptionPane.showMessageDialog(this, "Student deleted.");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Please enter a valid ID.",
                    "Invalid Input", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void searchStudent() {

        try {

            int id = Integer.parseInt(idField.getText().trim());

            Student student = manager.searchStudent(id);

            if (student != null) {
                nameField.setText(student.getName());
                rollField.setText(student.getRollNo());
                subjectField.setText(student.getSubject());
                marksField.setText(String.valueOf(student.getMarks()));
            } else {
                JOptionPane.showMessageDialog(this,
                        "No student found with ID " + id + ".",
                        "Not Found", JOptionPane.WARNING_MESSAGE);
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Please enter a valid ID.",
                    "Invalid Input", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Summary report of all students (assignment requirement)
    private void showReport() {

        if (manager.getStudents().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "No students added yet.",
                    "Report", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        StringBuilder report = new StringBuilder();

        report.append(String.format("%-6s %-20s %-12s %-15s %-8s %-6s%n",
                "ID", "Name", "Roll No", "Subject", "Marks", "Grade"));
        report.append("-".repeat(70)).append(System.lineSeparator());

        for (Student s : manager.getStudents()) {
            report.append(String.format("%-6d %-20s %-12s %-15s %-8.1f %-6s%n",
                    s.getId(), s.getName(), s.getRollNo(),
                    s.getSubject(), s.getMarks(), s.getGrade()));
        }

        Student top = manager.getTopStudent();
        Student low = manager.getLowestStudent();

        report.append("-".repeat(70)).append(System.lineSeparator());
        report.append(String.format("Total Students : %d%n", manager.getStudents().size()));
        report.append(String.format("Average Marks  : %.2f%n", manager.getAverageMarks()));
        report.append(String.format("Highest Marks  : %.1f (%s)%n", top.getMarks(), top.getName()));
        report.append(String.format("Lowest Marks   : %.1f (%s)%n", low.getMarks(), low.getName()));

        JTextArea textArea = new JTextArea(report.toString());
        textArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        textArea.setEditable(false);

        JScrollPane pane = new JScrollPane(textArea);
        pane.setPreferredSize(new Dimension(650, 400));

        JOptionPane.showMessageDialog(this, pane,
                "Summary Report", JOptionPane.INFORMATION_MESSAGE);
    }

    private void refreshTable() {

        tableModel.setRowCount(0);

        for (Student student : manager.getStudents()) {
            tableModel.addRow(new Object[] {
                    student.getId(),
                    student.getName(),
                    student.getRollNo(),
                    student.getSubject(),
                    student.getMarks(),
                    student.getGrade()
            });
        }

        updateStats();
    }

    private void updateStats() {

        int total = manager.getStudents().size();
        totalLabel.setText("Total Students: " + total);

        if (total == 0) {
            averageLabel.setText("Average: -");
            highestLabel.setText("Highest: -");
            lowestLabel.setText("Lowest: -");
            return;
        }

        Student top = manager.getTopStudent();
        Student low = manager.getLowestStudent();

        averageLabel.setText(String.format("Average: %.2f", manager.getAverageMarks()));
        highestLabel.setText(String.format("Highest: %.1f (%s)", top.getMarks(), top.getName()));
        lowestLabel.setText(String.format("Lowest: %.1f (%s)", low.getMarks(), low.getName()));
    }

    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        rollField.setText("");
        subjectField.setText("");
        marksField.setText("");
        table.clearSelection();
    }
}
