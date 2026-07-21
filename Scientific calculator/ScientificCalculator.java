import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ScientificCalculator extends JFrame implements ActionListener {

    JTextField display;
    JPanel panel;

    String[] buttons = {
            "7","8","9","/","sqrt",
            "4","5","6","*","x²",
            "1","2","3","-","sin",
            "0",".","=","+","cos",
            "C","Del","log","tan","%"
    };

    double num1 = 0, num2 = 0, result = 0;
    String operator = "";

    public ScientificCalculator() {

        setTitle("Scientific Calculator");
        setSize(450,500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        display = new JTextField();
        display.setFont(new Font("Arial", Font.BOLD, 28));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);

        add(display, BorderLayout.NORTH);

        panel = new JPanel();
        panel.setLayout(new GridLayout(5,5,5,5));

        for(String text : buttons){
            JButton btn = new JButton(text);
            btn.setFont(new Font("Arial",Font.BOLD,18));
            btn.addActionListener(this);
            panel.add(btn);
        }

        add(panel);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e){

        String cmd = e.getActionCommand();

        if(cmd.matches("[0-9]") || cmd.equals(".")){
            display.setText(display.getText()+cmd);
        }

        else if(cmd.equals("C")){
            display.setText("");
            num1=0;
            num2=0;
            result=0;
            operator="";
        }

        else if(cmd.equals("Del")){
            String s = display.getText();
            if(s.length()>0)
                display.setText(s.substring(0,s.length()-1));
        }

        else if(cmd.equals("+") || cmd.equals("-") || cmd.equals("*") || cmd.equals("/")){

            if(!display.getText().isEmpty()){
                num1 = Double.parseDouble(display.getText());
                operator = cmd;
                display.setText("");
            }
        }

        else if(cmd.equals("=")){

            if(display.getText().isEmpty()) return;

            num2 = Double.parseDouble(display.getText());

            switch(operator){

                case "+":
                    result = num1 + num2;
                    break;

                case "-":
                    result = num1 - num2;
                    break;

                case "*":
                    result = num1 * num2;
                    break;

                case "/":
                    if(num2==0){
                        display.setText("Cannot Divide");
                        return;
                    }
                    result = num1 / num2;
                    break;
            }

            display.setText(String.valueOf(result));
        }

        else if(cmd.equals("sqrt")){

            if(display.getText().isEmpty()) return;

            double x = Double.parseDouble(display.getText());
            display.setText(String.valueOf(Math.sqrt(x)));
        }

        else if(cmd.equals("x²")){

            if(display.getText().isEmpty()) return;

            double x = Double.parseDouble(display.getText());
            display.setText(String.valueOf(x*x));
        }

        else if(cmd.equals("sin")){

            if(display.getText().isEmpty()) return;

            double x = Double.parseDouble(display.getText());
            display.setText(String.valueOf(Math.sin(Math.toRadians(x))));
        }

        else if(cmd.equals("cos")){

            if(display.getText().isEmpty()) return;

            double x = Double.parseDouble(display.getText());
            display.setText(String.valueOf(Math.cos(Math.toRadians(x))));
        }

        else if(cmd.equals("tan")){

            if(display.getText().isEmpty()) return;

            double x = Double.parseDouble(display.getText());
            display.setText(String.valueOf(Math.tan(Math.toRadians(x))));
        }

        else if(cmd.equals("log")){

            if(display.getText().isEmpty()) return;

            double x = Double.parseDouble(display.getText());

            if(x<=0){
                display.setText("Invalid");
                return;
            }

            display.setText(String.valueOf(Math.log10(x)));
        }

        else if(cmd.equals("%")){

            if(display.getText().isEmpty()) return;

            double x = Double.parseDouble(display.getText());
            display.setText(String.valueOf(x/100));
        }

    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new ScientificCalculator());

    }
}