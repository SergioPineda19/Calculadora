
package gui4;
import javax.swing.*;
import java.awt.*;
public class Gui4 {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(()->{
            calculadora calc = new calculadora();
            JFrame frame= new JFrame("Calculadora");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(350,500);
            frame.setLocationRelativeTo(null);
            
            JPanel panelA = new JPanel(new BorderLayout(8,8));
            panelA.setBackground(Color.DARK_GRAY);
            JTextField resultado = new JTextField(8);
            resultado.setBackground(Color.black);
            resultado.setHorizontalAlignment(JTextField.RIGHT);
            resultado.setEditable(false);
            resultado.setPreferredSize(new Dimension(0,60));
            resultado.setFont(new Font("SansSerif", Font.PLAIN,24));
            resultado.setForeground(Color.white);
            
            JPanel panelB = new JPanel(new GridLayout(4,4,4,4));
            panelB.setBackground(Color.DARK_GRAY);
            JButton uno = new JButton("1");
            JButton dos = new JButton("2");
            JButton tres = new JButton("3");
            JButton suma = new JButton("+");
            
            JButton cuatro = new JButton("4");
            JButton cinco = new JButton("5");
            JButton seis = new JButton("6");
            JButton resta = new JButton("-");
            
            JButton siete = new JButton("7");
            JButton ocho = new JButton("8");
            JButton nueve = new JButton("9");
            JButton multiplicacion = new JButton("x");
            
            JButton cero = new JButton("0");
            JButton punto = new JButton(".");
            JButton division = new JButton("÷");
            JButton igual = new JButton("=");
            
            JButton [] acciones = {uno,dos,tres,suma,cuatro,cinco,seis,resta,siete,ocho,nueve,multiplicacion,cero,punto,division,igual};
            Font fuenteBotones = new Font("SansSerif",Font.BOLD,24);
            Color colorFondo = new Color(45,45,48);
            Color colorTexto = Color.white;
            for (JButton btn : acciones) {
                btn.setFont(fuenteBotones);
                btn.setBackground(colorFondo);
                btn.setForeground(colorTexto);
                btn.setFocusPainted(false);
            }
            //Fila 1
            panelA.add(resultado,BorderLayout.NORTH);
            panelB.add(uno);
            panelB.add(dos);
            panelB.add(tres);
            panelB.add(suma);
            //Fila 2
            panelB.add(cuatro);
            panelB.add(cinco);
            panelB.add(seis);
            panelB.add(resta);
            //Fila 3
            panelB.add(siete);
            panelB.add(ocho);
            panelB.add(nueve);
            panelB.add(multiplicacion);
            //Fila 4
            panelB.add(cero);
            panelB.add(punto);
            panelB.add(division);
            panelB.add(igual);
            
            frame.add(panelA,BorderLayout.NORTH);
            frame.add(panelB,BorderLayout.CENTER);
            frame.setVisible(true);
            //Numeros
            uno.addActionListener(e-> resultado.setText(resultado.getText()+"1"));
            dos.addActionListener(e-> resultado.setText(resultado.getText()+"2"));
            tres.addActionListener(e-> resultado.setText(resultado.getText()+"3"));
            cuatro.addActionListener(e-> resultado.setText(resultado.getText()+"4"));
            cinco.addActionListener(e-> resultado.setText(resultado.getText()+"5"));
            seis.addActionListener(e-> resultado.setText(resultado.getText()+"6"));
            siete.addActionListener(e->resultado.setText(resultado.getText()+"7"));
            ocho.addActionListener(e-> resultado.setText(resultado.getText()+"8"));
            nueve.addActionListener(e->resultado.setText(resultado.getText()+"9"));
            cero.addActionListener(e->resultado.setText(resultado.getText()+"0"));
            //Punto
            punto.addActionListener(e->{
                if (!resultado.getText().contains(".")) {
                    resultado.setText(resultado.getText()+".");
                }
            });
            //Suma
            suma.addActionListener(e->{
                if (!resultado.getText().isEmpty()) {
                    calc.num1=Double.parseDouble(resultado.getText());
                    calc.operador="+";
                    resultado.setText("");
                }
            });
            //Resta
            resta.addActionListener(e->{
                if (!resultado.getText().isEmpty()) {
                    calc.num1=Double.parseDouble(resultado.getText());
                    calc.operador="-";
                    resultado.setText("");
                }
            });
            //Multiplicacion
            multiplicacion.addActionListener(e->{
                if (!resultado.getText().isEmpty()) {
                    calc.num1=Double.parseDouble(resultado.getText());
                    calc.operador="*";
                    resultado.setText("");
                }
            });
            //Division
           division.addActionListener(e->{
                if (!resultado.getText().isEmpty()) {
                    calc.num1=Double.parseDouble(resultado.getText());
                    calc.operador="÷";
                    resultado.setText("");
                }
            });
           //Igual
           igual.addActionListener(e -> {
                if (!resultado.getText().isEmpty() && !calc.operador.isEmpty()) {
                    try {
                        calc.num2 = Double.parseDouble(resultado.getText());
                        double total = calc.calcular();
                        resultado.setText(String.valueOf(total));
                        calc.operador = "";
                    } catch (ArithmeticException ex) {
                        JOptionPane.showMessageDialog(frame, ex.getMessage());
                        resultado.setText("");
                        calc.operador = "";
                    }
                }
            });
        });
    }
}
