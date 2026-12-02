import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// Exercício 2 - Fórmula de Bhaskara
public class Exercicio2 extends JFrame implements ActionListener {

    JLabel titulo, rotuloA, rotuloB, rotuloC, rotuloX1, rotuloX2;
    JTextField textoA, textoB, textoC, textoX1, textoX2;
    JButton botao;

    public Exercicio2() {
        super("Fórmula de Bhaskara");
        Container tela = getContentPane();
        tela.setLayout(null);
        tela.setBackground(Color.white);

        titulo = new JLabel("Fórmula de Bhaskara (ax² + bx + c = 0)");
        titulo.setFont(new Font("Arial", Font.BOLD, 14));
        rotuloA = new JLabel("Valor de a:");
        rotuloB = new JLabel("Valor de b:");
        rotuloC = new JLabel("Valor de c:");
        rotuloX1 = new JLabel("x':");
        rotuloX2 = new JLabel("x'':");

        textoA = new JTextField(10);
        textoB = new JTextField(10);
        textoC = new JTextField(10);
        textoX1 = new JTextField(10);
        textoX2 = new JTextField(10);
        textoX1.setEditable(false);
        textoX2.setEditable(false);

        botao = new JButton("Calcular");

        titulo.setBounds(20, 10, 300, 20);
        rotuloA.setBounds(20, 50, 80, 20);
        rotuloB.setBounds(20, 80, 80, 20);
        rotuloC.setBounds(20, 110, 80, 20);
        textoA.setBounds(110, 50, 120, 20);
        textoB.setBounds(110, 80, 120, 20);
        textoC.setBounds(110, 110, 120, 20);
        botao.setBounds(20, 145, 210, 25);
        rotuloX1.setBounds(20, 185, 80, 20);
        rotuloX2.setBounds(20, 215, 80, 20);
        textoX1.setBounds(110, 185, 120, 20);
        textoX2.setBounds(110, 215, 120, 20);

        botao.addActionListener(this);

        tela.add(titulo);
        tela.add(rotuloA); tela.add(rotuloB); tela.add(rotuloC);
        tela.add(textoA); tela.add(textoB); tela.add(textoC);
        tela.add(botao);
        tela.add(rotuloX1); tela.add(rotuloX2);
        tela.add(textoX1); tela.add(textoX2);

        setSize(340, 300);
        setResizable(false);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        try {
            double a = Double.parseDouble(textoA.getText().replace(",", "."));
            double b = Double.parseDouble(textoB.getText().replace(",", "."));
            double c = Double.parseDouble(textoC.getText().replace(",", "."));

            if (a == 0) {
                JOptionPane.showMessageDialog(null, "O valor de a não pode ser zero!");
                return;
            }

            double delta = b * b - 4 * a * c;

            if (delta < 0) {
                textoX1.setText("Sem raiz real");
                textoX2.setText("Sem raiz real");
            } else {
                double x1 = (-b + Math.sqrt(delta)) / (2 * a);
                double x2 = (-b - Math.sqrt(delta)) / (2 * a);
                textoX1.setText(String.format("%.2f", x1));
                textoX2.setText(String.format("%.2f", x2));
            }
        } catch (NumberFormatException erro) {
            JOptionPane.showMessageDialog(null, "Digite números válidos!");
        }
    }

    public static void main(String args[]) {
        Exercicio2 app = new Exercicio2();
        app.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
