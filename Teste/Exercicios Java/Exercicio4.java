import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// Exercício 4 - Tipo de triângulo
public class Exercicio4 extends JFrame implements ActionListener {

    JLabel rotulo1, rotulo2, rotulo3, resultado;
    JTextField texto1, texto2, texto3;
    JButton botao;

    public Exercicio4() {
        super("Tipo de Triângulo");
        Container tela = getContentPane();
        tela.setLayout(null);

        rotulo1 = new JLabel("Lado 1:");
        rotulo2 = new JLabel("Lado 2:");
        rotulo3 = new JLabel("Lado 3:");
        resultado = new JLabel("");
        resultado.setFont(new Font("Arial", Font.BOLD, 14));

        texto1 = new JTextField(10);
        texto2 = new JTextField(10);
        texto3 = new JTextField(10);

        botao = new JButton("Verificar Tipo");

        rotulo1.setBounds(30, 20, 60, 20);
        rotulo2.setBounds(30, 55, 60, 20);
        rotulo3.setBounds(30, 90, 60, 20);
        texto1.setBounds(90, 20, 120, 20);
        texto2.setBounds(90, 55, 120, 20);
        texto3.setBounds(90, 90, 120, 20);
        botao.setBounds(30, 130, 180, 25);
        resultado.setBounds(240, 55, 200, 20);

        botao.addActionListener(this);

        tela.add(rotulo1); tela.add(rotulo2); tela.add(rotulo3);
        tela.add(texto1); tela.add(texto2); tela.add(texto3);
        tela.add(botao);
        tela.add(resultado);

        setSize(450, 220);
        setResizable(false);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        try {
            double l1 = Double.parseDouble(texto1.getText().replace(",", "."));
            double l2 = Double.parseDouble(texto2.getText().replace(",", "."));
            double l3 = Double.parseDouble(texto3.getText().replace(",", "."));

            if (l1 == l2 && l2 == l3) {
                resultado.setText("Triângulo Equilátero");
            } else if (l1 == l2 || l1 == l3 || l2 == l3) {
                resultado.setText("Triângulo Isósceles");
            } else {
                resultado.setText("Triângulo Escaleno");
            }
        } catch (NumberFormatException erro) {
            resultado.setText("Digite números válidos!");
        }
    }

    public static void main(String args[]) {
        Exercicio4 app = new Exercicio4();
        app.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
