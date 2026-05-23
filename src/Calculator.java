import java.awt.*;
import java.awt.event.*;
import java.util.Arrays;
import javax.swing.*;
import javax.swing.border.LineBorder;

public class Calculator {
    int boardwidth = 360;
    int boardheight = 540;

    Color customLightGrey = new Color(212, 212, 210);
    Color customDarkGrey = new Color(80, 80, 80);
    Color customBlack = new Color(28, 28, 28);
    Color customOrange = new Color(255, 149, 0);

    String[] buttonValues = {
            "AC", "±", "%", "÷",
            "7", "8", "9", "×",
            "4", "5", "6", "-",
            "1", "2", "3", "+",
            "0", ".", "√", "="
    };

    String[] rightsymbols = { "÷", "×", "-", "+", "=" };
    String[] topsymbols = { "AC", "±", "%" };

    JFrame frame = new JFrame("Calculator");
    JLabel displayLabel = new JLabel();
    JPanel displayPanel = new JPanel();
    JPanel buttonPanel = new JPanel();

    // A+B,A-B, A*B, A/B
    String A = "0";
    String operator = null;
    String B = null;

    Calculator() {
        frame.setSize(boardwidth, boardheight);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        displayLabel.setBackground(customBlack);
        displayLabel.setForeground(Color.WHITE);
        displayLabel.setFont(new Font("Arial", Font.PLAIN, 80));
        displayLabel.setHorizontalAlignment(JLabel.RIGHT);
        displayLabel.setText("0");
        displayLabel.setOpaque(true);

        displayPanel.setLayout(new BorderLayout());
        displayPanel.add(displayLabel);
        frame.add(displayPanel, BorderLayout.NORTH);

        buttonPanel.setLayout(new GridLayout(5, 4));
        buttonPanel.setBackground(customBlack);
        frame.add(buttonPanel);

        for (int i = 0; i < buttonValues.length; i++) {
            JButton button = new JButton();
            String buttonvalue = buttonValues[i];
            button.setFont(new Font("Arial", Font.PLAIN, 30));
            button.setText(buttonvalue);
            button.setFocusable(false);
            buttonPanel.add(button);
            button.setBorder(new LineBorder(customBlack));

            if (Arrays.asList(topsymbols).contains(buttonvalue)) {
                button.setBackground(customLightGrey);
                button.setForeground(customBlack);
            } else if (Arrays.asList(rightsymbols).contains(buttonvalue)) {
                button.setBackground(customOrange);
                button.setForeground(Color.WHITE);
            } else {
                button.setBackground(customDarkGrey);
                button.setForeground(Color.WHITE);
            }
            button.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    JButton button = (JButton) e.getSource();
                    String buttonvalue = button.getText();

                    if (Arrays.asList(rightsymbols).contains(buttonvalue)) {
                        if (buttonvalue.equals("=")) {
                            if (A != null && operator != null) {
                                B = displayLabel.getText();
                                double numA = Double.parseDouble(A);
                                double numB = Double.parseDouble(B);

                                if (operator.equals("+")) {
                                    displayLabel.setText(removeZeroDecimal(numA + numB));
                                } else if (operator.equals("×")) {
                                    displayLabel.setText(removeZeroDecimal(numA * numB));
                                } else if (operator.equals("-")) {
                                    displayLabel.setText(removeZeroDecimal(numA - numB));
                                } else if (operator.equals("÷")) {
                                    if (numB != 0) {
                                        displayLabel.setText(removeZeroDecimal(numA / numB));
                                    }
                                }
                                A = displayLabel.getText();
                                operator = null;
                                B = null;
                            }
                        } else if ("+×-÷".contains(buttonvalue)) {
                            A = displayLabel.getText();
                            displayLabel.setText("0");
                            operator = buttonvalue;
                            B = "0";
                        }
                    } else if (Arrays.asList(topsymbols).contains(buttonvalue)) {
                        if (buttonvalue.equals("AC")) {
                            clearall();
                            displayLabel.setText("0");
                        } else if (buttonvalue.equals("±")) {
                            double numdisplay = Double.parseDouble(displayLabel.getText());
                            numdisplay *= -1;
                            displayLabel.setText(removeZeroDecimal(numdisplay));
                        } else if (buttonvalue.equals("%")) {
                            double numdisplay = Double.parseDouble(displayLabel.getText());
                            numdisplay /= 100;
                            displayLabel.setText(removeZeroDecimal(numdisplay));
                        }
                    } else if (buttonvalue.equals("√")) {
                        double numdisplay = Double.parseDouble(displayLabel.getText());
                        if (numdisplay >= 0) {
                            displayLabel.setText(removeZeroDecimal(Math.sqrt(numdisplay)));
                        }
                    } else { // digits or .
                        if (buttonvalue.equals(".")) {
                            if (!displayLabel.getText().contains(buttonvalue)) {
                                displayLabel.setText(displayLabel.getText() + buttonvalue);
                            }
                        } else if ("0123456789".contains(buttonvalue)) {
                            if (displayLabel.getText().equals("0")) {
                                displayLabel.setText(buttonvalue);
                            } else {
                                displayLabel.setText(displayLabel.getText() + buttonvalue);
                            }
                        }

                    }
                }
            });
        }

        frame.setVisible(true);
    }

    void clearall() {
        A = "0";
        operator = null;
        B = null;
        displayLabel.setText("0");
    }

    String removeZeroDecimal(double numDisplay) {
        if (numDisplay % 1 == 0) {
            return Integer.toString((int) numDisplay);
        } else {
            return String.valueOf(numDisplay);
        }
    }
}
