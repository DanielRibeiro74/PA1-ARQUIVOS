import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// Exercício 3 - Teorema de Pitágoras
public class Exercicio3 extends JFrame implements ActionListener {

    JLabel rotuloA, rotuloB, resultado;
    JTextField textoA, textoB;
    JButton botao;

    public Exercicio3() {
        super("Teorema de Pitágoras");
        Container tela = getContentPane();
        tela.setLayout(null);

        rotuloA = new JLabel("Cateto a:");
        rotuloB = new JLabel("Cateto b:");
        resultado = new JLabel("Hipotenusa c: ");
        resultado.setFont(new Font("Arial", Font.BOLD, 14));
        resultado.setForeground(Color.red);

        textoA = new JTextField(10);
        textoB = new JTextField(10);

        botao = new JButton("Calcular");

        rotuloA.setBounds(30, 20, 80, 20);
        rotuloB.setBounds(30, 50, 80, 20);
        textoA.setBounds(110, 20, 100, 20);
        textoB.setBounds(110, 50, 100, 20);
        botao.setBounds(30, 90, 180, 25);
        resultado.setBounds(30, 130, 250, 20);

        botao.addActionListener(this);

        tela.add(rotuloA); tela.add(rotuloB);
        tela.add(textoA); tela.add(textoB);
        tela.add(botao);
        tela.add(resultado);

        setSize(270, 220);
        setResizable(false);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        try {
            double a = Double.parseDouble(textoA.getText().replace(",", "."));
            double b = Double.parseDouble(textoB.getText().replace(",", "."));
            // c² = a² + b²
            double c = Math.sqrt(a * a + b * b);
            resultado.setText("Hipotenusa c: " + String.format("%.2f", c));
        } catch (NumberFormatException erro) {
            resultado.setText("Digite números válidos!");
        }
    }

    public static void main(String args[]) {
        Exercicio3 app = new Exercicio3();
        app.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
