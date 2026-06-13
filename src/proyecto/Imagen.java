/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto;

/**
 *
 * @author fabch
 */
import java.awt.Graphics;
import javax.swing.ImageIcon;
import javax.swing.JPanel;
public class Imagen {
    

public class PanelFondo extends JPanel {

    private ImageIcon imagen;

    @Override
    public void paint(Graphics g) {
        imagen = new ImageIcon(getClass().getResource("/imagenes/fondo.jpg"));

        g.drawImage(imagen.getImage(), 0, 0, getWidth(), getHeight(), this);

        setOpaque(false);
        super.paint(g);
    }
}
}

