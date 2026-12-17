
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

class LibraryManagement extends JFrame implements ActionListener {

    JTextField id, name, author;
    JButton b;
    JTable table;
    DefaultTableModel model;

    LibraryManagement() {

        setTitle("Library Management");

        // Create input fields
        id = new JTextField(10);
        name = new JTextField(10);
        author = new JTextField(10);

        // Create button
        b = new JButton("Add Book");
        b.addActionListener(this);

        // Create input panel
        JPanel p = new JPanel();

        p.add(new JLabel("Book ID:"));
        p.add(id);

        p.add(new JLabel("Book Name:"));
        p.add(name);

        p.add(new JLabel("Author:"));
        p.add(author);

        p.add(b);

        // Create table
        String[] columns = {
            "Book ID", "Book Name", "Author"
        };

        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);

        JScrollPane sp = new JScrollPane(table);

        // Add components to frame
        add(p, BorderLayout.NORTH);
        add(sp, BorderLayout.CENTER);

        setSize(650, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    // Button click event
    public void actionPerformed(ActionEvent e) {

        model.addRow(new Object[]{
            id.getText(),
            name.getText(),
            author.getText()
        });

        // Clear input fields
        id.setText("");
        name.setText("");
        author.setText("");
    }

    public static void main(String[] args) {

        new LibraryManagement();
    }
}
