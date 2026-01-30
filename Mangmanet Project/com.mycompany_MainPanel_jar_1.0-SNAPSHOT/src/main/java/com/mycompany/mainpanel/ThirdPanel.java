
package com.mycompany.mainpanel;

import javax.swing.*;
import java.awt.*; 
import java.io.*;
import java.awt.event.*;
public class ThirdPanel extends JFrame implements ActionListener {
    private JLabel l1;
    private JTextField t1;
    private JButton b1,b2;
    private JTextArea ta1;
public ThirdPanel(){
 this.setTitle("Employee Search");
 this.setDefaultCloseOperation(ThirdPanel.EXIT_ON_CLOSE);
 l1 = new JLabel ("ENTER Employee ID:");
 t1 = new JTextField(10);
 b1 = new JButton ("SEARCH");
 b2 = new JButton ("BACK");
 ta1 = new JTextArea();
 ta1.setEditable(false);
 JPanel mainp = (JPanel)this.getContentPane();
 mainp.setLayout(new BorderLayout());
 JPanel p1 = new JPanel();
 p1.setLayout(new FlowLayout(FlowLayout.CENTER));
 p1.add(l1);
 p1.add(t1);
 p1.add(b1);
 JPanel p2 = new JPanel();
 p2.setLayout(new FlowLayout(FlowLayout.CENTER));
 p2.add(b2);
 mainp.add(p1,BorderLayout.NORTH);
 mainp.add(ta1,BorderLayout.CENTER);
 mainp.add(p2,BorderLayout.SOUTH);
 this.pack();
 this.setVisible(true);
 b1.addActionListener(this);
 b2.addActionListener(this);
    }
public void actionPerformed(ActionEvent e){
    if(e.getSource() == b1){
    try{
     if(t1.getText().isEmpty()){
         throw new InputErrorException ("ENTER ID TO SEARCH!");
     }
     BufferedReader reader = new BufferedReader (new FileReader("Employee.txt"));
     String  innfo [] , s ; 
     boolean b = false;
     while((s = reader.readLine()) != null){
     innfo = s.split(";");
     if(innfo[0].equals(t1.getText())){
     ta1.setText(" Name" + innfo[1] + "\n Department"+innfo[2]+"\n Salary"+innfo[3]);
     b = true;
         }
     }
     if(b == false)
     JOptionPane.showMessageDialog(null, "ID NUMBER YOU ARE SERACHING IS NOT FOUND ", 
     "NOT FOUND",JOptionPane.ERROR_MESSAGE);
     reader.close(); 
     
    }catch(InputErrorException ex){
    JOptionPane.showMessageDialog(null, ex.getMessage(), "NO ID ?", 
    JOptionPane.WARNING_MESSAGE);
    }catch(FileNotFoundException ef){
    JOptionPane.showMessageDialog(null, ef.getMessage(), "WRONG PATH", 
    JOptionPane.WARNING_MESSAGE);
    }catch(IOException eio){
     JOptionPane.showMessageDialog(null, eio.getMessage(), "INVALID INPUT ?", 
     JOptionPane.WARNING_MESSAGE); 
    }
    }else {
     MainPanel back = new MainPanel(); 
     this.setVisible(false);
                    }
            }
}
