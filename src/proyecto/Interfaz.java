/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package proyecto;

/**
 *
 * @author fabch
 */
import java.util.Random;
import javax.swing.JOptionPane;
import javax.swing.JButton;
import javax.swing.JLabel;
import java.util.ArrayList;
import javax.sound.sampled.*;
import java.io.*;
import javax.swing.ImageIcon;
import java.awt.Image;

public class Interfaz extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Interfaz.class.getName());

    /**
     * Creates new form Interfaz
     */
    int posicion = 0;
    ArrayList<JLabel> jugadores = new ArrayList<>();
    ArrayList<Integer> posiciones = new ArrayList<>();
    ArrayList<Integer> puntosJugadores = new ArrayList<>();
    ArrayList<Integer> correctasJugadores = new ArrayList<>();
    ArrayList<Integer> incorrectasJugadores = new ArrayList<>();
    private ArrayList<String> personajesUsados = new ArrayList<>();
    int turnoActual = 0;
    JButton[] casillas;
    JLabel jugadorSeleccionado;
    private final int[] AVANZA = {3, 11};
    private final int[] RETROCEDE = {7, 14};
    
    private static ArrayList<Historial> historial =
        new ArrayList<>();

    private static ArrayList<String> ultimaPartida =
        new ArrayList<>();
   public void seleccionarPersonaje(String seleccion)
{
    //lblJuga1.setVisible(false);
    //lblJuga2.setVisible(false);
    //lblJuga3.setVisible(false);
    //lblJuga4.setVisible(false);
seleccion = seleccion.trim();
    switch (seleccion) {

    case "★Personaje 1":
        jugadorSeleccionado = lblJuga1;
        break;

    case "♞Personaje 2":
        jugadorSeleccionado = lblJuga2;
        break;

    case "♛Personaje 3":
        jugadorSeleccionado = lblJuga3;
        break;

    case "☺Personaje 4":
        jugadorSeleccionado = lblJuga4;
        break;
}
    jugadores.add(jugadorSeleccionado);
    posiciones.add(0);
    personajesUsados.add(seleccion.trim());
    puntosJugadores.add(0);
correctasJugadores.add(0);
incorrectasJugadores.add(0);
    
System.out.println("Seleccionado: " + seleccion);
if (jugadorSeleccionado == null) {
    JOptionPane.showMessageDialog(
        this,
        "No se encontró el personaje: [" + seleccion + "]"
    );
    return;
}
    jugadorSeleccionado.setVisible(true);

    moverJugador(jugadores.size() - 1);
}
   public ArrayList<String> getPersonajesUsados() {
    return personajesUsados;
}
    private boolean preguntar(){

    Random r = new Random();

    int tipo = r.nextInt(3);

    int n1, d1, n2, d2;

    String pregunta = "";
    String correcta = "";

    switch(tipo){

        case 0:
             d1 = r.nextInt(8) + 2;
            n1 = r.nextInt(15) + 1;
            n2 = r.nextInt(15) + 1;
            pregunta = n1 + "/" + d1 +
               " + " +
               n2 + "/" + d1;
             correcta =
            (n1 + n2) + "/" + d1;
            break;

        case 1:
            d1 = r.nextInt(8) + 2;

           n1 = r.nextInt(15) + 5;
           n2 = r.nextInt(n1) + 1;
            pregunta = n1 + "/" + d1 +
               " - " +
               n2 + "/" + d1;
            correcta =
            (n1 - n2) + "/" + d1;
            break;

        case 2:
             n1 = r.nextInt(9) + 1;
    d1 = r.nextInt(8) + 2;

    n2 = r.nextInt(9) + 1;
    d2 = r.nextInt(8) + 2;

    pregunta = n1 + "/" + d1 +
               " x " +
               n2 + "/" + d2;

    correcta =
            (n1 * n2) + "/" +
            (d1 * d2);
            break;
    }

    String respuesta =
            JOptionPane.showInputDialog(
                    "Resuelve:\n" + pregunta);

    if(respuesta == null) return false;

    try {

    String resp = respuesta.trim();

    if(correcta.startsWith("0/")) {

        if(resp.equals("0") || resp.equals(correcta)) {

            puntosJugadores.set(
                turnoActual,
                puntosJugadores.get(turnoActual) + 10);

            correctasJugadores.set(
                turnoActual,
                correctasJugadores.get(turnoActual) + 1);

            JOptionPane.showMessageDialog(
                this,
                "Correcto\nPuntos: "
                + puntosJugadores.get(turnoActual));

            return true;
        }

    } else if(resp.equals(correcta)) {

        puntosJugadores.set(
            turnoActual,
            puntosJugadores.get(turnoActual) + 10);

        correctasJugadores.set(
            turnoActual,
            correctasJugadores.get(turnoActual) + 1);

        JOptionPane.showMessageDialog(
            this,
            "Correcto\nPuntos: "
            + puntosJugadores.get(turnoActual));

        return true;
    }

    incorrectasJugadores.set(
        turnoActual,
        incorrectasJugadores.get(turnoActual) + 1);

    JOptionPane.showMessageDialog(
        this,
        "Incorrecto");

    return false;

} catch(Exception e) {

    JOptionPane.showMessageDialog(
        this,
        "Ingrese un valor válido");

    return false;
}
    }
    private void verificarCasillaEspecial(int jugador){

    int pos = posiciones.get(jugador);

    if(pos == 3 || pos == 11){

        JOptionPane.showMessageDialog(
                this,
                "⭐ Casilla especial: Avanza 2 espacios");

        pos += 2;

        if(pos > 15){
            pos = 15;
        }

        posiciones.set(jugador, pos);
        moverJugador(jugador);
    }

    if(pos == 7 || pos == 14){

        JOptionPane.showMessageDialog(
                this,
                "💀 Casilla especial: Retrocede 2 espacios");

        pos -= 2;

        if(pos < 0){
            pos = 0;
        }

        posiciones.set(jugador, pos);
        moverJugador(jugador);
    }
}

    private static Interfaz partidaActual;
    
    public static ArrayList<String> getUltimaPartida() {
    return ultimaPartida;
}
    private static int numeroPartida = 1;
    


