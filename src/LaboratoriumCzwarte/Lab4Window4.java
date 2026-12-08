package LaboratoriumCzwarte;

import javax.swing.*; //w tym Timer
import java.awt.*;
/*import java.awt.event.ActionEvent;
import javax.swing.event.MouseInputListener;*/ //nie robie z MouseInputListener, bo wtedy bym musial nadpisac pozostale 4/5 metod
import java.awt.event.ActionListener; //do przyciskow LUB timera
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.ActionEvent;

public class Lab4Window4 extends JPanel implements ActionListener { //jest to panel, a nie okno. okno trzeba zrobic

    private int coordinateOfSquare_X = 100, coordinateOfSquare_Y = 100;
    private int coordinateOfCircle_X = 100, coordinateOfCircle_Y = 200;
    private int sizeOfSquare = 50, diameterOfCircle = 50;
    private int centerOfCircle_X = coordinateOfCircle_X + diameterOfCircle/2;
    private int centerOfCircle_Y = coordinateOfCircle_Y + diameterOfCircle/2;

    //przesuniecie do punktu na okregu (dla przekatnej)
    private int angle = (int) Math.round(diameterOfCircle/2 * Math.cos(Math.PI / 4));
    enum Figure {SQUARE, CIRCLE};
    private Figure chosenShape = null;
    private int delta_X = 0, delta_Y = 0; //predkosci
    Timer timer;

    public Lab4Window4() {
        setPreferredSize(new Dimension(500, 500)); //preferowany rozmiar (aby window.pack() nie zepsulo)
        setBackground(Color.DARK_GRAY);
        timer = new Timer(20, this); //20 milisekund, w tej kanwie

        addMouseListener(new MouseAdapter() {
            @Override //override wewnatrz konstr. bo tworzymy obiekt anonimowej klasy, pozostale override'y to sa implementacje klas (np Kanwa zawsze sprawdza, co sie dzieje na plotnie, wiec sama klasa ma miec implementacje obowiazkowa niektorych metod)
            public void mousePressed(MouseEvent e) {
                int param_X=e.getX(), param_Y=e.getY();

                //klikniecia wewnatrz figur
                if(param_X <= sizeOfSquare + coordinateOfSquare_X && param_X >= coordinateOfSquare_X) {
                    if (param_Y <= sizeOfSquare + coordinateOfSquare_Y && param_Y >= coordinateOfSquare_Y) {
                        chosenShape = Figure.SQUARE;

                        if(param_X - coordinateOfSquare_X >= param_Y - coordinateOfSquare_Y) { //jezeli jest po prawej stronie przekatnej
                            delta_X=1;
                            delta_Y=0;
                        } else { //jezeli jest po lewej stronie przekatnej
                            delta_X=0;
                            delta_Y=1;
                        }
                        timer.start();
                    }
                }

                double hypotenuse = Math.hypot(param_X - centerOfCircle_X, param_Y - centerOfCircle_Y); // hypotenuse - przeciprostokatna


                if(hypotenuse <= diameterOfCircle/2) {
                    chosenShape = Figure.CIRCLE;

                    if(param_X>=centerOfCircle_X) { //jezeli jest po prawej stronie srednicy
                        delta_X=1;
                        delta_Y=0;
                    } else { //jezeli jest po lewej stronie srednicy
                        delta_X=0;
                        delta_Y=1;
                    }
                    timer.start();
                }
            }
        });
    };

    @Override
    public void actionPerformed(ActionEvent e) {
        if(Figure.SQUARE.equals(chosenShape)) {
            coordinateOfSquare_X += delta_X;
            coordinateOfSquare_Y += delta_Y;

            if(coordinateOfSquare_X > getWidth()) //szerokosc plotna
                coordinateOfSquare_X = - sizeOfSquare;
            if(coordinateOfSquare_Y > getHeight())
                coordinateOfSquare_Y = - sizeOfSquare;

        } else if(Figure.CIRCLE.equals(chosenShape)) {
            coordinateOfCircle_X += delta_X;
            coordinateOfCircle_Y += delta_Y;
            centerOfCircle_X = coordinateOfCircle_X + diameterOfCircle/2;
            centerOfCircle_Y = coordinateOfCircle_Y + diameterOfCircle/2;

            if(coordinateOfCircle_X > getWidth()) //szerokosc plotna
                coordinateOfCircle_X = - diameterOfCircle;
            if(coordinateOfCircle_Y > getHeight())
                coordinateOfCircle_Y = - diameterOfCircle;

        }
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        //warstwa dolna
        g.setColor(Color.ORANGE);
        g.fillRect(coordinateOfSquare_X, coordinateOfSquare_Y, sizeOfSquare, sizeOfSquare);

        g.setColor(Color.WHITE);
        g.drawLine(coordinateOfSquare_X, coordinateOfSquare_Y, coordinateOfSquare_X + sizeOfSquare, coordinateOfSquare_Y + sizeOfSquare);


        //warstwa gorna
        g.setColor(Color.CYAN);
        g.fillOval(coordinateOfCircle_X, coordinateOfCircle_Y, diameterOfCircle, diameterOfCircle);

        g.setColor(Color.BLACK);
        g.drawLine(centerOfCircle_X - angle, centerOfCircle_Y - angle, centerOfCircle_X + angle, centerOfCircle_Y + angle);

    }

        //main mozna wsadzic w Kanwe (u mnie to Lab4Window2), kiedy uzywa sie zasmej kanwy bez zadnych innych paneli i paskow
    public static void main(String[] args) {
        //EDT
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                //podstawowe linie z jframe przeniesione dotad:
                JFrame window = new JFrame("Laboratorium 4 - zadanie 4. (prosta animacja)");
                //brak window.setSize(500, 500); !!!!!
                window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                window.add(new Lab4Window4());

                window.pack(); //automatycznie ustawia rozmiar okna jframe
                window.setLocationRelativeTo(null);
                window.setVisible(true);
            }
        });
    }
}