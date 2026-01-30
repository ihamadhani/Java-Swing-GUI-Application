
package com.mycompany.mainpanel;

import javax.swing.*;
import java.awt.*; 
import java.io.*;
import java.awt.event.*;
public class SecondPanel extends JFrame implements ActionListener {
    private JLabel l1,l2,l3,l4;
    private JTextField t1,t2,t3,t4;
    private JButton b1,b2;
    public SecondPanel(){
        this.setTitle("ADD Employee");
        this.setSize(400,120);
        this.setDefaultCloseOperation(SecondPanel.EXIT_ON_CLOSE);
        l1 = new JLabel ("Employee ID:");
        l2 = new JLabel ("NAME:");
        l3 = new JLabel ("DEPARTMENT:");
        l4 = new JLabel ("SALARY:");
        t1 = new JTextField (10);
        t2 = new JTextField (10);
        t3 = new JTextField (10);
        t4 = new JTextField (10);
        b1 = new JButton ("SAVE");
        b2 = new JButton ("BACK");
        
        
        JPanel mainp = (JPanel)this.getContentPane();
        mainp.setLayout(new GridLayout(5,2));
        mainp.add(l1);mainp.add(t1);
        mainp.add(l2);mainp.add(t2);
        mainp.add(l3);mainp.add(t3);
        mainp.add(l4);mainp.add(t4); 
        mainp.add(b1);mainp.add(b2);
        this.pack();
        this.setVisible(true);
        b1.addActionListener(this);
        b2.addActionListener(this);
    }
    public void actionPerformed(ActionEvent e){
    if(e.getSource() == b1){
        try{
         if(t1.getText().isEmpty()||t2.getText().isEmpty()||t3.getText().isEmpty()||t4.getText().isEmpty()){
          throw new Exception ("ALL FIELDS MUST FILL!");}
         String stuinfo = t1.getText()+";"+t2.getText()+";"+t3.getText()+";"+t4.getText();
         BufferedWriter wr = new BufferedWriter (new FileWriter("Employee.txt",true));
         wr.write(stuinfo);
         wr.newLine();
         wr.close();
         JOptionPane.showMessageDialog(null, "INFO SAVED", 
          "INFORMATION",JOptionPane.INFORMATION_MESSAGE);
         t1.setText("");
         t2.setText("");
         t3.setText("");
         t4.setText("");
        }catch(IOException io){
         JOptionPane.showMessageDialog(null, io.getMessage(), "INPUT ERROR ", 
         JOptionPane.ERROR_MESSAGE);
        }catch(Exception ex){
         JOptionPane.showMessageDialog(null, ex.getMessage(), "INPUT ERROR ", 
         JOptionPane.ERROR_MESSAGE);
        }
    } else {
        MainPanel back = new MainPanel();
        this.setVisible(false);
    }
} 
}