public Interfaz() {

    initComponents();
    //lblDado.setIcon(
   // new ImageIcon(
   //     getClass().getResource("/proyecto/dado1.png.jpeg")
   // )
//);
    btn03.setBackground(java.awt.Color.GREEN);
    btn11.setBackground(java.awt.Color.GREEN);

    btn07.setBackground(java.awt.Color.RED);
    btn14.setBackground(java.awt.Color.RED);

    btn03.setOpaque(true);
    btn11.setOpaque(true);
    btn07.setOpaque(true);
    btn14.setOpaque(true);
    btn03.setText("⭐ +2");
    btn11.setText("⭐ +2");

    btn07.setText("💀 -2");
    btn14.setText("💀 -2");

    reproducirMusica();

    partidaActual = this;

    casillas = new JButton[]{
        bbt0,btn01, btn02, btn03, btn04, btn05,
        btn06, btn07, btn08, btn09, btn10,
        btn11, btn12, btn13, btn14, btn15
    };
}private Clip clip;

public void reproducirMusica() {
    try {

       

        AudioInputStream audio =
                AudioSystem.getAudioInputStream(
                        getClass().getResource("/musica/Lovable-Clown-Sit-Com-Sir-Cubworth-_1_.wav"));

        clip = AudioSystem.getClip();
        clip.open(audio);

        clip.loop(Clip.LOOP_CONTINUOUSLY);
        clip.start();

    } catch (Exception e) {
        e.printStackTrace();
    }
}
public void reproducirSonidoDado() {
    try {

        AudioInputStream audio =
                AudioSystem.getAudioInputStream(
                        getClass().getResource("/musica/Dado_WAV.wav"));

        Clip clipDado = AudioSystem.getClip();
        clipDado.open(audio);
        clipDado.start();

    } catch (Exception e) {
        e.printStackTrace();
    }
}
public void detenerMusica() {

    if(clip != null && clip.isRunning()) {

        clip.stop();
        clip.close();
    }
}

