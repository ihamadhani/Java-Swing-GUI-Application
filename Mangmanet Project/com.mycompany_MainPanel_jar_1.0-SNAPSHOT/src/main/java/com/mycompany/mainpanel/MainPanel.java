

package com.mycompany.mainpanel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MainPanel extends JFrame implements ActionListener {
 private JButton b1,b2;   
    public MainPanel(){
        this.setSize(300, 150);
        this.setTitle("Employee Manegemaent sysrtem");
        this.setDefaultCloseOperation(MainPanel.EXIT_ON_CLOSE);
        b1 = new JButton ("ADD Employee");
        b2 = new JButton ("SEARCH Employee");
        JPanel mainp = (JPanel)this.getContentPane();
        mainp.setLayout(new FlowLayout(FlowLayout.CENTER));
        mainp.add(b1);
        mainp.add(b2);
        this.pack();
        this.setVisible(true);
        b1.addActionListener(this);
        b2.addActionListener(this);
    }
    public void actionPerformed(ActionEvent e){
    if(e.getSource() == b1){
        SecondPanel s2 = new SecondPanel();
    } else{
        ThirdPanel t3 = new ThirdPanel();}
        this.setVisible(false);
    }
    public static void main(String[] args) {
        MainPanel p = new MainPanel();
    }
}
