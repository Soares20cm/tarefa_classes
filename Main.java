public class Main {

    public static void main(String[] args) {
        Lampada lampada = new Lampada();

        lampada.marca = "Philips";
        lampada.cor = "Branca";
        lampada.potenciaWatts = 9;

        System.out.println("Lampada: " + lampada.marca + ", " + lampada.cor + ", " + lampada.potenciaWatts + "W");
        lampada.mostrarStatus();
        lampada.ligar();
        lampada.mostrarStatus();
        lampada.desligar();
        lampada.mostrarStatus();
    }
}
