package bank;

import java.awt.*;
import java.awt.Image;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.Random;

import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JRadioButton;
import javax.swing.JTextField;

import com.toedter.calendar.JDateChooser;




public class signup extends JFrame implements ActionListener {


    JRadioButton r1, r2,m1, m2,m3;
    JButton next;
    JTextField textName ,textFname, textEmail, textadd, textcity, textpin, textstate;

    JDateChooser dateChooser;

    Random ran= new Random();

    long first4= (ran.nextLong() % 9000L) + 1000L;
    String first=""+Math.abs(first4);

    signup(){


        super("APPLICATION FORM");

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/bank.png"));
        Image i2=i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(25, 10, 100, 100);
        add(image);

        JLabel label1 = new JLabel("APPLICATION FORM NO : " + first);
        label1.setFont(new java.awt.Font("Raleway", java.awt.Font.BOLD, 28));
        label1.setBounds(160, 20, 600, 40);
        add(label1);

        JLabel label2 = new JLabel("Page 1 ");
        label2.setFont(new java.awt.Font("Raleway", java.awt.Font.BOLD, 22));
        label2.setBounds(330, 70, 600, 30);
        add(label2);

        JLabel label3 = new JLabel("Personal Details");
        label3.setFont(new java.awt.Font("Raleway", java.awt.Font.BOLD, 22));
        label3.setBounds(290, 90, 600, 30);
        add(label3);

        JLabel labelnamLabele = new JLabel("Name :");
        labelnamLabele.setFont(new java.awt.Font("Raleway", java.awt.Font.BOLD, 14));
        labelnamLabele.setBounds(100, 190, 100, 30);
        add(labelnamLabele);

        textName = new JTextField();
        textName.setFont(new java.awt.Font("Raleway", java.awt.Font.BOLD, 14));
        textName.setBounds(300, 190, 400, 30);
        add(textName);

         JLabel labelfName = new JLabel("Father's Name :");
         labelfName.setFont(new java.awt.Font("Raleway", java.awt.Font.BOLD, 14));
        labelfName.setBounds(100, 240, 200, 30);
        add( labelfName);

         textFname = new JTextField();
        textFname.setFont(new java.awt.Font("Raleway", java.awt.Font.BOLD, 14));
        textFname.setBounds(300, 240, 400, 30);
        add(textFname);

        JLabel DOB = new JLabel("Date of Birth :");
         DOB.setFont(new java.awt.Font("Raleway", java.awt.Font.BOLD, 14));
        DOB.setBounds(100, 340, 200, 30);
        add( DOB);

        dateChooser = new JDateChooser();
        dateChooser.setForeground(new java.awt.Color(105, 105, 105));
        dateChooser.setBounds(300, 340, 400, 30);
        add(dateChooser);

        JLabel labelGender = new JLabel("Gender :");
        labelGender.setFont(new java.awt.Font("Raleway", java.awt.Font.BOLD, 14));
        labelGender.setBounds(100, 290, 200, 30);
        add(labelGender);

       
       r1 = new JRadioButton("Male");
       r1.setFont(new java.awt.Font("Raleway", java.awt.Font.BOLD, 14));
       r1.setBounds(300, 290, 60, 30);    
       add(r1);

       r2 = new JRadioButton("Female"); // ✅ fixed, not local variable
       r2.setFont(new java.awt.Font("Raleway", java.awt.Font.BOLD, 14));
       r2.setBounds(450, 290, 90, 30);
       add(r2);

       ButtonGroup bg = new ButtonGroup();
       bg.add(r1);
       bg.add(r2);


        JLabel labelEmail = new JLabel("Email :");
        labelEmail.setFont(new java.awt.Font("Raleway", java.awt.Font.BOLD, 20));
        labelEmail.setBounds(100, 390, 200, 30);
        add(labelEmail) ;

          textEmail = new JTextField();
        textEmail.setFont(new java.awt.Font("Raleway", java.awt.Font.BOLD, 14));
        textEmail.setBounds(300, 390, 400, 30);
        add(textEmail);

         JLabel labelms= new JLabel("Marital Status :");
        labelms.setFont(new java.awt.Font("Raleway", java.awt.Font.BOLD, 20));
        labelms.setBounds(100, 440, 200, 30);
        add(labelms) ;

            m1 = new JRadioButton("Married");
            m1.setBounds(300, 440, 100, 30);
            m1.setFont(new java.awt.Font("Raleway", java.awt.Font.BOLD, 14));
            add(m1);

            m2 = new JRadioButton("Unmarried");
            m2.setBounds(450, 440, 100, 30);    
            m2.setFont(new java.awt.Font("Raleway", java.awt.Font.BOLD, 14));
            add(m2);

            m3 = new JRadioButton("Other");
            m3.setBounds(600, 440, 100, 30);        
            m3.setFont(new java.awt.Font("Raleway", java.awt.Font.BOLD, 14));
            add(m3);

        ButtonGroup bg1 = new ButtonGroup();
        bg1.add(m1);    
        bg1.add(m2);
        bg1.add(m3);



        


         JLabel labeladd = new JLabel("Address :");
        labeladd.setFont(new java.awt.Font("Raleway", java.awt.Font.BOLD, 20));
        labeladd.setBounds(100, 490, 200, 30);
        add(labeladd) ;

          textadd = new JTextField();
        textadd.setFont(new java.awt.Font("Raleway", java.awt.Font.BOLD, 14));
        textadd.setBounds(300, 490, 400, 30);
        add(textadd);

         JLabel labelcity = new JLabel("City :");
        labelcity.setFont(new java.awt.Font("Raleway", java.awt.Font.BOLD, 20));
        labelcity.setBounds(100, 540, 200, 30);
        add(labelcity) ;

          textcity = new JTextField();
        textcity.setFont(new java.awt.Font("Raleway", java.awt.Font.BOLD, 14));
        textcity.setBounds(300, 540, 400, 30);
        add(textcity);

         JLabel labelpin = new JLabel("Pin code :");
        labelpin.setFont(new java.awt.Font("Raleway", java.awt.Font.BOLD, 20));
        labelpin.setBounds(100, 590, 400, 30);
        add(labelpin) ;

          textpin = new JTextField();
        textpin.setFont(new java.awt.Font("Raleway", java.awt.Font.BOLD, 14));
        textpin.setBounds(300, 590, 400, 30);
        add(textpin);


         JLabel labelstate = new JLabel("State :");
        labelstate.setFont(new java.awt.Font("Raleway", java.awt.Font.BOLD, 20));
        labelstate.setBounds(100, 640, 400, 30);
        add(labelstate) ;

          textstate = new JTextField();
        textstate.setFont(new java.awt.Font("Raleway", java.awt.Font.BOLD, 14));
        textstate.setBounds(300, 640, 400, 30);
        add(textstate);

        next = new JButton("Next");
        next.setFont(new java.awt.Font("Raleway", java.awt.Font.BOLD, 20));
        next.setBounds(620, 700, 80, 30);
        next.setBackground(new java.awt.Color(0, 0, 0));
        next.setForeground(new java.awt.Color(255, 255, 255));  
        next.setBounds(620, 700, 80, 30);
        next.addActionListener(this);
        add(next);
             




        setLayout(null);
        setSize(850, 800);
        setLocation(360, 40);
        setVisible(true);

    }
          @Override
public void actionPerformed(java.awt.event.ActionEvent ae) {
    System.out.println("Next button clicked!");

    String form = first;
    String name = textName.getText();
    String fname = textFname.getText();
    

// Format the date properly for MySQL
          SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            String dobFormatted = sdf.format(dateChooser.getDate());


    String gender = null;

    if (r1.isSelected()) {
        gender = "Male";
    } else if (r2.isSelected()) {
        gender = "Female";
    }

    String email = textEmail.getText();
    String maritalStatus = null;
    if (m1.isSelected()) {
        maritalStatus = "Married";
    } else if (m2.isSelected()) {
        maritalStatus = "Unmarried";
    } else if (m3.isSelected()) {
        maritalStatus = "Other";
    }

    String address = textadd.getText();
    String city = textcity.getText();
    String pinCode = textpin.getText();
    String state = textstate.getText();

    try {
        if (textName.getText().equals("")) {
            JOptionPane.showMessageDialog(null, "Name is required");
        } else {

            
            // Save to database
            conn c = new conn();
            String q = "INSERT INTO signup(form_no, name, father_name, DOB, gender, email, marital_status, address, city, pincode, state) " +
           "VALUES('" + form + "', '" + name + "', '" + fname + "', '" + dobFormatted + "', '" + gender + "', '" + email + "', '" + maritalStatus + "', '" + address + "', '" + city + "', '" + pinCode + "', '" + state + "')";



    
            c.statement.executeUpdate(q);
            
           System.out.println("Opening Signup2...");

           this.setVisible(false);
            new signup2(first).setVisible(true);


        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}


    public static void main(String[] args) {
        new signup();
    }
}
