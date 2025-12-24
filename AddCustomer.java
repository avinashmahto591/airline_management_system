/*package airlinemanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AddCustomer extends JFrame implements ActionListener{
    
    JTextField tfname, tfphone, tfaadhar, tfnationality, tfaddress;
    JRadioButton rbmale, rbfemale;
    
    public AddCustomer() {
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JLabel heading = new JLabel("ADD CUSTOMER DETAILS");
        heading.setBounds(220, 20, 500, 35);
        heading.setFont(new Font("Tahoma", Font.PLAIN, 32));
        heading.setForeground(Color.BLUE);
        add(heading);
        
        JLabel lblname = new JLabel("Name");
        lblname.setBounds(60, 80, 150, 25);
        lblname.setFont(new Font("Tahoma", Font.PLAIN, 16));
        add(lblname);
        
        tfname = new JTextField();
        tfname.setBounds(220, 80, 150, 25);
        add(tfname);
        
        JLabel lblnationality = new JLabel("Nationality");
        lblnationality.setBounds(60, 130, 150, 25);
        lblnationality.setFont(new Font("Tahoma", Font.PLAIN, 16));
        add(lblnationality);
        
        tfnationality = new JTextField();
        tfnationality.setBounds(220, 130, 150, 25);
        add(tfnationality);
        
        JLabel lblaadhar = new JLabel("Aadhar Number");
        lblaadhar.setBounds(60, 180, 150, 25);
        lblaadhar.setFont(new Font("Tahoma", Font.PLAIN, 16));
        add(lblaadhar);
        
        tfaadhar = new JTextField();
        tfaadhar.setBounds(220, 180, 150, 25);
        add(tfaadhar);
        
        JLabel lbladdress = new JLabel("Address");
        lbladdress.setBounds(60, 230, 150, 25);
        lbladdress.setFont(new Font("Tahoma", Font.PLAIN, 16));
        add(lbladdress);
        
        tfaddress = new JTextField();
        tfaddress.setBounds(220, 230, 150, 25);
        add(tfaddress);
        
        JLabel lblgender = new JLabel("Gender");
        lblgender.setBounds(60, 280, 150, 25);
        lblgender.setFont(new Font("Tahoma", Font.PLAIN, 16));
        add(lblgender);
        
        ButtonGroup gendergroup = new ButtonGroup();
        
        rbmale = new JRadioButton("Male");
        rbmale.setBounds(220, 280, 70, 25);
        rbmale.setBackground(Color.WHITE);
        add(rbmale);
        
        rbfemale = new JRadioButton("Female");
        rbfemale.setBounds(300, 280, 70, 25);
        rbfemale.setBackground(Color.WHITE);
        add(rbfemale);
        
        gendergroup.add(rbmale);
        gendergroup.add(rbfemale);
        
        JLabel lblphone = new JLabel("Phone");
        lblphone.setBounds(60, 330, 150, 25);
        lblphone.setFont(new Font("Tahoma", Font.PLAIN, 16));
        add(lblphone);
        
        tfphone = new JTextField();
        tfphone.setBounds(220, 330, 150, 25);
        add(tfphone);
        
        JButton save = new JButton("SAVE");
        save.setBackground(Color.BLACK);
        save.setForeground(Color.WHITE);
        save.setBounds(220, 380, 150, 30);
        save.addActionListener(this);
        add(save);
        
        ImageIcon image = new ImageIcon(ClassLoader.getSystemResource("airlinemanagementsystem/icons/emp.png"));
        JLabel lblimage = new JLabel(image);
        lblimage.setBounds(450, 80, 280, 400);
        add(lblimage);
        
        setSize(900, 600);
        setLocation(300, 150);
        setVisible(true);
    }
    
  public void actionPerformed(ActionEvent ae) {
    String name = tfname.getText();
    String nationality = tfnationality.getText();
    String phone = tfphone.getText();
    String address = tfaddress.getText();
    String aadhar = tfaadhar.getText();
    String gender = null;
    
    if (rbmale.isSelected()) {
        gender = "Male";
    } else if (rbfemale.isSelected()) {
        gender = "Female";
    }

    // Aadhar number validation: must be exactly 12 digits
    if (!aadhar.matches("\\d{12}")) {
        JOptionPane.showMessageDialog(null, "Please enter  valid 12-digit Aadhar number");
        return; // Stop further processing
    }

    try {
        Conn conn = new Conn();

        String query = "insert into passenger values('" + name + "', '" + nationality + "', '" + phone + "', '" + address + "', '" + aadhar + "', '" + gender + "')";
        conn.s.executeUpdate(query);

        JOptionPane.showMessageDialog(null, "Customer Details Added Successfully");
        setVisible(false);
    } catch (Exception e) {
        e.printStackTrace();
    }
}


    public static void main(String[] args) {
        new AddCustomer();
    }
}*/

package airlinemanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.Locale;

public class AddCustomer extends JFrame implements ActionListener {

    JTextField tfname, tfphone, tfaadhar, tfaddress;
    JRadioButton rbmale, rbfemale;
    JButton save;
    JComboBox<String> cbnationality;

