import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class RecordManagement extends JFrame implements ActionListener {

    JLabel lblId, lblName;
    JTextField txtId, txtName;
    JButton btnInsert, btnDelete;

    Connection con;
    PreparedStatement pst;

    RecordManagement() {

        setTitle("Online Record Management");
        setSize(400, 250);
        setLayout(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        lblId = new JLabel("ID:");
        lblId.setBounds(50, 50, 100, 30);
        add(lblId);

        lblName = new JLabel("Name:");
        lblName.setBounds(50, 100, 100, 30);
        add(lblName);

        txtId = new JTextField();
        txtId.setBounds(150, 50, 150, 30);
        add(txtId);

        txtName = new JTextField();
        txtName.setBounds(150, 100, 150, 30);
        add(txtName);

        btnInsert = new JButton("Insert");
        btnInsert.setBounds(70, 160, 100, 30);
        add(btnInsert);

        btnDelete = new JButton("Delete");
        btnDelete.setBounds(200, 160, 100, 30);
        add(btnDelete);

        btnInsert.addActionListener(this);
        btnDelete.addActionListener(this);

        connectDatabase();

        setVisible(true);
    }

    public void connectDatabase() {

        try {

            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/test",
                    "root",
                    "Hetakshi@123"
            );

            JOptionPane.showMessageDialog(this,
                    "Database Connected");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, e);
        }
    }

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == btnInsert) {

            try {

                int id = Integer.parseInt(txtId.getText());

                String name = txtName.getText();

                String sql =
                        "INSERT INTO student(id,name) VALUES (?, ?)";

                pst = con.prepareStatement(sql);

                pst.setInt(1, id);

                pst.setString(2, name);

                int rows = pst.executeUpdate();

                if (rows > 0) {

                    JOptionPane.showMessageDialog(this,
                            "Record Inserted Successfully");
                }

                txtId.setText("");

                txtName.setText("");

            } catch (Exception e) {

                JOptionPane.showMessageDialog(this, e);
            }
        }

        if (ae.getSource() == btnDelete) {

            try {

                int id = Integer.parseInt(txtId.getText());

                String sql =
                        "DELETE FROM student WHERE id=?";

                pst = con.prepareStatement(sql);

                pst.setInt(1, id);

                int rows = pst.executeUpdate();

                if (rows > 0) {

                    JOptionPane.showMessageDialog(this,
                            "Record Deleted Successfully");

                } else {

                    JOptionPane.showMessageDialog(this,
                            "Record Not Found");
                }

                txtId.setText("");

                txtName.setText("");

            } catch (Exception e) {

                JOptionPane.showMessageDialog(this, e);
            }
        }
    }

    public static void main(String[] args) {

        new RecordManagement();
    }
}