import java.awt.*;
import javax.swing.*;

public class StudentMSystem {
    public static void main(String[] args) {
        
        JFrame frame = new JFrame("STUDENT MANAGEMENT SYSTEM");
        frame.setSize(800, 600);
        frame.setLayout(null);
        
        frame.getContentPane().setBackground(new Color(240, 240, 240));
        
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        JLabel label = new JLabel("STUDENT MANAGEMENT SYSTEM", SwingConstants.CENTER);
        label.setFont(new Font("Comic Sans MS", Font.PLAIN, 26));
        label.setBounds(0, 40, 800, 50);
        frame.add(label);
        
        int labelX = 50, fieldX = 200, startY = 100, yGap = 40, width = 200, height = 25;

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
        
        JLabel dob = new JLabel("Date-of-Birth");
        dob.setBounds(labelX, startY + 3 * yGap, 120, height);
        frame.add(dob);
        JTextField dobField = new JTextField();
        dobField.setBounds(fieldX, startY + 3 * yGap, width, height);
        frame.add(dobField);
        
        JLabel genderLabel = new JLabel("Gender");
        genderLabel.setBounds(labelX, startY + 4 * yGap, 120, height);
        frame.add(genderLabel);
        
        ButtonGroup genderGroup = new ButtonGroup();
        
        JRadioButton maleRadio = new JRadioButton("Male", true);
        maleRadio.setBounds(fieldX, startY + 4 * yGap, 60, height);
        maleRadio.setBackground(new Color(240, 240, 240));
        frame.add(maleRadio);
        genderGroup.add(maleRadio);
        
        JRadioButton femaleRadio = new JRadioButton("Female", false);
        femaleRadio.setBounds(fieldX + 80, startY + 4 * yGap, 80, height);
        femaleRadio.setBackground(new Color(240, 240, 240));
        frame.add(femaleRadio);
        genderGroup.add(femaleRadio);

        JLabel emailLabel = new JLabel("Email");
        emailLabel.setBounds(labelX, startY + 5 * yGap, 120, height);
        frame.add(emailLabel);
        JTextField emailTextField = new JTextField();
        emailTextField.setBounds(fieldX, startY + 5 * yGap, width, height);
        frame.add(emailTextField);

        JLabel phoneLabel = new JLabel("Contact Number");
        phoneLabel.setBounds(labelX, startY + 6 * yGap, 120, height);
        frame.add(phoneLabel);
        JTextField phoneTextField = new JTextField();
        phoneTextField.setBounds(fieldX, startY + 6 * yGap, width, height);
        frame.add(phoneTextField);
        
        int btnX = 500, btnY = 140;

        JButton btnAdd = new JButton("Add Student");
        btnAdd.setBounds(btnX, btnY, 150, 30);
        frame.add(btnAdd);

        JButton btnReset = new JButton("Reset");
        btnReset.setBounds(btnX, btnY + 60, 150, 30);
        frame.add(btnReset);

        JButton btnDelete = new JButton("Delete Record");
        btnDelete.setBounds(btnX, btnY + 120, 150, 30);
        frame.add(btnDelete);

        JTextField searchField = new JTextField();
        searchField.setBounds(50, 380, 250, 25);
        frame.add(searchField);

        JButton btnSearch = new JButton("Search by ID");
        btnSearch.setBounds(310, 380, 100, 25);
        frame.add(btnSearch);

        String columns = "Student Name   |   Student ID   |   Grade   |   DOB   |   Gender   |   Email   |   Contact\n";
        columns += "------------------------------------------------------------------------------------------------------------------\n";
        
        JTextArea dataArea = new JTextArea(columns);
        dataArea.setEditable(false); 
        
        JScrollPane scrollPane = new JScrollPane(dataArea);
        scrollPane.setBounds(50, 420, 700, 120);
        frame.add(scrollPane);
        
        frame.setVisible(true);
    }
}