    public AddCustomer() {
        setTitle("Add Customer");
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        // Heading
        JLabel heading = new JLabel("Add Customer Details");
        heading.setBounds(280, 20, 400, 40);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 30));
        heading.setForeground(new Color(33, 150, 243));
        add(heading);

        // Form Container
        JPanel formPanel = new JPanel();
        formPanel.setLayout(null);
        formPanel.setBackground(new Color(245, 245, 245));
        formPanel.setBounds(60, 80, 400, 400);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.LIGHT_GRAY),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        add(formPanel);

        Font labelFont = new Font("Segoe UI", Font.PLAIN, 15);

        // Name
        JLabel lblname = new JLabel("Name");
        lblname.setFont(labelFont);
        lblname.setBounds(20, 20, 100, 25);
        formPanel.add(lblname);

        tfname = new JTextField();
        tfname.setBounds(140, 20, 220, 25);
        formPanel.add(tfname);

        // Nationality (Dropdown)
        JLabel lblnationality = new JLabel("Nationality");
        lblnationality.setFont(labelFont);
        lblnationality.setBounds(20, 60, 100, 25);
        formPanel.add(lblnationality);

        // Populate all country names
        String[] countryCodes = Locale.getISOCountries();
        Vector<String> countryNames = new Vector<>();
        for (String code : countryCodes) {
            Locale locale = new Locale("", code);
            countryNames.add(locale.getDisplayCountry());
        }
        Collections.sort(countryNames);

        cbnationality = new JComboBox<>(countryNames);
        cbnationality.setBounds(140, 60, 220, 25);
        formPanel.add(cbnationality);

        // Aadhar
        JLabel lblaadhar = new JLabel("Aadhar No.");
        lblaadhar.setFont(labelFont);
        lblaadhar.setBounds(20, 100, 100, 25);
        formPanel.add(lblaadhar);

        tfaadhar = new JTextField();
        tfaadhar.setBounds(140, 100, 220, 25);
        formPanel.add(tfaadhar);

        // Address
        JLabel lbladdress = new JLabel("Address");
        lbladdress.setFont(labelFont);
        lbladdress.setBounds(20, 140, 100, 25);
        formPanel.add(lbladdress);

        tfaddress = new JTextField();
        tfaddress.setBounds(140, 140, 220, 25);
        formPanel.add(tfaddress);

        // Gender
        JLabel lblgender = new JLabel("Gender");
        lblgender.setFont(labelFont);
        lblgender.setBounds(20, 180, 100, 25);
        formPanel.add(lblgender);

        rbmale = new JRadioButton("Male");
        rbmale.setBounds(140, 180, 70, 25);
        rbmale.setBackground(new Color(245, 245, 245));
        formPanel.add(rbmale);

        rbfemale = new JRadioButton("Female");
        rbfemale.setBounds(220, 180, 90, 25);
        rbfemale.setBackground(new Color(245, 245, 245));
        formPanel.add(rbfemale);

        ButtonGroup gendergroup = new ButtonGroup();
        gendergroup.add(rbmale);
        gendergroup.add(rbfemale);

        // Phone
        JLabel lblphone = new JLabel("Phone");
        lblphone.setFont(labelFont);
        lblphone.setBounds(20, 220, 100, 25);
        formPanel.add(lblphone);

        tfphone = new JTextField();
        tfphone.setBounds(140, 220, 220, 25);
        formPanel.add(tfphone);

        // Save Button
        save = new JButton("Save");
        save.setFont(new Font("Segoe UI", Font.BOLD, 15));
        save.setBackground(new Color(33, 150, 243));
        save.setForeground(Color.WHITE);
        save.setFocusPainted(false);
        save.setBounds(140, 280, 120, 35);
        save.addActionListener(this);
        formPanel.add(save);

        // Right side image (scaled)
        ImageIcon icon = new ImageIcon(ClassLoader.getSystemResource("airlinemanagementsystem/icons/emp.png"));
        Image img = icon.getImage().getScaledInstance(300, 300, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(img);
        JLabel lblimage = new JLabel(scaledIcon);
        lblimage.setBounds(500, 100, 300, 300);
        add(lblimage);

        setSize(900, 550);
        setLocation(300, 150);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        String name = tfname.getText().trim();
        String nationality = (String) cbnationality.getSelectedItem();
        String phone = tfphone.getText().trim();
        String address = tfaddress.getText().trim();
        String aadhar = tfaadhar.getText().trim();
        String gender = null;

        if (rbmale.isSelected()) {
            gender = "Male";
        } else if (rbfemale.isSelected()) {
            gender = "Female";
        }

        // Basic validations
        if (name.isEmpty() || phone.isEmpty() || address.isEmpty() || aadhar.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please fill all fields.");
            return;
        }

        if (!phone.matches("\\d{10}")) {
            JOptionPane.showMessageDialog(null, "Enter a valid 10-digit phone number.");
            return;
        }

        if (!aadhar.matches("\\d{12}")) {
            JOptionPane.showMessageDialog(null, "Enter a valid 12-digit Aadhar number.");
            return;
        }

        if (gender == null) {
            JOptionPane.showMessageDialog(null, "Please select gender.");
            return;
        }

        try {
            Conn conn = new Conn();

            String query = "INSERT INTO passenger (name, nationality, phone, address, aadhar, gender) " +
                    "VALUES ('" + name + "', '" + nationality + "', '" + phone + "', '" + address + "', '" + aadhar + "', '" + gender + "')";

            conn.s.executeUpdate(query);

            JOptionPane.showMessageDialog(null, "Customer Details Added Successfully");
            setVisible(false);
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        new AddCustomer();
    }
}

 
