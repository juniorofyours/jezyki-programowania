package LaboratoriumCzwarte;

import javax.swing.*; //w tym BorderFactory
import java.awt.*;
/*import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.event.MouseInputListener;*/ //nie robie z MouseInputListener, bo wtedy bym musial nadpisac pozostale 4/5 metod
import java.awt.event.KeyListener;
import java.awt.event.KeyEvent;


public class Lab4Window6 extends JFrame{

    private JLabel statusLabel;

    class KanwaZad6 extends JPanel implements KeyListener { //jest to panel, a nie okno. okno trzeba zrobic

        private int coordinateOfSquare_X = 100, coordinateOfSquare_Y = 100;
        private int coordinateOfCircle_X = 100, coordinateOfCircle_Y = 250;
        private int sizeOfSquare = 50, diameterOfCircle = 50;
        enum Figure {SQUARE, CIRCLE};
        private Figure chosenShape = null;

        private Color defaultFigureColor = new Color(170, 153, 197), defaultFrameColor = new Color(130, 107, 169);
        private Color changedFigureColor = new Color(0, 174, 237), changedFrameColor = new Color(73, 186, 182);
        private Color currentSquareColor = defaultFigureColor, currentFrameOfSquareColor = defaultFrameColor;
        private Color currentCircleColor = defaultFigureColor, currentFrameOfCircleColor = defaultFrameColor;

        public KanwaZad6() {
            setPreferredSize(new Dimension(500, 500)); //preferowany rozmiar (aby window.pack() nie zepsulo)
            setBackground(Color.WHITE);

            addKeyListener(this);
            setFocusable(true);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            //warstwa dolna
            if(Figure.SQUARE.equals(chosenShape)) {
                g.setColor(currentSquareColor);
                g.fillRect(coordinateOfSquare_X, coordinateOfSquare_Y, sizeOfSquare, sizeOfSquare);

                g.setColor(currentFrameOfSquareColor);
                g.drawRect(coordinateOfSquare_X - 2, coordinateOfSquare_Y - 2, sizeOfSquare + 3, sizeOfSquare + 3);
            } else {
                g.setColor(currentSquareColor);
                g.fillRect(coordinateOfSquare_X, coordinateOfSquare_Y, sizeOfSquare, sizeOfSquare);
            }

            //warstwa gorna
            if(Figure.CIRCLE.equals(chosenShape)) {
                g.setColor(currentCircleColor);
                g.fillOval(coordinateOfCircle_X, coordinateOfCircle_Y, diameterOfCircle, diameterOfCircle);

                g.setColor(currentFrameOfCircleColor);
                g.drawOval(coordinateOfCircle_X - 2, coordinateOfCircle_Y - 2, diameterOfCircle + 4, diameterOfCircle + 4);
            } else {
                g.setColor(currentCircleColor);
                g.fillOval(coordinateOfCircle_X, coordinateOfCircle_Y, diameterOfCircle, diameterOfCircle);
            }

            g.setColor(Color.BLACK);
            g.drawString("Klawisze: S - wybór kwadratu, C - wybór koła, N - wybór żadnej figury,", 10, 10);

            g.setColor(Color.DARK_GRAY);
            g.drawString("K - zmiana koloru wybranej figury, SHIFT - zmiana rozmiaru wybranej figury.", 64, 30);
        }

        @Override
        public void keyPressed(KeyEvent e) {
            int keyCode = e.getKeyCode();

            if(keyCode == KeyEvent.VK_C) {
                chosenShape = Figure.CIRCLE;
            }

            if(keyCode == KeyEvent.VK_S) {
                chosenShape = Figure.SQUARE;
            }

            if(keyCode == KeyEvent.VK_N) {
                chosenShape = null;
            }

            if(keyCode == KeyEvent.VK_K) {
                if(Figure.SQUARE.equals(chosenShape)) {
                    currentSquareColor = changedFigureColor;
                    currentFrameOfSquareColor = changedFrameColor;
                } else if(Figure.CIRCLE.equals(chosenShape)){
                    currentCircleColor = changedFigureColor;
                    currentFrameOfCircleColor = changedFrameColor;
                }
            }

            if(keyCode == KeyEvent.VK_SHIFT) {
                if(Figure.SQUARE.equals(chosenShape)) {
                    if(sizeOfSquare == 50) {
                        sizeOfSquare = 75;
                    } else if(sizeOfSquare == 75) {
                        sizeOfSquare = 100;
                    } else {
                        sizeOfSquare = 50;
                    }

                } else if(Figure.CIRCLE.equals(chosenShape)){
                    if(diameterOfCircle == 50) {
                        diameterOfCircle = 75;
                    } else if(diameterOfCircle == 75) {
                        diameterOfCircle = 100;
                    } else {
                        diameterOfCircle = 50;
                    }
                }
            }

            repaint();
        }

        @Override
        public void keyReleased(KeyEvent e) {
            int keyCode = e.getKeyCode();

            if(keyCode == KeyEvent.VK_K) {
                if(Figure.SQUARE.equals(chosenShape)) {
                    currentSquareColor = defaultFigureColor;
                    currentFrameOfSquareColor = defaultFrameColor;
                } else if(Figure.CIRCLE.equals(chosenShape)){
                    currentCircleColor = defaultFigureColor;
                    currentFrameOfCircleColor = defaultFrameColor;
                }
            }
            repaint();

        }

        @Override
        public void keyTyped(KeyEvent e) {}
    }

    public Lab4Window6() {
        setTitle("Laboratorium 4 - zadanie 6. (rzadsze zdarzenie klawiatury)"); //generalnie: albo robimy super("tytul"), albo robimy bez super, to dziala pusty konstruktor i setTitle nadaje tytul
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //zamiast setSize(500, 500):
        //setLayout(new BorderLayout()); border layput jest automatycznie na center i jak nie jest wybrany layout, to jest domyslny borderLayout

        KanwaZad6 kanwa = new KanwaZad6();
        add(kanwa);

        pack(); //automatycznie ustawia rozmiar okna jframe
        setLocationRelativeTo(null);
        setVisible(true);

        kanwa.requestFocusInWindow();
    }

    public static void main(String[] args) {
        //EDT
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                Lab4Window6 window = new Lab4Window6();
            }
        });
    }
}




