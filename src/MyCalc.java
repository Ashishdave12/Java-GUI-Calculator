import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MyCalc {

    private double total1=0.0;
    private double total2= 0.0;
    private char math_operator;
    private JPanel CALCULATOR;
    private JTextField textDisplay;
    private JButton btnequal;
    private JButton btnmultiply;
    private JButton btntwo;
    private JButton btnthree;
    private JButton btnfive;
    private JButton btneight;
    private JButton btnpoint;
    private JButton btnplus;
    private JButton btnsix;
    private JButton btnnine;
    private JButton btnclear;
    private JButton btnminus;
    private JButton btndivide;
    private JButton btnone;
    private JButton btnfour;
    private JButton btnseven;
    private JButton btnzero;


    private void getoperator (String btnText){
        math_operator = btnText.charAt(0);
        total1 = total1 + Double.parseDouble(textDisplay.getText());
        textDisplay.setText("");
    }

    public MyCalc() {
        btnone.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String btnoneText = textDisplay.getText() + btnone.getText();
                textDisplay.setText(btnoneText);
            }
        });
        btntwo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String btntwoText = textDisplay.getText() + btntwo.getText();
                textDisplay.setText(btntwoText);
            }
        });
        btnthree.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String btnthreeText = textDisplay.getText() + btnthree.getText();
                textDisplay.setText(btnthreeText);
            }
        });
        btnfour.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String btnfourText = textDisplay.getText() + btnfour.getText();
                textDisplay.setText(btnfourText);
            }
        });
        btnfive.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String btnfiveText = textDisplay.getText() + btnfive.getText();
                textDisplay.setText(btnfiveText);
            }
        });
        btnsix.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String btnsixText = textDisplay.getText() + btnsix.getText();
                textDisplay.setText(btnsixText);
            }
        });
        btnseven.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String btnsevenText = textDisplay.getText() + btnseven.getText();
                textDisplay.setText(btnsevenText);
            }
        });
        btneight.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String btneightText = textDisplay.getText() + btneight.getText();
                textDisplay.setText(btneightText);
            }
        });
        btnnine.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String btnnineText = textDisplay.getText() + btnnine.getText();
                textDisplay.setText(btnnineText);
            }
        });
        btnzero.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String btnzeroText = textDisplay.getText() + btnzero.getText();
                textDisplay.setText(btnzeroText);
            }
        });
        btnpoint.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String btnpointText = textDisplay.getText() + btnpoint.getText();
                textDisplay.setText(btnpointText);
            }
        });


        btnequal.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                switch (math_operator)
                {
                    case '+' :
                        total2 = total1 +  Double.parseDouble(textDisplay.getText());
                        break;
                    case '-':
                        total2 = total1 -  Double.parseDouble(textDisplay.getText());
                        break;
                    case '/':
                        total2 = total1 /  Double.parseDouble(textDisplay.getText());
                        break;
                    case '*':
                        total2 = total1 *  Double.parseDouble(textDisplay.getText());
                        break;
                }
                textDisplay.setText(Double.toString(total2));
                total1 = 0;
            }
        });
        btnclear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                total2 =0;
                textDisplay.setText("");
            }
        });
        btnplus.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String button_text = btnplus.getText();
                getoperator(button_text);
            }
        });
        btnminus.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String button_text = btnminus.getText();
                getoperator(button_text);
            }
        });
        btndivide.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String button_text = btndivide.getText();
                getoperator(button_text);
            }
        });
        btnmultiply.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String button_text = btnmultiply.getText();
                getoperator(button_text);
            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("MyCalc");
        frame.setContentPane(new MyCalc().CALCULATOR);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }


}
