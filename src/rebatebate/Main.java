package rebatebate;

import br.com.davidbuzatto.jsge.core.engine.EngineFrame;
import br.com.davidbuzatto.jsge.geom.Circle;
import br.com.davidbuzatto.jsge.math.Vector2;

/**
 * 
 * @author Prof. Dr. David Buzatto
 */
public class Main extends EngineFrame {
    
    private Bola bola;
    private Circle fronteira;
    
    public Main() {
        super( 600, 600, "Rebate-Bate", 60, true );
    }
    
    @Override
    public void create() {
        
        bola = new Bola();
        bola.pos = new Vector2( getScreenWidth() / 2, getScreenHeight() / 2 );
        bola.raio = 30;
        bola.angulo = 10;
        bola.rapidez = 200;
        
        fronteira = new Circle( getScreenWidth() / 2, getScreenHeight() / 2, getScreenWidth() / 2 - 10 );
        
    }

    @Override
    public void update( double delta ) {
        bola.atualizar( delta, fronteira );
    }
    
    @Override
    public void draw() {
        
        clearBackground( BLACK );
        drawCircle( fronteira, WHITE );
        bola.desenhar( this );
    
    }
    
    public static void main( String[] args ) {
        new Main();
    }
    
}
