package org.arthur.iphone;

public class Main {
    public static void main(String[] args) {
        Iphone iphone = new Iphone();

        iphone.ligar("9999-9999");
        iphone.atender();
        iphone.exibirPagina("www.google.com.br");
        iphone.selecionarMusica("Nada mais - Spotify");
    }
}
