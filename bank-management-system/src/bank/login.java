package bank;

import java.awt.Color;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Connection;


public class login extends JFrame implements ActionListener{
    JLabel label1,label2,label3;

    JTextField textField2;
    JPasswordField passwordField3;
    JButton button1,button2,button3;


    login(){
        super("Bank Management System");

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/bank.png"));
        Image i2=i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(350, 10, 100, 100);
        add(image);


        ImageIcon ii1 = new ImageIcon(ClassLoader.getSystemResource("icon/card.png"));
        Image ii2=ii1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon ii3 = new ImageIcon(ii2);
        JLabel iimage=new JLabel(ii3);
        iimage.setBounds(630, 350, 100, 100);
        add(iimage);

        ImageIcon iii1 = new ImageIcon(ClassLoader.getSystemResource("icon/backbg.png"));
        Image iii2=iii1.getImage().getScaledInstance(850, 480, Image.SCALE_DEFAULT);
        ImageIcon iii3 = new ImageIcon(iii2);
        JLabel iiimage=new JLabel(iii3);
        iiimage.setBounds(0, 0, 850 ,480);
        add(iiimage);

        label1=new JLabel("  WELCOME TO ATM");
        label1.setForeground(Color.WHITE);
        label1.setFont(new java.awt.Font("Raleway", java.awt.Font.BOLD, 28));
        label1.setBounds(230, 125, 450, 40);
        iiimage.add(label1);

       
        label2=new JLabel("   Card No: ");
        label2.setFont(new java.awt.Font("Raleway", java.awt.Font.BOLD, 28));
        label2.setForeground(Color.WHITE);   
        label2.setBounds(150, 190, 375, 30);
        iiimage.add(label2);

        textField2=new JTextField(15);
        textField2.setBounds(325,190,230,30);
        textField2.setFont(new java.awt.Font("Raleway", java.awt.Font.BOLD, 20));
        iiimage.add(textField2);    

        label3=new JLabel("  PIN :");
        label3.setFont(new java.awt.Font("Raleway", java.awt.Font.BOLD, 28));
        label3.setForeground(Color.WHITE);   
        label3.setBounds(150, 250, 375, 30);
        iiimage.add(label3);

        passwordField3=new JPasswordField(15);
        passwordField3.setBounds(325,250,230,30);
        passwordField3.setFont(new java.awt.Font("Raleway", java.awt.Font.BOLD, 20));
        iiimage.add(passwordField3);

        button1=new JButton("Login");
        button1.setFont(new java.awt.Font("Raleway", java.awt.Font.BOLD, 20));
        button1.setBackground(Color.BLACK);
        button1.setForeground(Color.WHITE);
        button1.setBounds(300, 300, 100, 30);
        button1.addActionListener(this);
        iiimage.add(button1);


         button2=new JButton("Clear");
        button2.setFont(new java.awt.Font("Raleway", java.awt.Font.BOLD, 20));
        button2.setBackground(Color.BLACK);
        button2.setForeground(Color.WHITE);
        button2.setBounds(430, 300, 100, 30);
        button2.addActionListener(this);
           
        iiimage.add(button2);


         button3=new JButton("Sign up");
        button3.setFont(new java.awt.Font("Raleway", java.awt.Font.BOLD, 20));
        button3.setBackground(Color.BLACK);
        button3.setForeground(Color.WHITE);
        button3.setBounds(300, 350, 230, 30);
        button3.addActionListener(this);
        iiimage.add(button3);



        setSize(850,480);
        setLocation(450,200);
        setUndecorated(true);
        setVisible(true);
         
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        try{
            if(e.getSource() == button1){
                conn c=new conn();
                String cardnumber=textField2.getText();
                String pin=passwordField3.getText();
                String query="select * from login where card_no='"+cardnumber+"' and pin='"+pin+"'";
                ResultSet resultSet=c.statement.executeQuery(query);
                if(resultSet.next()){
                    setVisible(false);
                    new main_class(pin).setVisible(true);
                }else{
                    JOptionPane.showMessageDialog(null, "Incorrect Card Number or Pin");
                }


            }else if(e.getSource()== button2){

                textField2.setText("");
                passwordField3.setText("");

            }else if(e.getSource() == button3){
                new signup();
                setVisible(false);

            
            }
               
        }catch(Exception ex){
            ex.printStackTrace();

        }
        
        
    }
    public static void main(String[] args) {
        new login();
        
    }
    
}