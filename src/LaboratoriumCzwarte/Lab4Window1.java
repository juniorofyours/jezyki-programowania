package LaboratoriumCzwarte;

import javax.swing.*;
import java.awt.*;
/*import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.event.MouseInputListener;*/
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;


public class Lab4Window1 extends JFrame { //klasa dziedziczy po jFrame, czyli juz jest oknem

    private JPanel jpanel;
    //private JLabel jlabel;
    public Lab4Window1() {
        setTitle("Laboratorium 4 - zadanie 1. (współrzędne)");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        jpanel = new JPanel(); //na nim sa wszystkie przyciski
        setLocationRelativeTo(null);
        jpanel.setLayout(new FlowLayout()); //zamiast "null" wybralem FlowLayout bo automatycznie przy rozciaganiu okna ladnie sie robi: elementy uklada obok siebie
        add(jpanel);

        JTextField textfield = new JTextField("Wyświetlanie współrzędnych.", 30); //drugi parametr to rozmiar pola tekstowego
            //dodanie mouseListenera do text fielda, aby wyswietlalo wspolrzedne przy kliknieciu tego pola
        textfield.addMouseListener(new MouseAdapter() {

                //wazny komentarz do tego zadania:
                //dla mouseClicked():
                //jezeli klikne mysza, ale nie wypuszcze mysz i rusze do innego piksela, to nie wyswietla sie w konsoli to klikniecie
                //dla mousePressed jest inaczej

            @Override
            public void mousePressed(MouseEvent e) {
                    //wspolrzedne podpiete do textfield (sa wzgledem tego textfield):
                int coordinate_X = e.getX();
                int coordinate_Y = e.getY();
                int onScreenCoordinate_X = e.getXOnScreen();
                int onScreenCoordinate_Y = e.getYOnScreen();
                    //wyswietlsnie w kosnoli:
                System.out.println("Klikniecie w punkcie P1( " + coordinate_X + ", " + coordinate_Y + " ) wzgledem ramki, P2( " + onScreenCoordinate_X + ", " + onScreenCoordinate_Y + " ) wzgledem ekranu.");
            }
        });

        jpanel.add(textfield);
    }


    public static void main(String[] args) {
        System.out.println("Wspolrzedne:");
        //EDT
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                Lab4Window1 window = new Lab4Window1();
                window.setVisible(true);
            }
        });
    }
}
