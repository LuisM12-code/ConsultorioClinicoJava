public class Administrador extends Persona {
    private String password;

    // Constructor
    public Administrador(String id, String nombreCompleto, String password) {
        super(id, nombreCompleto);
        this.password = password;
    }

    // Getter
    public String getPassword() {
        return password;
    }
}