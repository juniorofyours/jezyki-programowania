package LaboratoriumCzwarte;

import javax.swing.*;
import java.awt.*;
/*import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.event.MouseInputListener;*/ //nie robie z MouseInputListener, bo wtedy bym musial nadpisac pozostale 4/5 metod
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Lab4Window3 extends JFrame { //klasa dziedziczy po jFrame, czyli juz jest oknem

    private JPanel jpanel;
    //private JLabel jlabel;
    public Lab4Window3() {
        setTitle("Laboratorium 4 - zadanie 3. (kolorowanie tekstu)");
        setSize(500, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        jpanel = new JPanel(); //na nim sa wszystkie przyciski
        setLocationRelativeTo(null);
        jpanel.setLayout(new FlowLayout()); //zamiast "null" wybralem FlowLayout bo automatycznie przy rozciaganiu okna ladnie sie robi
        jpanel.setFocusable(true);
        jpanel.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                jpanel.requestFocusInWindow();
            }
        });
        add(jpanel);

        JTextField textField = new JTextField("Testowanie klawisz", 30); //drugi parametr to rozmiar pola tekstowego
        jpanel.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                int keyCode = e.getKeyCode();

                if(keyCode == KeyEvent.VK_A) {
                    textField.setForeground(Color.RED);
                } else if(keyCode == KeyEvent.VK_B) {
                    textField.setForeground(Color.BLUE);
                } else if(keyCode == KeyEvent.VK_C) {
                    textField.setText("");
                }
            }
        });

        jpanel.add(textField);
        jpanel.requestFocusInWindow();
    }


    public static void main(String[] args) {
        System.out.println("Wspolrzedne:");
        //EDT
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                Lab4Window3 window = new Lab4Window3();
                window.setVisible(true);
            }
        });
    }
}