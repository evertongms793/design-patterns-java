package facade;

public class ModoCinema {

    private TV tv = new TV();
    private Som som = new Som();
    private VideoGame videoGame = new VideoGame();

    public void iniciar() {

        tv.ligar();
        som.ligar();
        videoGame.ligar();

        System.out.println("Modo Cinema ativado!");

    }

}