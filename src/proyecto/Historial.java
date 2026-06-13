/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto;

/**
 *
 * @author fabch
 */
public class Historial {
     private String jugador;
    private int puntos;
    private int correctas;
    private int incorrectas;
    private int posicionFinal;
    private int partida; 

    public Historial(String jugador,
                            int puntos,
                            int correctas,
                            int incorrectas,
                            int posicionFinal,
                            int partida) {

        this.jugador = jugador;
        this.puntos = puntos;
        this.correctas = correctas;
        this.incorrectas = incorrectas;
        this.posicionFinal = posicionFinal;
        this.partida = partida;
    }

    public String getJugador() {
        return jugador;
    }

    public int getPuntos() {
        return puntos;
    }

    public int getCorrectas() {
        return correctas;
    }

    public int getIncorrectas() {
        return incorrectas;
    }

    public int getPosicionFinal() {
        return posicionFinal;
    }
     public int getPartida() {   // NUEVO
        return partida;
    }
}
