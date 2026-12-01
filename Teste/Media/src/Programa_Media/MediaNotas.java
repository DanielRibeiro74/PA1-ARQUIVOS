package Programa_Media;
import java.awt.*;
import javax.swing.*;

public class MediaNotas extends JFrame {
    JLabel Texto1, Texto2, Texto3, Texto4;
    JTextField Nota1, Nota2, Nota3, Nota4;
    public MediaNotas(){
        super("Nossa primeira janela");
        Container tela = getContentPane();
        setLayout(null);
        Texto1 = new JLabel("Nota 1");
        Texto2 = new JLabel("Nota 2");
        Texto3 = new JLabel("Nota 3");
        Texto4 = new JLabel("Nota 4");
        Nota1 = new JTextField(10);
        Nota2 = new JTextField(10);
        Nota3 = new JTextField(10);
        Nota4 = new JTextField(10);
        Texto1.setBounds(50, 20, 80, 20);
        Texto2.setBounds(50, 60, 80, 20);
        Texto3.setBounds(50, 100, 80, 20);
        Texto4.setBounds(50, 140, 80, 20);
        Nota1.setBounds(110,20,20,20);
        Nota2.setBounds(110,60,20,20);
        Nota3.setBounds(110,100,20,20);
        Nota4.setBounds(110,140,20,20);
        tela.add(Texto1);
        tela.add(Texto2);
        tela.add(Texto3);
        tela.add(Texto4);
        tela.add(Nota1);
        tela.add(Nota2);
        tela.add(Nota3);
        tela.add(Nota4);
        setSize(400, 250);
        setVisible(true);
        setLocationRelativeTo(null);
    }
}
