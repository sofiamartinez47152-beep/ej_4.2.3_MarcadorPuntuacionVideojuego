public class Main {
    public static void main(String[] args){
        MarcadorJuego marcador = new MarcadorJuego();
        //Creo la pantalla y el sistema de récords (supongo un récord previo de 120 pts)
        ObservadorPuntuacion pantalla = new PantallaJuego();
        ObservadorPuntuacion records = new RegistroRecords(120);
        //Los suscribo al marcador
        marcador.suscribir(pantalla);
        marcador.suscribir(records);
        //El jugador recolecta un objeto (+50) y destruye un obstáculo (+100)
        //Ambos oyentes reciben los cambios al instante
        marcador.recolectarObjeto();
        marcador.destruirObstaculo();
        //Desuscribo el registro de récords en medio de la ejecución
        System.out.println("\nDesuscribiendo Registro de Récords...");
        marcador.desuscribir(records);
        //Ahora solo se actualiza la pantalla principal
        marcador.recolectarObjeto();
    }
}