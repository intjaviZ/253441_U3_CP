import tramites.Menu;
import tramites.OficinaGubernamental;

public class Main {
    public static void main(String[] args) {
        OficinaGubernamental oficina = new OficinaGubernamental();
        Menu menu = new Menu(oficina);
        menu.iniciar();
    }
}