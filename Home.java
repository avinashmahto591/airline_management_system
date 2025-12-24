/*package airlinemanagementsystem;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.net.URI;


public class Home extends JFrame implements ActionListener{
    
   public Home() {
        setTitle("Air India - Home");
        setLayout(null);

        // Gradient background panel
        JPanel background = new JPanel() {
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, Color.DARK_GRAY, getWidth(), getHeight(), Color.BLACK);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
  background.setLayout(null);
        background.setBounds(0, 0, 1600, 800);
        add(background);

        // Main Heading
        JLabel heading = new JLabel("AIR INDIA WELCOMES YOU");
        heading.setBounds(450, 40, 800, 50);
        heading.setForeground(Color.CYAN);
        heading.setFont(new Font("SansSerif", Font.BOLD, 36));
        background.add(heading);

        // Add scrolling messages
        addMarquee(background, "  Welcome to Online AirIndia Flight Reservation System  ", 80);
        addMarqueeWithLink(background, "  All Data Managed by Avin@sh Group | Contact: ", "avinashmahto591@gmail.com", 120);

        // Menu bar setup
        JMenuBar menubar = new JMenuBar();
        setJMenuBar(menubar);

        JMenu details = new JMenu("Details");
        menubar.add(details);

        JMenuItem flightDetails = new JMenuItem("Flight Details");
        JMenuItem customerDetails = new JMenuItem("Add Customer Details");
        JMenuItem bookFlight = new JMenuItem("Book Flight");
        JMenuItem journeyDetails = new JMenuItem("Journey Details");
        JMenuItem ticketCancellation = new JMenuItem("Cancel Ticket");

        for (JMenuItem item : new JMenuItem[]{flightDetails, customerDetails, bookFlight, journeyDetails, ticketCancellation}) {
            item.addActionListener(this);
            details.add(item);
        }

        JMenu ticket = new JMenu("Ticket");
        menubar.add(ticket);

        JMenuItem boardingPass = new JMenuItem("Boarding Pass");
        boardingPass.addActionListener(this);
        ticket.add(boardingPass);

        JMenu exit = new JMenu("Exit");
        menubar.add(exit);

        JMenuItem closeApp = new JMenuItem("Close");
        closeApp.addActionListener(e -> System.exit(0));
        exit.add(closeApp);

        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

  private void addMarquee(JPanel panel, String text, int yPosition) {
        JPanel marqueePanel = new JPanel() {
            int x = 1600;
            Timer timer;

            {
                setOpaque(false);
                JLabel label = new JLabel(text);
                label.setFont(new Font("Tahoma", Font.BOLD, 24));
                label.setForeground(Color.YELLOW);
                setLayout(null);
                add(label);

                timer = new Timer(10, e -> {
                    x -= 2;
                    if (x < -label.getPreferredSize().width) {
                        x = 1600;
                    }
                    label.setBounds(x, 0, label.getPreferredSize().width, 30);
                });
                timer.start();
                setBounds(0, yPosition, 1600, 30);
            }
        };
        panel.add(marqueePanel);
    }

    private void addMarqueeWithLink(JPanel panel, String prefix, String email, int yPosition) {
        JPanel marqueePanel = new JPanel() {
            int x = 1600;
            Timer timer;

            {
                setOpaque(false);
                setLayout(null);

                JLabel label = new JLabel();
                label.setFont(new Font("Tahoma", Font.BOLD, 24));
                label.setForeground(Color.YELLOW);
                label.setText("<html>" + prefix + "<a href='mailto:" + email + "'>" + email + "</a></html>");
                label.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                label.addMouseListener(new MouseAdapter() {
                    public void mouseClicked(MouseEvent e) {
                        try {
                            Desktop.getDesktop().mail(new URI("mailto:" + email));
                        } catch (Exception ex) {
                            ex.printStackTrace();
                        }
                    }
                });

                add(label);

                timer = new Timer(10, e -> {
                    x -= 2;
                    if (x < -label.getPreferredSize().width) {
                        x = 1600;
                    }
                    label.setBounds(x, 0, label.getPreferredSize().width, 30);
                });
                timer.start();
                setBounds(0, yPosition, 1600, 30);
            }
        };
        panel.add(marqueePanel);
    }

    public void actionPerformed(ActionEvent ae) {
        String text = ae.getActionCommand();

        switch (text) {
            case "Add Customer Details": new AddCustomer(); break;
            case "Flight Details": new FlightInfo(); break;
            case "Book Flight": new BookFlight(); break;
            case "Journey Details": new JourneyDetails(); break;
            case "Cancel Ticket": new Cancel(); break;
            case "Boarding Pass": new BoardingPass(); break;
        }
    }

    public static void main(String[] args) {
        new Home();
    }
}


package airlinemanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.net.URI;

public class Home extends JFrame implements ActionListener {

    public Home() {
        setTitle("Air India - Home");
        setLayout(null);
 // Gradient background panel
        JPanel background = new JPanel() {
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, Color.DARK_GRAY, getWidth(), getHeight(), Color.BLACK);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        background.setLayout(null);
        background.setBounds(0, 0, 1600, 800);
        add(background);

        // Main Heading
        JLabel heading = new JLabel("AIR INDIA WELCOMES YOU");
        heading.setBounds(450, 40, 800, 50);
        heading.setForeground(Color.CYAN);
        heading.setFont(new Font("SansSerif", Font.BOLD, 36));
        background.add(heading);

        // Add scrolling messages
        addMarquee(background, "  Welcome to Online AirIndia Flight Reservation System  ", 80);
        addMarqueeWithLink(background, "  All Data Managed by Avin@sh Group | Contact: ", "avinashmahto591@gmail.com", 120);

        // Menu bar setup
        JMenuBar menubar = new JMenuBar();
        setJMenuBar(menubar);

        JMenu details = new JMenu("Details");
        menubar.add(details);

        JMenuItem flightDetails = new JMenuItem("Flight Details");
        JMenuItem customerDetails = new JMenuItem("Add Customer Details");
        JMenuItem bookFlight = new JMenuItem("Book Flight");
        JMenuItem journeyDetails = new JMenuItem("Journey Details");
        JMenuItem ticketCancellation = new JMenuItem("Cancel Ticket");

        for (JMenuItem item : new JMenuItem[]{flightDetails, customerDetails, bookFlight, journeyDetails, ticketCancellation}) {
            item.addActionListener(this);
            details.add(item);
        }

        JMenu ticket = new JMenu("Ticket");
        menubar.add(ticket);

        JMenuItem boardingPass = new JMenuItem("Boarding Pass");
        boardingPass.addActionListener(this);
        ticket.add(boardingPass);

        JMenu exit = new JMenu("Exit");
        menubar.add(exit);

        JMenuItem closeApp = new JMenuItem("Close");
        closeApp.addActionListener(e -> System.exit(0));
        exit.add(closeApp);

        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    private void addMarquee(JPanel panel, String text, int yPosition) {
        JPanel marqueePanel = new JPanel() {
            int x = 1600;
            Timer timer;

            {
                setOpaque(false);
                JLabel label = new JLabel(text);
                label.setFont(new Font("Tahoma", Font.BOLD, 24));
                label.setForeground(Color.YELLOW);
                setLayout(null);
                add(label);

                timer = new Timer(10, e -> {
                    x -= 2;
                    if (x < -label.getPreferredSize().width) {
                        x = 1600;
                    }
                    label.setBounds(x, 0, label.getPreferredSize().width, 30);
                });
                timer.start();
                setBounds(0, yPosition, 1600, 30);
            }
        };
        panel.add(marqueePanel);
    }

    private void addMarqueeWithLink(JPanel panel, String prefix, String email, int yPosition) {
        JPanel marqueePanel = new JPanel() {
            int x = 1600;
            Timer timer;

            {
                setOpaque(false);
                setLayout(null);

                JEditorPane editorPane = new JEditorPane();
                editorPane.setContentType("text/html");
                editorPane.setText("<html><body style='font-family:Tahoma; font-size:18px; color:yellow;'>" + prefix +
                        "<a href='mailto:" + email + "' style='color:cyan;'>" + email + "</a></body></html>");
                editorPane.setEditable(false);
                editorPane.setOpaque(false);
                editorPane.setBorder(null);
                editorPane.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                editorPane.addHyperlinkListener(e -> {
                    if (e.getEventType() == javax.swing.event.HyperlinkEvent.EventType.ACTIVATED) {
                        try {
                            Desktop.getDesktop().mail(new URI(e.getURL().toString()));
                        } catch (Exception ex) {
                            ex.printStackTrace();
                        }
                    }
                });

                add(editorPane);

                timer = new Timer(10, e -> {
                    x -= 2;
                    if (x < -editorPane.getPreferredSize().width) {
                        x = 1600;
                    }
                    editorPane.setBounds(x, 0, editorPane.getPreferredSize().width, 30);
                });
                timer.start();
                setBounds(0, yPosition, 1600, 30);
            }
        };
        panel.add(marqueePanel);
    }

    public void actionPerformed(ActionEvent ae) {
        String text = ae.getActionCommand();

        switch (text) {
            case "Add Customer Details": new AddCustomer(); break;
            case "Flight Details": new FlightInfo(); break;
            case "Book Flight": new BookFlight(); break;
            case "Journey Details": new JourneyDetails(); break;
            case "Cancel Ticket": new Cancel(); break;
            case "Boarding Pass": new BoardingPass(); break;
        }
    }

    public static void main(String[] args) {
        new Home();
    }
}
*/
package airlinemanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.net.URI;

