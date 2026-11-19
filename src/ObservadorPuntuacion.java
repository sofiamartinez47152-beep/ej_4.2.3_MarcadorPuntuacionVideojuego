//Interfaz común para los componentes que necesitan recibir la puntuación actualizada
public interface ObservadorPuntuacion{
    void actualizar(int puntuacionActual);
}