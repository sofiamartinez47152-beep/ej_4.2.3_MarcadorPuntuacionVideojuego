public class RegistroRecords implements ObservadorPuntuacion{
    private int recordMaximo;
    public RegistroRecords(int recordInicial){
        this.recordMaximo = recordInicial;
    }
    @Override
    public void actualizar(int puntuacionActual){
        //Compara con el récord histórico y lo actualiza si el jugador lo superó
        if(puntuacionActual > recordMaximo){
            recordMaximo = puntuacionActual;
            System.out.println("[Registro de Récords] ¡Nuevo récord histórico guardado!: " +recordMaximo+ " pts");
        }else{
            System.out.println("[Registro de Récords] Puntaje registrado: " +puntuacionActual+ " pts (Récord actual: " +recordMaximo+ " pts)");
        }
    }
}