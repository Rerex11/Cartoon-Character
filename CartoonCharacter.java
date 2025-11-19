package rex;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Ellipse2D;

public class CartoonCharacter extends JPanel {

	@Override
	protected void paintComponent(Graphics g) {
	    super.paintComponent(g);
	    Graphics2D g2d = (Graphics2D) g;

	    // katawan
	    g2d.setColor(Color.YELLOW);
	    g2d.fillOval(50, 50, 200, 300);

	    // Drawing the hands
	    g2d.setColor(Color.YELLOW);
	    // Right hand
	    g2d.fillOval(245, 250, 40, 60); // Hand
	    g2d.fillRect(240, 250, 50, 20); // Arm
	    // Left hand
	    g2d.fillOval(10, 250, 40, 60); // Hand
	    g2d.fillRect(10, 250, 50, 20); // Arm

	    // lhat
	    g2d.setColor(Color.BLUE);
	    g2d.fillRect(50, 250, 200, 100);
	    g2d.fillRect(90, 350, 40, 50);
	    g2d.fillRect(170, 350, 40, 50);

	    // salamin
	    g2d.setColor(Color.WHITE);
	    g2d.fill(new Ellipse2D.Double(90, 145, 60, 60));
	    g2d.fill(new Ellipse2D.Double(145, 145, 60, 60));
	    g2d.setColor(Color.BLACK);
	    g2d.setStroke(new BasicStroke(5));
	    g2d.draw(new Ellipse2D.Double(90, 145, 60, 60));
	    g2d.draw(new Ellipse2D.Double(145, 145, 60, 60));
	    g2d.drawLine(55, 175, 95, 175);
	    g2d.drawLine(205, 175, 245, 175);

	    // mata
	    g2d.setColor(Color.decode("#1656AD"));
	    g2d.fill(new Ellipse2D.Double(105, 160, 30, 30));
	    g2d.fill(new Ellipse2D.Double(160, 160, 30, 30));

	    // bibig
	    g2d.setColor(Color.BLACK);
	    g2d.drawArc(125, 220, 50, 20, 0, -180);
	}


    public static void main(String[] args) {
        JFrame rex = new JFrame("Minion Drawing");
        rex.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        rex.add(new CartoonCharacter());
        rex.pack();
        rex.setSize(300, 500);
        rex.setLocationRelativeTo(null);
        rex.setVisible(true);
    }
}