public class Home extends JFrame implements ActionListener {

    public Home() {
        setTitle("Air India - Home");
        setLayout(null);

        // Gradient background panel
        JPanel background = new JPanel() {
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, Color.DARK_GRAY, getWidth(), getHeight(), Color.BLACK);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        background.setLayout(null);
        background.setBounds(0, 0, 1600, 900); // Increased height to avoid clipping
        add(background);

        // Main Heading
        JLabel heading = new JLabel("AIR INDIA WELCOMES YOU");
        heading.setBounds(450, 40, 800, 50);
        heading.setForeground(Color.CYAN);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 36));
        background.add(heading);

        // Add scrolling messages
        addMarquee(background, "  Welcome to Online AirIndia Flight Reservation System  ", 100);
        addMarqueeWithLink(background, "  All Data Managed by Avin@sh Group | Contact: ", "avinashmahto591@gmail.com", 140);

        // Menu bar setup
        JMenuBar menubar = new JMenuBar();
        setJMenuBar(menubar);

        JMenu details = new JMenu("Details");
        menubar.add(details);

        JMenuItem flightDetails = new JMenuItem("Flight Details");
        JMenuItem customerDetails = new JMenuItem("Add Customer Details");
        JMenuItem bookFlight = new JMenuItem("Book Flight");
        JMenuItem journeyDetails = new JMenuItem("Journey Details");
        JMenuItem ticketCancellation = new JMenuItem("Cancel Ticket");

        for (JMenuItem item : new JMenuItem[]{flightDetails, customerDetails, bookFlight, journeyDetails, ticketCancellation}) {
            item.addActionListener(this);
            details.add(item);
        }

        JMenu ticket = new JMenu("Ticket");
        menubar.add(ticket);

        JMenuItem boardingPass = new JMenuItem("Boarding Pass");
        boardingPass.addActionListener(this);
        ticket.add(boardingPass);

        JMenu exit = new JMenu("Exit");
        menubar.add(exit);

        JMenuItem closeApp = new JMenuItem("Close");
        closeApp.addActionListener(e -> System.exit(0));
        exit.add(closeApp);

        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    private void addMarquee(JPanel panel, String text, int yPosition) {
        JPanel marqueePanel = new JPanel() {
            int x = 1600;
            Timer timer;

            {
                setOpaque(false);
                JLabel label = new JLabel(text);
                label.setFont(new Font("Segoe UI", Font.BOLD, 24));
                label.setForeground(new Color(255, 215, 0));
                setLayout(null);
                add(label);

                timer = new Timer(10, e -> {
                    x -= 2;
                    if (x < -label.getPreferredSize().width) {
                        x = 1600;
                    }
                    label.setBounds(x, 0, label.getPreferredSize().width, 35);
                });
                timer.start();
                setBounds(0, yPosition, 1600, 35); // Adjusted height
            }
        };
        panel.add(marqueePanel);
    }

    private void addMarqueeWithLink(JPanel panel, String prefix, String email, int yPosition) {
        JPanel marqueePanel = new JPanel() {
            int x = 1600;
            Timer timer;

            {
                setOpaque(false);
                setLayout(null);

                JEditorPane editorPane = new JEditorPane();
                editorPane.setContentType("text/html");
                editorPane.setText("<html><body style='font-family:Segoe UI; font-size:20px; color:#FFD700;'>" + prefix +
                        "<a href='mailto:" + email + "' style='color:#00FFFF; font-weight:bold; text-decoration:none;'>" + email + "</a></body></html>");
                editorPane.setEditable(false);
                editorPane.setOpaque(false);
                editorPane.setBorder(null);
                editorPane.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                editorPane.addHyperlinkListener(e -> {
                    if (e.getEventType() == javax.swing.event.HyperlinkEvent.EventType.ACTIVATED) {
                        try {
                            Desktop.getDesktop().mail(new URI(e.getURL().toString()));
                        } catch (Exception ex) {
                            ex.printStackTrace();
                        }
                    }
                });

                add(editorPane);

                timer = new Timer(10, e -> {
                    x -= 2;
                    if (x < -editorPane.getPreferredSize().width) {
                        x = 1600;
                    }
                    editorPane.setBounds(x, 0, editorPane.getPreferredSize().width, 35);
                });
                timer.start();
                setBounds(0, yPosition, 1600, 35); // Adjusted height
            }
        };
        panel.add(marqueePanel);
    }

    public void actionPerformed(ActionEvent ae) {
        String text = ae.getActionCommand();

        switch (text) {
            case "Add Customer Details": new AddCustomer(); break;
            case "Flight Details": new FlightInfo(); break;
            case "Book Flight": new BookFlight(); break;
            case "Journey Details": new JourneyDetails(); break;
            case "Cancel Ticket": new Cancel(); break;
            case "Boarding Pass": new BoardingPass(); break;
        }
    }

    public static void main(String[] args) {
        new Home();
    }
}


