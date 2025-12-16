import br.com.carro.modelos.ModelosCarros;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        ModelosCarros m1  = new ModelosCarros();

        m1.wosgswagenPoloCompleto();
        System.out.println("---------------------------------------------------");
        m1.wosgswagenPoloBasico();
        System.out.println("---------------------------------------------------");
        m1.bmwX3Basico();
        System.out.println("---------------------------------------------------");
        m1.bmwX3Completo();
        System.out.println("---------------------------------------------------");
        m1.fiatArgoCompleto();
        System.out.println("---------------------------------------------------");
        m1.fiatArgoBasico();
        System.out.println("---------------------------------------------------");
        m1.classificacaomenorValor();



    }
}