package rebatebate;

import br.com.davidbuzatto.jsge.core.engine.EngineFrame;
import br.com.davidbuzatto.jsge.geom.Circle;
import br.com.davidbuzatto.jsge.math.MathUtils;
import br.com.davidbuzatto.jsge.math.Vector2;
import java.awt.Color;

/**
 *
 * @author Prof. Dr. David Buzatto
 */
public class Bola {

    public Vector2 pos;
    public double raio;
    public double angulo;
    public double rapidez;
    public Color cor = EngineFrame.BLUE;

    private double xColisao;
    private double yColisao;
    private boolean colidiu;

    public void atualizar( double delta, Circle fronteira ) {

        Vector2 velocidade = new Vector2(
            rapidez * delta * Math.cos( MathUtils.DEG2RAD * angulo ),
            rapidez * delta * Math.sin( MathUtils.DEG2RAD * angulo )
        );

        pos.x += velocidade.x;
        pos.y += velocidade.y;

        double dist = Math.hypot( pos.x - fronteira.x, pos.y - fronteira.y );

        if ( dist >= fronteira.radius - raio ) {

            cor = EngineFrame.GREEN;

            // corrigir cálculo do ponto de colisão
            double distCentros = Math.hypot( pos.x - fronteira.x, pos.y - fronteira.y );
            xColisao = fronteira.x + ( fronteira.radius ) * ( pos.x - fronteira.x ) / distCentros;
            yColisao = fronteira.y + ( fronteira.radius ) * ( pos.y - fronteira.y ) / distCentros;

            // normal no ponto de colisão
            Vector2 normal = new Vector2( xColisao - fronteira.x, yColisao - fronteira.y );
            double magnitude = Math.hypot( normal.x, normal.y );
            Vector2 unitario = new Vector2( normal.x / magnitude, normal.y / magnitude );

            // Reflexão
            double escalar = velocidade.dotProduct( unitario );
            Vector2 uni2 = new Vector2( 2 * escalar * unitario.x, 2 * escalar * unitario.y );
            Vector2 velocidadeRefletido = new Vector2( velocidade.x - uni2.x, velocidade.y - uni2.y );

            // usar atan2 em vez de atan
            angulo = MathUtils.RAD2DEG * Math.atan2( velocidadeRefletido.y, velocidadeRefletido.x );

            // reposicionar a bola para evitar penetração
            pos.x = fronteira.x + ( fronteira.radius - raio ) * ( pos.x - fronteira.x ) / distCentros;
            pos.y = fronteira.y + ( fronteira.radius - raio ) * ( pos.y - fronteira.y ) / distCentros;
            
            colidiu = true;

        }

    }

    public void desenhar( EngineFrame e ) {

        e.fillCircle( pos, raio, cor );

        if ( colidiu ) {
            e.fillCircle( xColisao, yColisao, 5, e.GREEN );
        }

    }

}
