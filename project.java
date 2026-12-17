import javax.swing.*;
public class project {
    public static void main(String[] args) {
        
    
    JFrame f=new JFrame();
    JLabel l=new JLabel("Name");
    JTextField t=new JTextField(10);
    JButton b=new JButton("submit");
    JCheckBox c=new JCheckBox("Java");
    JRadioButton r1=new JRadioButton("Male");
    JRadioButton r2=new JRadioButton("Female");
    ButtonGroup bg=new ButtonGroup();
    bg.add(r1);
    bg.add(r2);
    String[] s={"cse","ai&ml","mech"};
    JComboBox<String> s1=new JComboBox<>(s);
    f.setLayout(new java.awt.FlowLayout());
    f.add(l);
    f.add(t);
    f.add(b);
    f.add(c);
    f.add(r1);
    f.add(r2);
    f.add(s1);
    f.setSize(300,300);
    f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    f.setVisible(true);
    
}
}