public Interfaz(ArrayList<String> personajes) {

    this();

    for(String personaje : personajes){

        seleccionarPersonaje(personaje);
    }
}
public static Interfaz getPartidaActual() {
    return partidaActual;
}
public static ArrayList<Historial> getHistorial() {
    return historial;
}
          public void agregarJugador(String personaje) {

    seleccionarPersonaje(personaje);

    JOptionPane.showMessageDialog(
            this,
            "Jugador agregado correctamente");
    System.out.println("Jugadores registrados: "
            + jugadores.size());
}
    private void moverJugador(int indiceJugador) {

    int pos = posiciones.get(indiceJugador);

    JButton actual = casillas[pos];

    actual.setLayout(new java.awt.FlowLayout(
        java.awt.FlowLayout.LEFT,
        2,
        2));

actual.add(jugadores.get(indiceJugador));

    actual.revalidate();
    actual.repaint();
    System.out.println("Moviendo jugador: " + indiceJugador);
System.out.println("Label: " + jugadores.get(indiceJugador).getName());
System.out.println("Visible: " + jugadores.get(indiceJugador).isVisible());
}

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btn01 = new javax.swing.JButton();
        btn03 = new javax.swing.JButton();
        btn11 = new javax.swing.JButton();
        btn13 = new javax.swing.JButton();
        btn12 = new javax.swing.JButton();
        btn14 = new javax.swing.JButton();
        btn08 = new javax.swing.JButton();
        btn07 = new javax.swing.JButton();
        btn15 = new javax.swing.JButton();
        btn10 = new javax.swing.JButton();
        btn06 = new javax.swing.JButton();
        btn05 = new javax.swing.JButton();
        btn04 = new javax.swing.JButton();
        btn02 = new javax.swing.JButton();
        btn09 = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        lblJuga2 = new javax.swing.JLabel();
        BtDado = new javax.swing.JButton();
        lblDado = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        lblJuga3 = new javax.swing.JLabel();
        lblJuga4 = new javax.swing.JLabel();
        lblJuga1 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        bbt0 = new javax.swing.JButton();
        btnAgregarJugador = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btn01.setText("01");
        btn01.setMaximumSize(new java.awt.Dimension(120, 80));
        btn01.setMinimumSize(new java.awt.Dimension(120, 80));
        btn01.setPreferredSize(new java.awt.Dimension(120, 80));
        getContentPane().add(btn01, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 120, -1, -1));

        btn03.setText("03");
        btn03.setPreferredSize(new java.awt.Dimension(120, 80));
        getContentPane().add(btn03, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 120, -1, -1));

        btn11.setText("11");
        btn11.setPreferredSize(new java.awt.Dimension(120, 80));
        getContentPane().add(btn11, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 320, -1, -1));

        btn13.setText("13");
        btn13.setPreferredSize(new java.awt.Dimension(120, 80));
        getContentPane().add(btn13, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 410, -1, -1));

        btn12.setText("12");
        btn12.setPreferredSize(new java.awt.Dimension(120, 80));
        getContentPane().add(btn12, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 410, -1, -1));

        btn14.setText("14");
        btn14.setPreferredSize(new java.awt.Dimension(120, 80));
        getContentPane().add(btn14, new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 410, -1, -1));

        btn08.setText("08");
        btn08.setPreferredSize(new java.awt.Dimension(120, 80));
        getContentPane().add(btn08, new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 220, -1, -1));

        btn07.setText("07");
        btn07.setPreferredSize(new java.awt.Dimension(120, 80));
        getContentPane().add(btn07, new org.netbeans.lib.awtextra.AbsoluteConstraints(900, 230, -1, -1));

        btn15.setText("15");
        btn15.setPreferredSize(new java.awt.Dimension(120, 80));
        getContentPane().add(btn15, new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 500, -1, -1));

        btn10.setText("10");
        btn10.setPreferredSize(new java.awt.Dimension(120, 80));
        getContentPane().add(btn10, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 220, -1, -1));

        btn06.setText("06");
        btn06.setPreferredSize(new java.awt.Dimension(120, 80));
        btn06.addActionListener(this::btn06ActionPerformed);
        getContentPane().add(btn06, new org.netbeans.lib.awtextra.AbsoluteConstraints(900, 120, -1, -1));

        btn05.setText("05");
        btn05.setPreferredSize(new java.awt.Dimension(120, 80));
        getContentPane().add(btn05, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 120, -1, -1));

        btn04.setText("04");
        btn04.setPreferredSize(new java.awt.Dimension(120, 80));
        getContentPane().add(btn04, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 120, -1, -1));

        btn02.setText("02");
        btn02.setPreferredSize(new java.awt.Dimension(120, 80));
        getContentPane().add(btn02, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 120, -1, -1));

        btn09.setText("09");
        btn09.setPreferredSize(new java.awt.Dimension(120, 80));
        getContentPane().add(btn09, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 220, -1, -1));

        jLabel2.setFont(new java.awt.Font("Verdana", 3, 12)); // NOI18N
        jLabel2.setText("Empecemos!!!!!!!!!!!!!!!!!!");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 10, -1, -1));

        jLabel3.setFont(new java.awt.Font("Verdana", 3, 12)); // NOI18N
        jLabel3.setText("Inicio");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 70, -1, -1));

        jLabel4.setFont(new java.awt.Font("Verdana", 3, 12)); // NOI18N
        jLabel4.setText("Fin");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 540, -1, -1));

        lblJuga2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/proyecto/dasss.png"))); // NOI18N
        getContentPane().add(lblJuga2, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 110, 50, 50));

        BtDado.setText("Tire el dado");
        BtDado.addActionListener(this::BtDadoActionPerformed);
        getContentPane().add(BtDado, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 510, -1, -1));

        lblDado.setIcon(new javax.swing.ImageIcon(getClass().getResource("/proyecto/dado.png"))); // NOI18N
        lblDado.setPreferredSize(new java.awt.Dimension(120, 120));
        getContentPane().add(lblDado, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 470, -1, -1));
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 460, -1, -1));

        lblJuga3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/proyecto/afaas.png"))); // NOI18N
        getContentPane().add(lblJuga3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 180, -1, -1));

        lblJuga4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/proyecto/afa.png"))); // NOI18N
        getContentPane().add(lblJuga4, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 180, -1, -1));

        lblJuga1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/proyecto/ads.png"))); // NOI18N
        getContentPane().add(lblJuga1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 120, -1, -1));

        jLabel11.setText("Jugadores listos");
        getContentPane().add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 90, -1, -1));

        bbt0.setText("0");
        getContentPane().add(bbt0, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 60, -1, -1));

        btnAgregarJugador.setText("Agregar Jugador");
        btnAgregarJugador.addActionListener(this::btnAgregarJugadorActionPerformed);
        getContentPane().add(btnAgregarJugador, new org.netbeans.lib.awtextra.AbsoluteConstraints(35, 570, 130, 50));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/proyecto/fndo.jpg"))); // NOI18N
        jLabel1.setText("jLabel1");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(-470, -1040, 1870, 1810));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtDadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtDadoActionPerformed
       reproducirSonidoDado();
        Random r = new Random();

    int dado = r.nextInt(6) + 1;
    animarDado(dado);

    JOptionPane.showMessageDialog(this,
            "Salió: " + dado);

    int pos = posiciones.get(turnoActual);

