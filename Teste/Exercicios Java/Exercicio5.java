import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// Exercício 5 - Cálculo do IMC
public class Exercicio5 extends JFrame implements ActionListener {

    JLabel rotuloPeso, rotuloAltura, resultado;
    JTextField textoPeso, textoAltura;
    JButton botao;

    public Exercicio5() {
        super("Cálculo do IMC");
        Container tela = getContentPane();
        tela.setLayout(null);

        rotuloPeso = new JLabel("Peso (kg):");
        rotuloAltura = new JLabel("Altura (m):");
        resultado = new JLabel("");
        resultado.setFont(new Font("Arial", Font.BOLD, 14));
        resultado.setForeground(Color.blue);

        textoPeso = new JTextField(10);
        textoAltura = new JTextField(10);

        botao = new JButton("Calcular IMC");

        rotuloPeso.setBounds(30, 20, 80, 20);
        rotuloAltura.setBounds(30, 55, 80, 20);
        textoPeso.setBounds(120, 20, 100, 20);
        textoAltura.setBounds(120, 55, 100, 20);
        botao.setBounds(30, 95, 190, 25);
        resultado.setBounds(30, 135, 300, 40);

        botao.addActionListener(this);

        tela.add(rotuloPeso); tela.add(rotuloAltura);
        tela.add(textoPeso); tela.add(textoAltura);
        tela.add(botao);
        tela.add(resultado);

        setSize(340, 230);
        setResizable(false);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        try {
            double peso = Double.parseDouble(textoPeso.getText().replace(",", "."));
            double altura = Double.parseDouble(textoAltura.getText().replace(",", "."));

            double imc = peso / (altura * altura);
            String texto = "IMC: " + String.format("%.2f", imc) + " - ";

            if (imc < 18.5) {
                texto = texto + "Abaixo do peso";
            } else if (imc < 25) {
                texto = texto + "Peso ideal";
            } else {
                texto = texto + "Acima do peso ideal";
            }
            resultado.setText(texto);
        } catch (NumberFormatException erro) {
            resultado.setText("Digite números válidos!");
        }
    }

    public static void main(String args[]) {
        Exercicio5 app = new Exercicio5();
        app.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
