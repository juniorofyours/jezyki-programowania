package LaboratoriumCzwarte;

import javax.swing.*; //w tym BorderFactory
import java.awt.*;
/*import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.event.MouseInputListener;*/ //nie robie z MouseInputListener, bo wtedy bym musial nadpisac pozostale 4/5 metod
import java.awt.event.MouseListener;
import java.awt.event.MouseWheelListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;

public class Lab4Window5 extends JFrame{

    private JLabel statusLabel;

    class KanwaZad5 extends JPanel implements MouseListener, MouseWheelListener { //jest to panel, a nie okno. okno trzeba zrobic

        private int coordinateOfSquare_X = 100, coordinateOfSquare_Y = 100;
        private int coordinateOfCircle_X = 100, coordinateOfCircle_Y = 200;
        private int sizeOfSquare = 50, diameterOfCircle = 50;
        enum Figure {SQUARE, CIRCLE};
        private Figure chosenShape = null;
        private int maxSize = 100, minSize = 20;

        public KanwaZad5() {
            setPreferredSize(new Dimension(425, 300)); //preferowany rozmiar (aby window.pack() nie zepsulo)
            setBackground(Color.WHITE);
            addMouseListener(this);
            addMouseWheelListener(this);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            //warstwa dolna
            if(Figure.SQUARE.equals(chosenShape)) {
                g.setColor(new Color(73, 186, 182));
                g.fillRect(coordinateOfSquare_X, coordinateOfSquare_Y, sizeOfSquare, sizeOfSquare);

                g.setColor(new Color(0, 174, 237));
                g.drawRect(coordinateOfSquare_X - 2, coordinateOfSquare_Y - 2, sizeOfSquare + 3, sizeOfSquare + 3);
            } else {
                g.setColor(new Color(0, 174, 237));
                g.fillRect(coordinateOfSquare_X, coordinateOfSquare_Y, sizeOfSquare, sizeOfSquare);
            }

            //warstwa gorna
            if(Figure.CIRCLE.equals(chosenShape)) {
                g.setColor(new Color(130, 107, 169));
                g.fillOval(coordinateOfCircle_X, coordinateOfCircle_Y, diameterOfCircle, diameterOfCircle);

                g.setColor(new Color(170, 153, 197));
                g.drawOval(coordinateOfCircle_X - 2, coordinateOfCircle_Y - 2, diameterOfCircle + 4, diameterOfCircle + 4);
            } else {
                g.setColor(new Color(170, 153, 197));
                g.fillOval(coordinateOfCircle_X, coordinateOfCircle_Y, diameterOfCircle, diameterOfCircle);
            }
        }

        @Override //nr1
        public void mouseEntered(MouseEvent e) {
            statusLabel.setText("Obszar płótna");
        }

        @Override //nr2
        public void mouseExited(MouseEvent e) {
            statusLabel.setText("Obszar poza płótnem");
        }

        @Override //nr3
        public void mousePressed(MouseEvent e) {
            int param_X=e.getX(), param_Y=e.getY();

            int centerOfCircle_X = coordinateOfCircle_X + diameterOfCircle/2;
            int centerOfCircle_Y = coordinateOfCircle_Y + diameterOfCircle/2;
            double hypotenuse = Math.hypot(param_X - centerOfCircle_X, param_Y - centerOfCircle_Y); // hypotenuse - przeciprostokatna
            //klikniecia wewnatrz figur
            if(param_X <= sizeOfSquare + coordinateOfSquare_X && param_X >= coordinateOfSquare_X && param_Y <= sizeOfSquare + coordinateOfSquare_Y && param_Y >= coordinateOfSquare_Y) {
                    chosenShape = Figure.SQUARE;
                    repaint();
                    statusLabel.setText("Kwadrat");
            } else if(hypotenuse <= diameterOfCircle/2) {
                chosenShape = Figure.CIRCLE;
                repaint();
                statusLabel.setText("Koło");
            } else {
                chosenShape = null;
                repaint();
                statusLabel.setText("Nie wybrano figury");
            }
        }

        @Override //nr5
        public void mouseReleased(MouseEvent e) {
            if(Figure.CIRCLE.equals(chosenShape))
                statusLabel.setText("Wybrana figura: koło");
            else if(Figure.SQUARE.equals(chosenShape))
                statusLabel.setText("Wybrana figura: kwadrat");
            else
                statusLabel.setText("Brak wybranej figury");
        }

        @Override
        public void mouseWheelMoved(MouseWheelEvent e) {
            int change = - e.getWheelRotation() * 5;
            if(Figure.SQUARE.equals(chosenShape)) {
                sizeOfSquare = Math.max(Math.min(sizeOfSquare + change, maxSize), minSize);
                statusLabel.setText("Rozmiar kwadratu sie zmienil");
            }
            else if(Figure.CIRCLE.equals(chosenShape)) {
                diameterOfCircle = Math.max(Math.min(diameterOfCircle + change, maxSize), minSize);
                statusLabel.setText("Rozmiar koła sie zmienil");
            } else {
                statusLabel.setText("Żadna figura nie zmieniła rozmiaru");
            }
            repaint();
        }
        @Override
        public void mouseClicked(MouseEvent e) {}

    }

    public Lab4Window5() {
        setTitle("Laboratorium 4 - zadanie 5. (rzadsze zdarzenie myszy)"); //generalnie: albo robimy super("tytul"), albo robimy bez super, to dziala pusty konstruktor i setTitle nadaje tytul
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //zamiast setSize(500, 500):
        setLayout(new BorderLayout()); //podzial na north east south west center

        JPanel sidePanel = new JPanel();
        sidePanel.setPreferredSize(new Dimension(225, 300));
        sidePanel.setBackground(Color.GRAY);
        sidePanel.setBorder(BorderFactory.createTitledBorder("Panel boczny"));

        statusLabel = new JLabel("Jestes poza plotnem");
        sidePanel.add(statusLabel);

        add(sidePanel, BorderLayout.WEST);


        KanwaZad5 kanwa = new KanwaZad5();
        add(kanwa, BorderLayout.CENTER);

        pack(); //automatycznie ustawia rozmiar okna jframe
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        //EDT
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                Lab4Window5 window = new Lab4Window5();
            }
        });
    }
}