boolean correcta = preguntar();

if(correcta){

    pos += dado;

    if(pos > 15){
        pos = 15;
    }

}else{

    pos -= dado;

    if(pos < 0){
        pos = 0;
    }
}

posiciones.set(turnoActual, pos);

System.out.println("Posición actual: " + pos);

moverJugador(turnoActual);
  verificarCasillaEspecial(turnoActual);
    turnoActual++;
  

if(turnoActual >= jugadores.size()){
    turnoActual = 0;
}

JOptionPane.showMessageDialog(
        this,
        "Turno del jugador "
        + (turnoActual + 1));

  if(pos == 15){

    for(int i = 0; i < jugadores.size(); i++){

        historial.add(
    new Historial(
        "Jugador " + (i + 1),
        puntosJugadores.get(i),
        correctasJugadores.get(i),
        incorrectasJugadores.get(i),
        posiciones.get(i),
        numeroPartida
    )
);
    }
    ultimaPartida.clear();
    ultimaPartida.addAll(personajesUsados);
    numeroPartida++;
    detenerMusica();
    
    Interfaz.finalizarPartida();

    NewJFrame1 muestra = new NewJFrame1(
            puntosJugadores,
            correctasJugadores,
            incorrectasJugadores);

    muestra.setVisible(true);

    this.dispose();
}
    }//GEN-LAST:event_BtDadoActionPerformed

    private void btn06ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn06ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btn06ActionPerformed

    private void btnAgregarJugadorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarJugadorActionPerformed
     Juego registro = new Juego();

    registro.setVisible(true);        // TODO add your handling code here:
    }//GEN-LAST:event_btnAgregarJugadorActionPerformed
