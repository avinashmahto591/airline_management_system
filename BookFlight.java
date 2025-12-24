package airlinemanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import com.toedter.calendar.JDateChooser;
import java.util.*;

public class BookFlight extends JFrame implements ActionListener{
    
    JTextField tfaadhar;
    JLabel tfname, tfnationality, tfaddress, labelgender, labelfname, labelfcode;
    JButton bookflight, fetchButton, flight;
    Choice source, destination;
    JDateChooser dcdate;
    
    public BookFlight() {
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JLabel heading = new JLabel("Book Flight");
        heading.setBounds(420, 20, 500, 35);
        heading.setFont(new Font("Tahoma", Font.PLAIN, 32));
        heading.setForeground(Color.BLUE);
        add(heading);
        
        JLabel lblaadhar = new JLabel("Aadhar");
        lblaadhar.setBounds(60, 80, 150, 25);
        lblaadhar.setFont(new Font("Tahoma", Font.PLAIN, 16));
        add(lblaadhar);
        
        tfaadhar = new JTextField();
        tfaadhar.setBounds(220, 80, 150, 25);
        add(tfaadhar);
        
        fetchButton = new JButton("Fetch User");
        fetchButton.setBackground(Color.BLACK);
        fetchButton.setForeground(Color.WHITE);
        fetchButton.setBounds(380, 80, 120, 25);
        fetchButton.addActionListener(this);
        add(fetchButton);
        
        JLabel lblname = new JLabel("Name");
        lblname.setBounds(60, 130, 150, 25);
        lblname.setFont(new Font("Tahoma", Font.PLAIN, 16));
        add(lblname);
        
        tfname = new JLabel();
        tfname.setBounds(220, 130, 150, 25);
        add(tfname);
        
        JLabel lblnationality = new JLabel("Nationality");
        lblnationality.setBounds(60, 180, 150, 25);
        lblnationality.setFont(new Font("Tahoma", Font.PLAIN, 16));
        add(lblnationality);
        
        tfnationality = new JLabel();
        tfnationality.setBounds(220, 180, 150, 25);
        add(tfnationality);
        
        JLabel lbladdress = new JLabel("Address");
        lbladdress.setBounds(60, 230, 150, 25);
        lbladdress.setFont(new Font("Tahoma", Font.PLAIN, 16));
        add(lbladdress);
        
        tfaddress = new JLabel();
        tfaddress.setBounds(220, 230, 150, 25);
        add(tfaddress);
        
        JLabel lblgender = new JLabel("Gender");
        lblgender.setBounds(60, 280, 150, 25);
        lblgender.setFont(new Font("Tahoma", Font.PLAIN, 16));
        add(lblgender);
        
        labelgender = new JLabel("Gender");
        labelgender.setBounds(220, 280, 150, 25);
        add(labelgender);
        
        JLabel lblsource = new JLabel("Source");
        lblsource.setBounds(60, 330, 150, 25);
        lblsource.setFont(new Font("Tahoma", Font.PLAIN, 16));
        add(lblsource);
        
        source = new Choice();
        source.setBounds(220, 330, 150, 25);       
        add(source);
        
        JLabel lbldest = new JLabel("Destination");
        lbldest.setBounds(60, 380, 150, 25);
        lbldest.setFont(new Font("Tahoma", Font.PLAIN, 16));
        add(lbldest);
        
        destination = new Choice();
        destination.setBounds(220, 380, 150, 25);       
        add(destination);
        
        try {
            Conn c = new Conn();
            String query = "select * from flight";
            ResultSet rs = c.s.executeQuery(query);
            
            while(rs.next()) {
                source.add(rs.getString("source"));
                destination.add(rs.getString("destination"));
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        flight = new JButton("Fetch Flights");
        flight.setBackground(Color.BLACK);
        flight.setForeground(Color.WHITE);
        flight.setBounds(380, 380, 120, 25);
        flight.addActionListener(this);
        add(flight);
        
        JLabel lblfname = new JLabel("Flight Name");
        lblfname.setBounds(60, 430, 150, 25);
        lblfname.setFont(new Font("Tahoma", Font.PLAIN, 16));
        add(lblfname);
        
        labelfname = new JLabel();
        labelfname.setBounds(220, 430, 150, 25);
        add(labelfname);
        
        JLabel lblfcode = new JLabel("Flight Code");
        lblfcode.setBounds(60, 480, 150, 25);
        lblfcode.setFont(new Font("Tahoma", Font.PLAIN, 16));
        add(lblfcode);
        
        labelfcode = new JLabel();
        labelfcode.setBounds(220, 480, 150, 25);
        add(labelfcode);
        
        JLabel lbldate = new JLabel("Date of Travel");
        lbldate.setBounds(60, 530, 150, 25);
        lbldate.setFont(new Font("Tahoma", Font.PLAIN, 16));
        add(lbldate);
        
        dcdate = new JDateChooser();
        dcdate.setBounds(220, 530, 150, 25);
        add(dcdate);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("airlinemanagementsystem/icons/details.jpg"));
        Image i2 = i1.getImage().getScaledInstance(450, 320, Image.SCALE_DEFAULT);
        ImageIcon image = new ImageIcon(i2);
        JLabel lblimage = new JLabel(image);
        lblimage.setBounds(550, 80, 500, 410);
        add(lblimage);
        
        bookflight = new JButton("Book Flight");
        bookflight.setBackground(Color.BLACK);
        bookflight.setForeground(Color.WHITE);
        bookflight.setBounds(220, 580, 150, 25);
        bookflight.addActionListener(this);
        add(bookflight);
        
        setSize(1100, 700);
        setLocation(200, 50);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == fetchButton) {
            String aadhar = tfaadhar.getText();
            
            try {
                Conn conn = new Conn();

                String query = "select * from passenger where aadhar = '"+aadhar+"'";

                ResultSet rs = conn.s.executeQuery(query);
                
                if (rs.next()) {
                    tfname.setText(rs.getString("name")); 
                    tfnationality.setText(rs.getString("nationality")); 
                    tfaddress.setText(rs.getString("address"));
                    labelgender.setText(rs.getString("gender"));
                } else {
                    JOptionPane.showMessageDialog(null, "Please enter correct aadhar");                
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (ae.getSource() == flight) {
            String src = source.getSelectedItem();
            String dest = destination.getSelectedItem();
            try {
                Conn conn = new Conn();

                String query = "select * from flight where source = '"+src+"' and destination = '"+dest+"'";

                ResultSet rs = conn.s.executeQuery(query);
                
                if (rs.next()) {
                    labelfname.setText(rs.getString("f_name")); 
                    labelfcode.setText(rs.getString("f_code")); 
                } else {
                    JOptionPane.showMessageDialog(null, "No Flights Found");                
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            Random random = new Random();
            
            String aadhar = tfaadhar.getText();
            String name = tfname.getText(); 
            String nationality = tfnationality.getText();
            String flightname = labelfname.getText(); 
            String flightcode = labelfcode.getText();
            String src = source.getSelectedItem(); 
            String des = destination.getSelectedItem();
            String ddate = ((JTextField) dcdate.getDateEditor().getUiComponent()).getText();
            
            try {
                Conn conn = new Conn();

                String query = "insert into reservation values('PNR-"+random.nextInt(1000000)+"', 'TIC-"+random.nextInt(10000)+"', '"+aadhar+"', '"+name+"', '"+nationality+"', '"+flightname+"', '"+flightcode+"', '"+src+"', '"+des+"', '"+ddate+"')";

                conn.s.executeUpdate(query);
                
                JOptionPane.showMessageDialog(null, "Ticket Booked Successfully");

                setVisible(false);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        new BookFlight();
    }
}
/*
package airlinemanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import com.toedter.calendar.JDateChooser;
import java.util.*;
import net.glxn.qrgen.QRCode;
import net.glxn.qrgen.image.ImageType;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;

public class BookFlight extends JFrame implements ActionListener {

    JTextField tfaadhar;
    JLabel tfname, tfnationality, tfaddress, labelgender, labelfname, labelfcode, labelprice;
    JButton bookflight, fetchButton, flight, priceButton;
    Choice source, destination;
    JDateChooser dcdate;
    String generatedPrice = "";

    public BookFlight() {
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JLabel heading = new JLabel("Book Flight");
        heading.setBounds(420, 20, 500, 35);
        heading.setFont(new Font("Tahoma", Font.PLAIN, 32));
        heading.setForeground(Color.BLUE);
        add(heading);

        // Aadhar Field
        JLabel lblaadhar = new JLabel("Aadhar*");
        lblaadhar.setBounds(60, 80, 150, 25);
        lblaadhar.setFont(new Font("Tahoma", Font.PLAIN, 16));
        add(lblaadhar);

        tfaadhar = new JTextField();
        tfaadhar.setBounds(220, 80, 150, 25);
        add(tfaadhar);

        fetchButton = new JButton("Fetch User");
        fetchButton.setBackground(Color.BLACK);
        fetchButton.setForeground(Color.WHITE);
        fetchButton.setBounds(380, 80, 120, 25);
        fetchButton.addActionListener(this);
        add(fetchButton);

        // User Details Section
        addLabelAndField("Name*", 60, 130);
        addLabelAndField("Nationality*", 60, 180);
        addLabelAndField("Address*", 60, 230);
        addLabelAndField("Gender*", 60, 280);

        // Flight Details Section
        addLabelAndChoice("Source*", 60, 330);
        addLabelAndChoice("Destination*", 60, 380);

        flight = new JButton("Fetch Flights");
        flight.setBackground(Color.BLACK);
        flight.setForeground(Color.WHITE);
        flight.setBounds(380, 380, 120, 25);
        flight.addActionListener(this);
        add(flight);

        addLabelAndField("Flight Name*", 60, 430);
        addLabelAndField("Flight Code*", 60, 480);

        // Date Section
        JLabel lbldate = new JLabel("Date of Travel*");
        lbldate.setBounds(60, 530, 150, 25);
        lbldate.setFont(new Font("Tahoma", Font.PLAIN, 16));
        add(lbldate);

        dcdate = new JDateChooser();
        dcdate.setBounds(220, 530, 150, 25);
        add(dcdate);

        // Price Section
        JLabel lblprice = new JLabel("Price (₹)*");
        lblprice.setBounds(60, 580, 150, 25);
        lblprice.setFont(new Font("Tahoma", Font.PLAIN, 16));
        add(lblprice);

        labelprice = new JLabel();
        labelprice.setBounds(220, 580, 150, 25);
        labelprice.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        add(labelprice);

        priceButton = new JButton("Generate Price");
        priceButton.setBackground(Color.BLACK);
        priceButton.setForeground(Color.WHITE);
        priceButton.setBounds(380, 580, 120, 25);
        priceButton.addActionListener(this);
        add(priceButton);

        // Book Flight Button
        bookflight = new JButton("Book Flight");
        bookflight.setBackground(Color.BLACK);
        bookflight.setForeground(Color.WHITE);
        bookflight.setBounds(220, 630, 150, 25);
        bookflight.addActionListener(this);
        add(bookflight);

        // Airplane Image
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("airlinemanagementsystem/icons/details.jpg"));
        Image i2 = i1.getImage().getScaledInstance(450, 320, Image.SCALE_DEFAULT);
        ImageIcon image = new ImageIcon(i2);
        JLabel lblimage = new JLabel(image);
        lblimage.setBounds(550, 80, 500, 410);
        add(lblimage);

        // Initialize flight sources and destinations
        initializeFlightData();

        setSize(1100, 750);
        setLocation(200, 50);
        setVisible(true);
    }

    private void addLabelAndField(String labelText, int x, int y) {
        JLabel label = new JLabel(labelText);
        label.setBounds(x, y, 150, 25);
        label.setFont(new Font("Tahoma", Font.PLAIN, 16));
        add(label);

        JLabel field = new JLabel();
        field.setBounds(220, y, 150, 25);
        field.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        add(field);

        switch(labelText) {
            case "Name*": tfname = field; break;
            case "Nationality*": tfnationality = field; break;
            case "Address*": tfaddress = field; break;
            case "Gender*": labelgender = field; break;
            case "Flight Name*": labelfname = field; break;
            case "Flight Code*": labelfcode = field; break;
        }
    }

    private void addLabelAndChoice(String labelText, int x, int y) {
        JLabel label = new JLabel(labelText);
        label.setBounds(x, y, 150, 25);
        label.setFont(new Font("Tahoma", Font.PLAIN, 16));
        add(label);

        Choice choice = new Choice();
        choice.setBounds(220, y, 150, 25);
        add(choice);

        if (labelText.equals("Source*")) {
            source = choice;
        } else {
            destination = choice;
        }
    }

    private void initializeFlightData() {
        try {
            Conn c = new Conn();
            // Using your exact flight table columns: sec, des
            String query = "select distinct sec, des from flight";
            ResultSet rs = c.s.executeQuery(query);

            while (rs.next()) {
                source.add(rs.getString("sec"));
                destination.add(rs.getString("des"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == fetchButton) {
            fetchUserDetails();
        } else if (ae.getSource() == flight) {
            fetchFlightDetails();
        } else if (ae.getSource() == priceButton) {
            generateFlightPrice();
        } else if (ae.getSource() == bookflight) {
            bookFlightTicket();
        }
    }

    private void fetchUserDetails() {
        String aadhar = tfaadhar.getText();
        if (aadhar.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Aadhar is required!");
            return;
        }
        try {
            Conn conn = new Conn();
            String query = "select * from passenger where aadhar = '" + aadhar + "'";
            ResultSet rs = conn.s.executeQuery(query);

            if (rs.next()) {
                tfname.setText(rs.getString("name"));
                tfnationality.setText(rs.getString("nationality"));
                tfaddress.setText(rs.getString("address"));
                labelgender.setText(rs.getString("gender"));
            } else {
                JOptionPane.showMessageDialog(null, "No user found with this Aadhar");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void fetchFlightDetails() {
        String sec = source.getSelectedItem();
        String des = destination.getSelectedItem();
        try {
            Conn conn = new Conn();
            // Using your exact flight table columns
            String query = "select * from flight where sec = '" + sec + "' and des = '" + des + "'";
            ResultSet rs = conn.s.executeQuery(query);

            if (rs.next()) {
                labelfname.setText(rs.getString("flightname"));
                labelfcode.setText(rs.getString("flightcode"));
            } else {
                JOptionPane.showMessageDialog(null, "No flights available for this route");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void generateFlightPrice() {
        if (labelfname.getText().isEmpty() || labelfcode.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please select flight first");
            return;
        }
        if (dcdate.getDate() == null) {
            JOptionPane.showMessageDialog(null, "Please select travel date first");
            return;
        }
        
        Random rand = new Random();
        int price = 4000 + rand.nextInt(1001); // 4000-5000
        generatedPrice = "₹" + price;
        labelprice.setText(generatedPrice);
        
        String qrContent = "UPI Payment Request\n" +
                         "Amount: " + price + ".00\n" +
                         "Flight: " + labelfname.getText() + "\n" +
                         "Date: " + ((JTextField) dcdate.getDateEditor().getUiComponent()).getText() + "\n" +
                         "Route: " + source.getSelectedItem() + " to " + destination.getSelectedItem();
        
        String qrFilename = "qr_codes/Flight_Payment_" + System.currentTimeMillis() + ".png";
        generateQRCode(qrContent, qrFilename);
    }

    private void bookFlightTicket() {
        if (!validateFields()) {
            return;
        }

        Random random = new Random();
        String pnr = "PNR-" + random.nextInt(1000000);
        String ticket = "TIC-" + random.nextInt(10000);
        String qrPath = "qr_codes/Flight_Payment_" + pnr + ".png";

        try {
            String qrContent = "UPI Payment Request\n" +
                             "Amount: " + generatedPrice.substring(1) + ".00\n" +
                             "PNR: " + pnr + "\n" +
                             "Flight: " + labelfname.getText() + "\n" +
                             "Date: " + ((JTextField) dcdate.getDateEditor().getUiComponent()).getText();
            
            generateQRCode(qrContent, qrPath);

            Conn conn = new Conn();
            // Using your exact reservation table columns
            String query = "INSERT INTO reservation (PNR, TICKET, aadhar, name, nationality, " +
                         "flightname, flightcode, src, des, ddate, qr_code_path, price) " +
                         "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, pnr);
            pstmt.setString(2, ticket);
            pstmt.setString(3, tfaadhar.getText());
            pstmt.setString(4, tfname.getText());
            pstmt.setString(5, tfnationality.getText());
            pstmt.setString(6, labelfname.getText());
            pstmt.setString(7, labelfcode.getText());
            pstmt.setString(8, source.getSelectedItem()); // src
            pstmt.setString(9, destination.getSelectedItem()); // des
            pstmt.setString(10, ((JTextField) dcdate.getDateEditor().getUiComponent()).getText()); // ddate
            pstmt.setString(11, qrPath); // qr_code_path
            pstmt.setString(12, generatedPrice); // price
            
            pstmt.executeUpdate();

            JOptionPane.showMessageDialog(null, 
                "Ticket Booked Successfully!\n" +
                "PNR: " + pnr + "\n" +
                "Price: " + generatedPrice + "\n" +
                "Travel Date: " + ((JTextField) dcdate.getDateEditor().getUiComponent()).getText());
            
            ImageIcon qrIcon = new ImageIcon(qrPath);
            Image qrImage = qrIcon.getImage().getScaledInstance(250, 250, Image.SCALE_SMOOTH);
            JOptionPane.showMessageDialog(
                null, 
                new JLabel(new ImageIcon(qrImage)), 
                "Scan to Pay " + generatedPrice, 
                JOptionPane.PLAIN_MESSAGE
            );
            
            setVisible(false);
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, 
                "Booking failed. Please verify:\n" +
                "1. All fields are completed\n" +
                "2. Database connection is active\n" +
                "3. Table structure matches exactly\n" +
                "Error: " + e.getMessage());
        }
    }

    private boolean validateFields() {
        if (tfaadhar.getText().isEmpty() || tfname.getText().isEmpty() || 
            tfnationality.getText().isEmpty() || tfaddress.getText().isEmpty() || 
            labelgender.getText().isEmpty() || labelfname.getText().isEmpty() || 
            labelfcode.getText().isEmpty() || generatedPrice.isEmpty() || 
            dcdate.getDate() == null) {
            JOptionPane.showMessageDialog(null, "All fields marked with * are mandatory!");
            return false;
        }
        return true;
    }

    private void generateQRCode(String text, String filename) {
        try {
            new File("qr_codes").mkdirs();
            
            ByteArrayOutputStream out = QRCode.from(text)
                                        .withSize(250, 250)
                                        .to(ImageType.PNG)
                                        .stream();
            
            try (FileOutputStream fout = new FileOutputStream(filename)) {
                fout.write(out.toByteArray());
                fout.flush();
            }
            
            ImageIcon qrIcon = new ImageIcon(filename);
            Image qrImage = qrIcon.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
            JOptionPane.showMessageDialog(
                null, 
                new JLabel(new ImageIcon(qrImage)), 
                "Payment QR Code - " + generatedPrice, 
                JOptionPane.PLAIN_MESSAGE
            );
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(
                null, 
                "Failed to generate QR code: " + e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public static void main(String[] args) {
        new BookFlight();
    }
}*/