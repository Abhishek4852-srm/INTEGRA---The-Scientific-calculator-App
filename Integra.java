import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Integra extends JFrame implements ActionListener {
    private JTextField display;
    private double num1 = 0, num2 = 0, result = 0;
    private char operator;
    private boolean isOperatorPressed = false;

    public Integra() {
        setTitle("Integra - Scientific Calculator");
        setSize(500, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Animated background
        AnimatedBackground bg = new AnimatedBackground();
        bg.setLayout(new BorderLayout());
        setContentPane(bg);

        // Display
        display = new JTextField();
        display.setEditable(false);
        display.setHorizontalAlignment(SwingConstants.RIGHT);
        display.setFont(new Font("Segoe UI", Font.BOLD, 32));
        display.setBackground(Color.WHITE);
        display.setForeground(Color.BLACK);
        display.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(display, BorderLayout.NORTH);

        // Buttons
        JPanel panel = new JPanel();
        panel.setOpaque(false);
        panel.setLayout(new GridLayout(6, 5, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] buttons = {
            "C","", "", "", "",
            "^","(", ")","/","sqrt",
            "7", "8", "9", "*", "%",
            "4", "5", "6", "-", "tan",
            "1", "2", "3", "+", "cos",
            "0", ".", "=", "log" ,"sin",
        };

        for (String text : buttons) {
            JButton button = new JButton(text);
            button.setFont(new Font("Segoe UI", Font.BOLD, 20));
            button.setFocusPainted(false);
            button.setForeground(Color.BLACK);
            if (!text.isEmpty()) {
                button.setBackground(Color.BLACK);
            }

            button.addMouseListener(new java.awt.event.MouseAdapter() {
                public void mouseEntered(java.awt.event.MouseEvent evt) {
                    button.setBackground(button.getBackground().brighter());
                }
                public void mouseExited(java.awt.event.MouseEvent evt) {
                    button.setBackground(Color.BLACK);
                }
            });

            if (!text.isEmpty()) {
                button.addActionListener(this);
                panel.add(button);
            } else {
                panel.add(new JLabel(""));
            }
        }

        add(panel, BorderLayout.CENTER);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();

        try {
            // Number or dot
            if ((command.charAt(0) >= '0' && command.charAt(0) <= '9') || command.equals(".")) {
                if (isOperatorPressed) {
                    display.setText("");
                    isOperatorPressed = false;
                }
                display.setText(display.getText() + command);
            }
            // Clear
            else if (command.equals("C")) {
                display.setText("");
                num1 = num2 = result = 0;
            }
            // Operators + basic arithmetic
            else if (command.equals("+") || command.equals("-") || command.equals("*") || command.equals("/") || command.equals("^") || command.equals("%")) {
                num1 = Double.parseDouble(display.getText());
                operator = command.charAt(0);
                isOperatorPressed = true;
            }
            // Equals
            else if (command.equals("=")) {
                num2 = Double.parseDouble(display.getText());
                switch (operator) {
                    case '+': result = num1 + num2; break;
                    case '-': result = num1 - num2; break;
                    case '*': result = num1 * num2; break;
                    case '/': result = num2 != 0 ? num1 / num2 : Double.NaN; break;
                    case '^': result = Math.pow(num1, num2); break;
                    case '%': result = num1 % num2; break;
                }
                display.setText(String.valueOf(result));
                num1 = result;
            }
            // Scientific functions
            else if (command.equals("sqrt")) {
                num1 = Double.parseDouble(display.getText());
                result = Math.sqrt(num1);
                display.setText(String.valueOf(result));
            } else if (command.equals("sin")) {
                num1 = Double.parseDouble(display.getText());
                result = Math.sin(Math.toRadians(num1));
                display.setText(String.valueOf(result));
            } else if (command.equals("cos")) {
                num1 = Double.parseDouble(display.getText());
                result = Math.cos(Math.toRadians(num1));
                display.setText(String.valueOf(result));
            } else if (command.equals("tan")) {
                num1 = Double.parseDouble(display.getText());
                result = Math.tan(Math.toRadians(num1));
                display.setText(String.valueOf(result));
            } else if (command.equals("log")) {
                num1 = Double.parseDouble(display.getText());
                result = Math.log10(num1);
                display.setText(String.valueOf(result));
            }
        } catch (Exception ex) {
            display.setText("Error");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Integra().setVisible(true);
        });
    }
}

// Animated background
class AnimatedBackground extends JPanel implements ActionListener {
    private Timer timer;
    private int offset = 0;

    public AnimatedBackground() {
        timer = new Timer(30, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        GradientPaint gp = new GradientPaint(0, offset, new Color(200, 220, 255),
                getWidth(), getHeight(), new Color(180, 200, 255), true);
        g2.setPaint(gp);
        g2.fillRect(0, 0, getWidth(), getHeight());

        g2.setColor(new Color(255, 255, 255, 120));
        for (int i = 0; i < 15; i++) {
            int x = (i * 60 + offset * 2) % getWidth();
            int y = (i * 40 + offset * 3) % getHeight();
            g2.fillOval(x, y, 30, 30);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        offset += 2;
        repaint();
    }
}
