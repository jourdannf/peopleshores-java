package objectorienteddevelopment;
import javax.swing.JFrame;
import javax.swing.JPanel;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Dimension;
import java.util.ArrayList;
import java.util.List;

public class Display {
    private static JPanel canvas;
    private static List<Drawable> allDrawable = new ArrayList<Drawable>();

    public static void main(String[] a) {
        initGUI();

        allDrawable.add(new Circle(10,20,"green", 8));
        allDrawable.add(new Rectangle(30, 11, "blue", 16, 8));
        allDrawable.add(new BankAccount(1000, "37329487983274"));

    }

    private static void drawAllShapes(Graphics g) {
        //TODO: Implement me

        for(Drawable d : allDrawable) {
            d.draw(g);
        }
    }

    private static void initGUI() {
        JFrame frame = new JFrame("Shapes");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        canvas = new JPanel() {
            public void paintComponent(Graphics g) {
                drawAllShapes(g);
            }
        };
        canvas.setPreferredSize(new Dimension(500, 500));
        frame.add(canvas);
        frame.pack();
        frame.setVisible(true);
    }
}

