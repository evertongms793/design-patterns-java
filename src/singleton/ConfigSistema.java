package singleton;

public class ConfigSistema {

    private static ConfigSistema instancia;

    private ConfigSistema() {
    }

    public static ConfigSistema getInstance() {

        if (instancia == null) {
            instancia = new ConfigSistema();
        }

        return instancia;
    }
}