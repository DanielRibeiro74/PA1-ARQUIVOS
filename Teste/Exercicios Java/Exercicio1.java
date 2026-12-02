import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// Exercício 1 - Média de 4 notas
public class Exercicio1 extends JFrame implements ActionListener {

    JLabel rotulo1, rotulo2, rotulo3, rotulo4, resultado;
    JTextField texto1, texto2, texto3, texto4;
    JButton botao;

    public Exercicio1() {
        super("Média das Notas");
        Container tela = getContentPane();
        tela.setLayout(null);

        rotulo1 = new JLabel("Nota 1:");
        rotulo2 = new JLabel("Nota 2:");
        rotulo3 = new JLabel("Nota 3:");
        rotulo4 = new JLabel("Nota 4:");
        resultado = new JLabel("Média: ");
        resultado.setFont(new Font("Arial", Font.BOLD, 14));
        resultado.setForeground(Color.blue);

        texto1 = new JTextField(10);
        texto2 = new JTextField(10);
        texto3 = new JTextField(10);
        texto4 = new JTextField(10);

        botao = new JButton("Calcular");

        rotulo1.setBounds(30, 20, 80, 20);
        rotulo2.setBounds(30, 50, 80, 20);
        rotulo3.setBounds(30, 80, 80, 20);
        rotulo4.setBounds(30, 110, 80, 20);
        texto1.setBounds(100, 20, 100, 20);
        texto2.setBounds(100, 50, 100, 20);
        texto3.setBounds(100, 80, 100, 20);
        texto4.setBounds(100, 110, 100, 20);
        botao.setBounds(30, 150, 170, 25);
        resultado.setBounds(30, 190, 200, 20);

        botao.addActionListener(this);

        tela.add(rotulo1); tela.add(rotulo2); tela.add(rotulo3); tela.add(rotulo4);
        tela.add(texto1); tela.add(texto2); tela.add(texto3); tela.add(texto4);
        tela.add(botao);
        tela.add(resultado);

        setSize(260, 280);
        setResizable(false);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        try {
            double n1 = Double.parseDouble(texto1.getText().replace(",", "."));
            double n2 = Double.parseDouble(texto2.getText().replace(",", "."));
            double n3 = Double.parseDouble(texto3.getText().replace(",", "."));
            double n4 = Double.parseDouble(texto4.getText().replace(",", "."));
            double media = (n1 + n2 + n3 + n4) / 4;
            resultado.setText("Média: " + String.format("%.2f", media));
        } catch (NumberFormatException erro) {
            resultado.setText("Digite números válidos!");
        }
    }

    public static void main(String args[]) {
        Exercicio1 app = new Exercicio1();
        app.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
