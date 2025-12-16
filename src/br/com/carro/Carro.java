package br.com.carro;

public class Carro {
    private int quantidadePortas;
    private boolean vidroeletrico;
    private double tipodemotor;
    private String cambio;
    private  boolean arCondicionado;
    private String TipoDeTravas;
    private boolean alarme;
    String tipoDeDirecao;


    protected void modeloCompleto (){
        this.quantidadePortas = 4;
        this.vidroeletrico = true;
        this.arCondicionado = true;
        this.tipoDeDirecao = "Eletrico";
        this.cambio = "automatico";
        this.alarme = true;

       exibirConfiguracoes();
    }

     protected void modeloBasico (){

        this.quantidadePortas = 2;
        this.vidroeletrico = false;
        this.arCondicionado = false;
        this.tipoDeDirecao = "Manual";
        this.cambio = "Manual";
        this.alarme = false;

       exibirConfiguracoes();
    }

    protected void exibirConfiguracoes() {
        System.out.println("Portas: " + quantidadePortas);
        System.out.println("Vidro eletrico: " + vidroeletrico);
        System.out.println("Ar Condicionado: " + arCondicionado);
        System.out.println("Direção: " + tipoDeDirecao);
        System.out.println("Câmbio: " + cambio);
        System.out.println("-------------------");
    }


     private int getQuantidadePortas() {
        return quantidadePortas;
    }

    private void setQuantidadePortas(int quantidadePortas) {
        this.quantidadePortas = quantidadePortas;
    }

    private boolean getVidroeletrico() {
        return vidroeletrico;
    }

    private void setVidroeletrico(boolean vidroeletrico) {
        this.vidroeletrico = vidroeletrico;
    }

    private double getTipodemotor() {
        return tipodemotor;
    }

    private void setTipodemotor(double tipodemotor) {
        this.tipodemotor = tipodemotor;
    }

    private String getCambio() {
        return cambio;
    }

    private void setCambio(String cambio) {
        this.cambio = cambio;
    }

    private boolean getArCondicionado() {
        return arCondicionado;
    }

    private void setArCondicionado(boolean arCondicionado) {
        this.arCondicionado = arCondicionado;
    }

    private String getTipoDeTravas() {
        return TipoDeTravas;
    }

    private void setTipoDeTravas(String tipoDeTravas) {
        TipoDeTravas = tipoDeTravas;
    }
}
