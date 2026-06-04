public class Doctor extends Persona {
    private String especialidad;

    // Constructor
    public Doctor(String id, String nombreCompleto, String especialidad) {
        super(id, nombreCompleto); // Esto llama al constructor de la clase padre (Persona)
        this.especialidad = especialidad;
    }

    // Getter y Setter
    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }
}