import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class simpleGuiCalculator {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Simple Calculator");
        frame.setSize(300, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        JTextField display = new JTextField();
        display.setEditable(false);
        display.setFont(new Font("Arial", Font.BOLD, 24));
        display.setHorizontalAlignment(JTextField.RIGHT);
        frame.add(display, BorderLayout.NORTH);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 4, 5, 5));
        frame.add(panel, BorderLayout.CENTER);

        String[] buttons = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", "C", "=", "+"
        };

        JButton[] btn = new JButton[16];

        double[] num1 = {0};
        double[] num2 = {0};
        String[] operator = {""};

        for (int i = 0; i < 16; i++) {
            btn[i] = new JButton(buttons[i]);
            btn[i].setFont(new Font("Arial", Font.BOLD, 18));
            panel.add(btn[i]);

            btn[i].addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {

                    String text = ((JButton)e.getSource()).getText();

                    // Number pressed
                    if (text.charAt(0) >= '0' && text.charAt(0) <= '9') {
                        display.setText(display.getText() + text);
                    }

                    // Operator pressed
                    else if (text.equals("+") || text.equals("-") ||
                             text.equals("*") || text.equals("/")) {
                        num1[0] = Double.parseDouble(display.getText());
                        operator[0] = text;
                        display.setText("");
                    }

                    // Equals pressed
                    else if (text.equals("=")) {
                        num2[0] = Double.parseDouble(display.getText());

                        if (operator[0].equals("+"))
                            display.setText("" + (num1[0] + num2[0]));
                        else if (operator[0].equals("-"))
                            display.setText("" + (num1[0] - num2[0]));
                        else if (operator[0].equals("*"))
                            display.setText("" + (num1[0] * num2[0]));
                        else if (operator[0].equals("/")) {
                            if (num2[0] != 0)
                                display.setText("" + (num1[0] / num2[0]));
                            else
                                display.setText("Error");
                        }
                    }

                    // Clear pressed
                    else if (text.equals("C")) {
                        display.setText("");
                        num1[0] = 0;
                        num2[0] = 0;
                        operator[0] = "";
                    }
                }
            });
        }

        frame.setVisible(true);
    }
}
