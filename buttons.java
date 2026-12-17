import javax.swing.*;

public class buttons {
    public static void main(String[] args) {
        
        JFrame f=new JFrame("Addition");
        JTextField t1=new JTextField();
        JTextField t2=new JTextField();
        JLabel l=new  JLabel("Result");
        JButton add=new JButton("Add");
        JButton clear=new JButton("Clear");
        t1.setBounds(50,30,150,30);
        t1.setBounds(50,70,150,30);
        add.setBounds(50,110,80,30);
        clear.setBounds(140,110,80,30);
        l.setBounds(50,150,200,30);
        add.addActionListener(e ->{
            int a=Integer.parseInt(t1.getText());
            int b=Integer.parseInt(t2.getText());
            l.setText("Sum"+(a+b));

        });
        clear.addActionListener(e ->{
            t1.setText("");
            t2.setText("");
            l.setText("Result");
        });
        f.add(t1);
        f.add(t2);
        f.add(add);
        f.add(clear);
        f.add(l);
        f.setSize(200,350);
        f.setLayout(null);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
        System.out.println("Bhaskar");
        System.out.println("Balu");        


    }
}
