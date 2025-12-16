package br.com.carro.modelos;

import br.com.carro.Carro;

public class ModelosCarros extends Carro {
    int ano;
    String cor;
    double valor;
    private String modelo;


    public ModelosCarros() {

    }

    public void wosgswagenPoloCompleto() {
        System.out.println("Polo track Completo");
        modeloCompleto();
        this.modelo = "Volkswagen Polo Track Completo";
        this.cor = "Vermelho";
        this.ano = 2025;
        this.valor = 93.234;

        System.out.println("Ano " + ano);
        System.out.println("Valor: R$ " + String.format("%.2f", valor));


    }

    public void wosgswagenPoloBasico() {
        System.out.println("Polo track basico");
        this.modelo = "Volkswagen Polo Track Básico";
        modeloBasico();
        this.cor = "Vermelho";
        this.ano = 2025;
        this.valor = 72.200;

        System.out.println("Ano: " + ano);
        System.out.println("Valor: R$ " + String.format("%.2f", valor));


    }

    public void fiatArgoCompleto() {
        System.out.println("Fiat Argo Completo");
        modeloCompleto();
        this.modelo = "Fiat Argo Completo";
        this.cor = "Branca";
        this.ano = 2025;
        this.valor = 90.234;

        System.out.println("Ano " + ano);
        System.out.println("Valor: R$ " + String.format("%.2f", valor));


    }

    public void fiatArgoBasico() {
        System.out.println("Fiat Argo Basico");
        this.modelo = "Fiat Argo Básico";
        modeloBasico();
        this.cor = "Branca";
        this.ano = 2025;
        this.valor = 80.00;

        System.out.println("Ano: " + ano);
        System.out.println("Valor: R$ " + String.format("%.2f", valor));


    }

    public void bmwX3Completo() {
        System.out.println("BMW X3 Completo ");
        this.modelo = "BMWX3 Completa";
        modeloCompleto();
        this.cor = "Preta";
        this.ano = 2025;
        this.valor = 500.234;

        System.out.println("Ano " + ano);
        System.out.println("Valor: R$ " + String.format("%.2f", valor));


    }

    public void bmwX3Basico() {
        System.out.println("BMW X3 Basico");
        modeloBasico();
        this.modelo = "BMWX3 Basico";
        this.cor = "marrom escuro";
        this.ano = 2025;
        this.valor = 450.00;

        System.out.println("Ano: " + ano);
        System.out.println("Valor: R$ " + String.format("%.2f", valor));


    }



    public void classificacaomenorValor() {
        // Arrays paralelos como você queria
        String[] modelos = new String[6];
        double[] valores = new double[6];

        // Preencher arrays manualmente
        modelos[0] = "Volkswagen Polo Track Completo";
        valores[0] = 93.234;

        modelos[1] = "Volkswagen Polo Track Básico";
        valores[1] = 70.200;

        modelos[2] = "Fiat Argo Completo";
        valores[2] = 90.234;

        modelos[3] = "Fiat Argo Básico";
        valores[3] = 80.00;

        modelos[4] = "BMW X3 Completo";
        valores[4] = 500.234;

        modelos[5] = "BMW X3 Basico";
        valores[5] = 450.00;

        double menorValor = valores[0];
        String modeloMaisBarato = modelos[0];

        for (int i = 1; i < valores.length; i++) {
            if (valores[i] < menorValor) {
                menorValor = valores[i];
                modeloMaisBarato = modelos[i];
            }
        }

        System.out.println("\nCarro mais barato: " + modeloMaisBarato);
        System.out.println("Valor: R$ " + String.format("%.3f", menorValor));

    }



    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }
}





