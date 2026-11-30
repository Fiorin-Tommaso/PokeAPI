import org.example.API;
import org.example.Pokemon;

void main() {
    API api = new API();

    try {
        IO.println(api.getPockemonByName(IO.readln("Inserisci il pokemon: \n")));
    } catch (Exception e) {
        System.err.println(e.getMessage());
    }

}