public class Lampada {

    String marca;
    String cor;
    int potenciaWatts;
    boolean estaLigada;

    public void ligar() {
        estaLigada = true;
        System.out.println("A lampada foi ligada.");
    }

    public void desligar() {
        estaLigada = false;
        System.out.println("A lampada foi desligada.");
    }

    public void mostrarStatus() {
        if (estaLigada) {
            System.out.println("Status: iluminando o ambiente.");
        } else {
            System.out.println("Status: apagada.");
        }
    }
}
