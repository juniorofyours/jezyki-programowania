package LaboratoriumCzwarte;

import javax.swing.*;
import java.awt.*;
/*import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.event.MouseInputListener;*/ //nie robie z MouseInputListener, bo wtedy bym musial nadpisac pozostale 4/5 metod
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;



public class Lab4Window2 extends JPanel { //jest to panel, a nie okno. okno trzeba zrobic

    private int coordinateOfSquare_X = 100, coordinateOfSquare_Y = 100;
    private int coordinateOfCircle_X = 100, coordinateOfCircle_Y = 200;
    private int sizeOfSquare = 50, diameterOfCircle = 50;
    private int cursorOffset_X, cursorOffset_Y;
    enum Figure {SQUARE, CIRCLE};
    private Figure shape = null;

    public Lab4Window2() {
        setPreferredSize(new Dimension(500, 500)); //preferowany rozmiar (aby window.pack() nie zepsulo)
        setBackground(Color.LIGHT_GRAY);

        MouseAdapter givenOperationsOfMouse = new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                int param_X=e.getX(), param_Y=e.getY();

                //klikniecia wewnatrz figur
                if(param_X <= sizeOfSquare + coordinateOfSquare_X && param_X >= coordinateOfSquare_X) {
                    if (param_Y <= sizeOfSquare + coordinateOfSquare_Y && param_Y >= coordinateOfSquare_Y) {
                        shape = Figure.SQUARE;
                        cursorOffset_X = param_X - coordinateOfSquare_X;
                        cursorOffset_Y = param_Y - coordinateOfSquare_Y;
                    }
                }

                int centerOfCircle_X = coordinateOfCircle_X + diameterOfCircle/2;
                int centerOfCircle_Y = coordinateOfCircle_Y + diameterOfCircle/2;
                double hypotenuse = Math.hypot(param_X - centerOfCircle_X, param_Y - centerOfCircle_Y); // hypotenuse - przeciprostokatna

                if(hypotenuse <= diameterOfCircle/2) {
                    shape = Figure.CIRCLE;
                    cursorOffset_X = param_X - coordinateOfCircle_X;
                    cursorOffset_Y = param_Y - coordinateOfCircle_Y;
                }

            }

            @Override
            public void mouseDragged(MouseEvent e) {
                if(Figure.SQUARE.equals(shape)) {
                    coordinateOfSquare_X = e.getX() - cursorOffset_X;
                    coordinateOfSquare_Y = e.getY() - cursorOffset_Y;
                    repaint(); //przerysowywanie z ruchem kursora trzymajacego figure
                } else if(Figure.CIRCLE.equals(shape)) {
                    coordinateOfCircle_X = e.getX() - cursorOffset_X;
                    coordinateOfCircle_Y = e.getY() - cursorOffset_Y;
                    repaint(); //przerysowywanie z ruchem kursora trzymajacego figure
                }
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                //wypuszczenie figury:
                shape = null;
            }
        };

        addMouseListener(givenOperationsOfMouse);
        addMouseMotionListener(givenOperationsOfMouse);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        //warstwa dolna
        g.setColor(Color.YELLOW);
        g.fillOval(coordinateOfCircle_X, coordinateOfCircle_Y, diameterOfCircle, diameterOfCircle);

        //warstwa gorna
        g.setColor(Color.PINK);
        g.fillRect(coordinateOfSquare_X, coordinateOfSquare_Y, sizeOfSquare, sizeOfSquare);
    }

        //main mozna wsadzic w Kanwe (u mnie to Lab4Window2), kiedy uzywa sie zasmej kanwy bez zadnych innych paneli i paskow
    public static void main(String[] args) {
        //EDT
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                //podstawowe linie z jframe przeniesione dotad:
                JFrame window = new JFrame("Laboratorium 4 - zadanie 2. (rysowanie i figury)");
                    //brak window.setSize(500, 500); !!!!!
                window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                window.add(new Lab4Window2()); // w sumie, glupio nazywac to Lab4Window2, ale juz zostawie, aby se nie mieszalo

                window.pack(); //automatycznie ustawia rozmiar okna jframe
                window.setLocationRelativeTo(null);
                window.setVisible(true);
            }
        });
    }
}