public static void finalizarPartida() {
    partidaActual = null;
}
private void animarDado(int resultado){

    new Thread(() -> {

        try{

            Random r = new Random();

            for(int i = 0; i < 10; i++){

                int cara = r.nextInt(6) + 1;

                ImageIcon icono = new ImageIcon(
                    getClass().getResource(
                        "/proyecto/dado" + cara + ".png.png"
                    )
                );

                Image img = icono.getImage()
                        .getScaledInstance(
                                120,
                                120,
                                Image.SCALE_SMOOTH);

                lblDado.setIcon(
                        new ImageIcon(img));

                Thread.sleep(100);
            }

            ImageIcon iconoFinal = new ImageIcon(
                getClass().getResource(
                    "/proyecto/dado" + resultado + ".png.png"
                )
            );

            Image imgFinal = iconoFinal.getImage()
                    .getScaledInstance(
                            120,
                            120,
                            Image.SCALE_SMOOTH);

            lblDado.setIcon(
                    new ImageIcon(imgFinal));

        }catch(Exception e){
            e.printStackTrace();
        }

    }).start();
}
    
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new Interfaz().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BtDado;
    private javax.swing.JButton bbt0;
    private javax.swing.JButton btn01;
    private javax.swing.JButton btn02;
    private javax.swing.JButton btn03;
    private javax.swing.JButton btn04;
    private javax.swing.JButton btn05;
    private javax.swing.JButton btn06;
    private javax.swing.JButton btn07;
    private javax.swing.JButton btn08;
    private javax.swing.JButton btn09;
    private javax.swing.JButton btn10;
    private javax.swing.JButton btn11;
    private javax.swing.JButton btn12;
    private javax.swing.JButton btn13;
    private javax.swing.JButton btn14;
    private javax.swing.JButton btn15;
    private javax.swing.JButton btnAgregarJugador;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel lblDado;
    private javax.swing.JLabel lblJuga1;
    private javax.swing.JLabel lblJuga2;
    private javax.swing.JLabel lblJuga3;
    private javax.swing.JLabel lblJuga4;
    // End of variables declaration//GEN-END:variables
}
