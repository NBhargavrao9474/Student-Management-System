import java.awt.*;
import java.io.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class STM2 {

    private static final String FILE_NAME = "student_data.txt";
    // FIX 1: Use pipe as delimiter — commas can appear in names/emails and break split()
    private static final String DELIMITER = "|";
    private static final String SPLIT_REGEX = "\\|";

    public static void main(String[] args) {

        // --- 1. GUI Setup ---
        JFrame frame = new JFrame("STUDENT MANAGEMENT SYSTEM");
        frame.setSize(800, 620);
        frame.setLayout(null);
        frame.getContentPane().setBackground(new Color(240, 240, 240));
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel label = new JLabel("STUDENT MANAGEMENT SYSTEM", SwingConstants.CENTER);
        label.setFont(new Font("Comic Sans MS", Font.BOLD, 26));
        label.setBounds(0, 30, 800, 50);
        frame.add(label);

        int labelX = 50, fieldX = 200, startY = 100, yGap = 40, width = 200, height = 25;

        // --- 2. Input Fields ---
        JLabel nameLabel = new JLabel("Student Name");
        nameLabel.setBounds(labelX, startY, 120, height);
        frame.add(nameLabel);
        JTextField nameField = new JTextField();
        nameField.setBounds(fieldX, startY, width, height);
        frame.add(nameField);

        JLabel idLabel = new JLabel("Student ID");
        idLabel.setBounds(labelX, startY + yGap, 120, height);
        frame.add(idLabel);
        JTextField idField = new JTextField();
        idField.setBounds(fieldX, startY + yGap, width, height);
        frame.add(idField);

        JLabel studentGrade = new JLabel("Student Grade");
        studentGrade.setBounds(labelX, startY + yGap * 2, 120, height);
        frame.add(studentGrade);
        JTextField gradeField = new JTextField();
        gradeField.setBounds(fieldX, startY + 2 * yGap, width, height);
        frame.add(gradeField);

        JLabel dobLabel = new JLabel("Date-of-Birth");
        dobLabel.setBounds(labelX, startY + 3 * yGap, 120, height);
        frame.add(dobLabel);
        JTextField dobField = new JTextField();
        dobField.setBounds(fieldX, startY + 3 * yGap, width, height);
        frame.add(dobField);

        JLabel genderLabel = new JLabel("Gender");
        genderLabel.setBounds(labelX, startY + 4 * yGap, 120, height);
        frame.add(genderLabel);

        ButtonGroup genderGroup = new ButtonGroup();
        JRadioButton maleBtn = new JRadioButton("Male", true);
        maleBtn.setBounds(fieldX, startY + 4 * yGap, 60, height);
        maleBtn.setBackground(new Color(240, 240, 240));
        frame.add(maleBtn);
        genderGroup.add(maleBtn);

        JRadioButton femaleBtn = new JRadioButton("Female", false);
        femaleBtn.setBounds(fieldX + 80, startY + 4 * yGap, 80, height);
        femaleBtn.setBackground(new Color(240, 240, 240));
        frame.add(femaleBtn);
        genderGroup.add(femaleBtn);

        JLabel contactLabel = new JLabel("Contact Number");
        contactLabel.setBounds(labelX, startY + 5 * yGap, 120, height);
        frame.add(contactLabel);
        JTextField contactField = new JTextField();
        contactField.setBounds(fieldX, startY + 5 * yGap, width, height);
        frame.add(contactField);

        JLabel emailLabel = new JLabel("Email");
        emailLabel.setBounds(labelX, startY + 6 * yGap, 120, height);
        frame.add(emailLabel);
        JTextField emailField = new JTextField();
        emailField.setBounds(fieldX, startY + 6 * yGap, width, height);
        frame.add(emailField);

        // --- 3. Buttons ---
        int btnX = 500, btnY = 140;

        JButton addBtn = new JButton("Add Student");
        addBtn.setBounds(btnX, btnY, 150, 30);
        frame.add(addBtn);

        JButton resetBtn = new JButton("Reset Form");
        resetBtn.setBounds(btnX, btnY + 60, 150, 30);
        frame.add(resetBtn);

        JButton deleteBtn = new JButton("Delete Selected");
        deleteBtn.setBounds(btnX, btnY + 120, 150, 30);
        frame.add(deleteBtn);

        JTextField searchField = new JTextField();
        searchField.setBounds(50, 400, 250, 25);
        frame.add(searchField);

        JButton searchBtn = new JButton("Search by ID");
        searchBtn.setBounds(310, 400, 120, 25);
        frame.add(searchBtn);

        // --- 4. Data Table ---
        String[] columns = {"Student Name", "Student ID", "Grade", "DOB", "Gender", "Contact", "Email"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            // FIX 2: Make table cells non-editable — users shouldn't edit directly in the table
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable table = new JTable(model);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(50, 440, 700, 130);
        frame.add(scrollPane);

        // --- 5. Load existing data from file on startup ---
        loadDataFromFile(model);

        // --- 6. Action Listeners ---

        // FIX 3: Define reset logic as a plain Runnable so both the button
        //         AND the add-button can call it without doClick() timing issues
        Runnable resetForm = () -> {
            nameField.setText("");
            idField.setText("");
            gradeField.setText("");
            dobField.setText("");
            contactField.setText("");
            emailField.setText("");
            maleBtn.setSelected(true);
        };

        // RESET BUTTON
        resetBtn.addActionListener(e -> resetForm.run());

        // ADD BUTTON
        addBtn.addActionListener(e -> {
            String name    = nameField.getText().trim();
            String id      = idField.getText().trim();
            String grade   = gradeField.getText().trim();
            String dob     = dobField.getText().trim();
            String gender  = maleBtn.isSelected() ? "Male" : "Female";
            String contact = contactField.getText().trim();
            String email   = emailField.getText().trim();

            // Validation: all fields must be filled
            if (name.isEmpty() || id.isEmpty() || grade.isEmpty() ||
                dob.isEmpty() || contact.isEmpty() || email.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // FIX 4: Validate that contact is numeric only
            if (!contact.matches("\\d+")) {
                JOptionPane.showMessageDialog(frame, "Contact number must contain digits only!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // FIX 5: Basic email format check
            if (!email.contains("@") || !email.contains(".")) {
                JOptionPane.showMessageDialog(frame, "Please enter a valid email address!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Duplicate ID check
            for (int i = 0; i < model.getRowCount(); i++) {
                if (model.getValueAt(i, 1).toString().equalsIgnoreCase(id)) {
                    JOptionPane.showMessageDialog(frame, "Student ID already exists!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }

            // Add row to table
            model.addRow(new Object[]{name, id, grade, dob, gender, contact, email});

            // Save updated table to file
            saveDataToFile(model);

            JOptionPane.showMessageDialog(frame, "Student Added Successfully!");

            // FIX 3 continued: Call resetForm directly instead of doClick()
            resetForm.run();
        });

        // DELETE BUTTON
        deleteBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(frame, "Please select a row from the table to delete.", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int confirm = JOptionPane.showConfirmDialog(frame,
                "Are you sure you want to delete this record?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                model.removeRow(row);
                saveDataToFile(model);
                JOptionPane.showMessageDialog(frame, "Record Deleted Successfully!");
            }
        });

        // SEARCH BUTTON
        searchBtn.addActionListener(e -> {
            String searchId = searchField.getText().trim();
            if (searchId.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please enter a Student ID to search.", "Input Required", JOptionPane.WARNING_MESSAGE);
                return;
            }

            boolean found = false;
            for (int i = 0; i < model.getRowCount(); i++) {
                // FIX 6: Case-insensitive ID search for better usability
                if (model.getValueAt(i, 1).toString().equalsIgnoreCase(searchId)) {
                    table.setRowSelectionInterval(i, i);
                    table.scrollRectToVisible(table.getCellRect(i, 0, true));
                    found = true;
                    break;
                }
            }

            if (!found) {
                JOptionPane.showMessageDialog(frame, "No student found with ID: " + searchId,
                    "Not Found", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        frame.setVisible(true);
    }

    // --- File I/O Helper Methods ---

    private static void loadDataFromFile(DefaultTableModel model) {
        File file = new File(FILE_NAME);
        if (!file.exists()) return; // No file yet — first run, nothing to load

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue; // Skip blank lines
                // FIX 1: Split on pipe instead of comma
                String[] data = line.split(SPLIT_REGEX, -1);
                if (data.length == 7) {
                    model.addRow(data);
                } else {
                    // FIX 7: Log malformed lines instead of silently ignoring
                    System.out.println("Skipping malformed line (expected 7 fields, got " + data.length + "): " + line);
                }
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null,
                "Error loading student data: " + ex.getMessage(), "File Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static void saveDataToFile(DefaultTableModel model) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (int i = 0; i < model.getRowCount(); i++) {
                StringBuilder sb = new StringBuilder();
                for (int j = 0; j < model.getColumnCount(); j++) {
                    sb.append(model.getValueAt(i, j));
                    if (j < model.getColumnCount() - 1) {
                        sb.append(DELIMITER); // FIX 1: Use pipe delimiter
                    }
                }
                pw.println(sb.toString());
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null,
                "Error saving student data: " + ex.getMessage(), "File Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}