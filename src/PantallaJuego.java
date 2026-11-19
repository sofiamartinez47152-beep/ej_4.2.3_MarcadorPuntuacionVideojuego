public class PantallaJuego implements ObservadorPuntuacion{
    @Override
    public void actualizar(int puntuacionActual){
        //Muestra el puntaje en tiempo real en la pantalla principal
        System.out.println("[Pantalla Principal] Puntuación actual: " +puntuacionActual+ " pts");
    }
}