import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// Exercício 6 - Conversor de temperatura
public class Exercicio6 extends JFrame implements ActionListener {

    JLabel titulo, rotuloC, rotuloF, rotuloK;
    JTextField textoC, textoF, textoK;
    JButton botao;

    public Exercicio6() {
        super("Conversor de Temperatura");
        Container tela = getContentPane();
        tela.setLayout(null);
        tela.setBackground(new Color(212, 214, 222));

        titulo = new JLabel("Conversor de Temperatura");
        titulo.setFont(new Font("Arial", Font.BOLD, 14));
        titulo.setForeground(Color.blue);
        rotuloC = new JLabel("Graus Celsius");
        rotuloF = new JLabel("Graus Fahrenheit");
        rotuloK = new JLabel("Graus Kelvin");

        textoC = new JTextField(10);
        textoF = new JTextField(10);
        textoK = new JTextField(10);
        textoF.setEditable(false);
        textoK.setEditable(false);

        botao = new JButton("Converte");

        titulo.setBounds(100, 20, 200, 20);
        rotuloC.setBounds(40, 70, 120, 20);
        rotuloF.setBounds(40, 110, 120, 20);
        rotuloK.setBounds(40, 150, 120, 20);
        textoC.setBounds(180, 70, 120, 20);
        textoF.setBounds(180, 110, 120, 20);
        textoK.setBounds(180, 150, 120, 20);
        botao.setBounds(130, 200, 100, 25);

        botao.addActionListener(this);

        tela.add(titulo);
        tela.add(rotuloC); tela.add(rotuloF); tela.add(rotuloK);
        tela.add(textoC); tela.add(textoF); tela.add(textoK);
        tela.add(botao);

        setSize(360, 290);
        setResizable(false);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        try {
            double celsius = Double.parseDouble(textoC.getText().replace(",", "."));
            double fahrenheit = (celsius * 9 / 5) + 32;
            double kelvin = celsius + 273.15;
            textoF.setText(String.format("%.2f", fahrenheit));
            textoK.setText(String.format("%.2f", kelvin));
        } catch (NumberFormatException erro) {
            JOptionPane.showMessageDialog(null, "Digite um número válido!");
        }
    }

    public static void main(String args[]) {
        Exercicio6 app = new Exercicio6();
        app.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
