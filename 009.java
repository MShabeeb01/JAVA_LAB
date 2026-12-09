import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CollegeUtility extends JFrame implements ActionListener {

    JLabel l1, l2, l3, result;
    JTextField t1, t2, t3;
    JButton fee, clear;

    CollegeUtility() {

        setTitle("College Utility Application");
        setSize(500, 350);
        setLayout(new GridLayout(6, 2, 10, 10));

        JLabel heading = new JLabel("COLLEGE UTILITY APPLICATION");
        heading.setHorizontalAlignment(JLabel.CENTER);

        l1 = new JLabel("Enter Tuition Fee:");
        l2 = new JLabel("Enter Laboratory Fee:");
        l3 = new JLabel("Enter Other Fee:");

        t1 = new JTextField();
        t2 = new JTextField();
        t3 = new JTextField();

        fee = new JButton("Calculate Total Fee");
        clear = new JButton("Clear");

        result = new JLabel("Result will be displayed here");

        fee.addActionListener(this);
        clear.addActionListener(this);

        add(heading);
        add(new JLabel(""));

        add(l1);
        add(t1);

        add(l2);
        add(t2);

        add(l3);
        add(t3);

        add(fee);
        add(clear);

        add(result);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        try {

            if (e.getSource() == fee) {

                double tuitionFee = Double.parseDouble(t1.getText());
                double labFee = Double.parseDouble(t2.getText());
                double otherFee = Double.parseDouble(t3.getText());

                if (tuitionFee < 0 || labFee < 0 || otherFee < 0) {
                    result.setText("Invalid Fee Details!");
                } else {
                    double totalFee = tuitionFee + labFee + otherFee;
                    result.setText("Total Fee: Rs. " + totalFee);
                }
            }

            else if (e.getSource() == clear) {

                t1.setText("");
                t2.setText("");
                t3.setText("");
                result.setText("Result will be displayed here");
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                this, "Please enter valid numeric values!");
        }
    }

    public static void main(String[] args) {

        new CollegeUtility();
    }
}

