import singleton.ConfigSistema;
import strategy.*;
import facade.ModoCinema;

public class Main {

    public static void main(String[] args) {

        // Singleton
        ConfigSistema config1 = ConfigSistema.getInstance();
        ConfigSistema config2 = ConfigSistema.getInstance();

        if (config1 == config2) {
            System.out.println("Singleton funcionando!");
        }

        System.out.println();

        // Strategy
        Pagamento pagamento;

        pagamento = new Pix();
        pagamento.pagar(100);

        pagamento = new Cartao();
        pagamento.pagar(250);

        pagamento = new Boleto();
        pagamento.pagar(500);

        System.out.println();

        // Facade
        ModoCinema cinema = new ModoCinema();
        cinema.iniciar();

    }

}