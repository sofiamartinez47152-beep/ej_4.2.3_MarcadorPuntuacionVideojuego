import java.util.ArrayList;
import java.util.List;

public class MarcadorJuego{
    private int puntuacion;
    //Lista genérica de oyentes para no acoplar el marcador a la pantalla ni a los récords
    private List<ObservadorPuntuacion> oyentes;
    public MarcadorJuego(){
        this.puntuacion = 0;
        this.oyentes = new ArrayList<>();
    }
    public void suscribir(ObservadorPuntuacion oyente){
        if(oyente != null && !oyentes.contains(oyente)){
            oyentes.add(oyente);
        }
    }
    public void desuscribir(ObservadorPuntuacion oyente){
        oyentes.remove(oyente);
    }
    //Avisa a todos los componentes suscriptos pasando el puntaje actualizado
    private void notificar(){
        for(ObservadorPuntuacion oyente : new ArrayList<>(oyentes)){
            oyente.actualizar(puntuacion);
        }
    }
    //Suma puntos y dispara la notificación automáticamente
    public void sumarPuntos(int puntos){
        if(puntos <= 0){
            return;
        }
        this.puntuacion += puntos;
        notificar();
    }
    //Acciones típicas del juego que suman puntos
    public void destruirObstaculo(){
        sumarPuntos(100);
    }
    public void recolectarObjeto(){
        sumarPuntos(50);
    }
}