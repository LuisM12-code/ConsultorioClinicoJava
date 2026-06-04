public class Cita {
    private String idCita;
    private String fechaHora;
    private String motivo;
    private Doctor doctor;
    private Paciente paciente;

    // Constructor
    public Cita(String idCita, String fechaHora, String motivo, Doctor doctor, Paciente paciente) {
        this.idCita = idCita;
        this.fechaHora = fechaHora;
        this.motivo = motivo;
        this.doctor = doctor;
        this.paciente = paciente;
    }

    // Getters
    public String getIdCita() { return idCita; }
    public String getFechaHora() { return fechaHora; }
    public String getMotivo() { return motivo; }
    public Doctor getDoctor() { return doctor; }
    public Paciente getPaciente() { return paciente; }
}