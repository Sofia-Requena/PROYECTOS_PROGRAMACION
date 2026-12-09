package BlackJack;

public class Carta {
    /*Atributos*/

    private int valor;
    private String palo;

    /*Constructor sin parametros; Por parametros y por copia*/
    public Carta() {}

    public Carta(int valor, String palo) {
        this.valor = valor;
        this.palo = palo;
    }

    public Carta(Carta copiaCarta) {
        this.valor = copiaCarta.getValor();
        this.palo = copiaCarta.getPalo();
    }

    public int getValor() {
        return valor;
    }
    public void setValor(int valor) {
        this.valor = valor;
    }
    public String getPalo() {
        return palo;
    }
    public void setPalo(String palo) {
        this.palo = palo;
    }


public int puntosCarta(){
    if (valor==1) {
        valor=11;
    }

    if (valor >= 11) {
        valor=10;
    }

    if (valor>1 && valor<11) {
        valor=valor;
    }

    return 5;
}



    

}
