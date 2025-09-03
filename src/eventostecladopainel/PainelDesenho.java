package eventostecladopainel;

import java.awt.Color;
import java.awt.Graphics;
import javax.swing.JPanel;

/**
 *
 * @author Prof. Dr. David Buzatto
 */
public class PainelDesenho extends JPanel {

    private Color corFundo = Color.WHITE;
    
    @Override
    protected void paintComponent( Graphics g ) {
        super.paintComponent( g );
        g.setColor( corFundo );
        g.fillRect( 0, 0, getWidth(), getHeight() );
        g.setColor( Color.BLACK );
        g.drawLine( 0, 0, getWidth(), getHeight() );
        g.drawLine( getWidth(), 0, 0, getHeight() );
    }
    
    public void setCorFundo( Color corFundo ) {
        this.corFundo = corFundo;
    }
    
}
