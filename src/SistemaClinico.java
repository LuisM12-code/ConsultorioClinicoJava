import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;

public class SistemaClinico implements Almacenable {
    private List<Doctor> doctores;
    private List<Paciente> pacientes;
    private List<Cita> citas;
    private Administrador admin;
    private Scanner scanner;

    public SistemaClinico() {
        doctores = new ArrayList<>();
        pacientes = new ArrayList<>();
        citas = new ArrayList<>();
        scanner = new Scanner(System.in);
        // Administrador por defecto
        admin = new Administrador("admin1", "Administrador Principal", "1234");
    }

    public void iniciar() {
        cargarDatos();
        iniciarSesion();
        menuPrincipal();
    }

    private void iniciarSesion() {
        boolean autenticado = false;
        System.out.println("=== BIENVENIDO AL CONSULTORIO CLÍNICO ===");
        while (!autenticado) {
            System.out.print("Ingrese ID de Administrador: ");
            String id = scanner.nextLine();
            System.out.print("Ingrese Contraseña: ");
            String pass = scanner.nextLine();

            if (id.equals(admin.getId()) && pass.equals(admin.getPassword())) {
                autenticado = true;
                System.out.println("¡Inicio de sesión exitoso!");
            } else {
                System.out.println("Error: Credenciales incorrectas. Intente de nuevo.\n");
            }
        }
    }

    private void menuPrincipal() {
        boolean salir = false;
        while (!salir) {
            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("1. Alta de Doctor");
            System.out.println("2. Alta de Paciente");
            System.out.println("3. Crear Cita");
            System.out.println("4. Salir y Guardar");
            System.out.print("Seleccione una opción: ");

            try {
                int opcion = scanner.nextInt();
                scanner.nextLine(); // Limpiar el buffer del teclado

                switch (opcion) {
                    case 1:
                        altaDoctor();
                        break;
                    case 2:
                        altaPaciente();
                        break;
                    case 3:
                        crearCita();
                        break;
                    case 4:
                        guardarDatos();
                        salir = true;
                        System.out.println("Saliendo del sistema... ¡Hasta luego!");
                        break;
                    default:
                        System.out.println("Opción no válida. Ingrese un número del 1 al 4.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Entrada no válida. Por favor, ingrese un número entero.");
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("Ocurrió un error inesperado: " + e.getMessage());
            }
        }
    }

    private void altaDoctor() {
        System.out.print("ID del Doctor: ");
        String id = scanner.nextLine();
        System.out.print("Nombre Completo: ");
        String nombre = scanner.nextLine();
        System.out.print("Especialidad: ");
        String especialidad = scanner.nextLine();

        doctores.add(new Doctor(id, nombre, especialidad));
        System.out.println("¡Doctor registrado con éxito!");
    }

    private void altaPaciente() {
        System.out.print("ID del Paciente: ");
        String id = scanner.nextLine();
        System.out.print("Nombre Completo: ");
        String nombre = scanner.nextLine();

        pacientes.add(new Paciente(id, nombre));
        System.out.println("¡Paciente registrado con éxito!");
    }

    private void crearCita() {
        if (doctores.isEmpty() || pacientes.isEmpty()) {
            System.out.println("Error: Debe registrar al menos un doctor y un paciente antes de agendar citas.");
            return;
        }

        System.out.print("ID de la Cita: ");
        String idCita = scanner.nextLine();
        System.out.print("Fecha y Hora (Ej. 20/10/2023 10:00 AM): ");
        String fechaHora = scanner.nextLine();
        System.out.print("Motivo de la Cita: ");
        String motivo = scanner.nextLine();

        System.out.print("Ingrese el ID del Doctor para esta cita: ");
        String idDoctor = scanner.nextLine();
        Doctor doctorSeleccionado = null;
        for (Doctor d : doctores) {
            if (d.getId().equals(idDoctor)) {
                doctorSeleccionado = d;
                break;
            }
        }

        System.out.print("Ingrese el ID del Paciente para esta cita: ");
        String idPaciente = scanner.nextLine();
        Paciente pacienteSeleccionado = null;
        for (Paciente p : pacientes) {
            if (p.getId().equals(idPaciente)) {
                pacienteSeleccionado = p;
                break;
            }
        }

        if (doctorSeleccionado != null && pacienteSeleccionado != null) {
            citas.add(new Cita(idCita, fechaHora, motivo, doctorSeleccionado, pacienteSeleccionado));
            System.out.println("¡Cita agendada con éxito!");
        } else {
            System.out.println("Error: Doctor o Paciente no encontrado.");
        }
    }

    @Override
    public void guardarDatos() {
        File directorio = new File("db");
        if (!directorio.exists()) {
            directorio.mkdir();
        }

        try {
            PrintWriter writerDoctores = new PrintWriter(new FileWriter("db/doctores.csv"));
            for (Doctor d : doctores) {
                writerDoctores.println(d.getId() + "," + d.getNombreCompleto() + "," + d.getEspecialidad());
            }
            writerDoctores.close();

            PrintWriter writerPacientes = new PrintWriter(new FileWriter("db/pacientes.csv"));
            for (Paciente p : pacientes) {
                writerPacientes.println(p.getId() + "," + p.getNombreCompleto());
            }
            writerPacientes.close();

            PrintWriter writerCitas = new PrintWriter(new FileWriter("db/citas.csv"));
            for (Cita c : citas) {
                writerCitas.println(c.getIdCita() + "," + c.getFechaHora() + "," + c.getMotivo() + "," +
                        c.getDoctor().getId() + "," + c.getPaciente().getId());
            }
            writerCitas.close();

            System.out.println("Datos guardados correctamente en la carpeta 'db'.");
        } catch (Exception e) {
            System.out.println("Error al guardar los archivos: " + e.getMessage());
        }
    }

    @Override
    public void cargarDatos() {
        File directorio = new File("db");
        if (!directorio.exists()) {
            System.out.println("La base de datos no existe. Se creará una nueva al guardar.");
            return;
        }

        try {
            File fileDoctores = new File("db/doctores.csv");
            if (fileDoctores.exists()) {
                Scanner scannerDocs = new Scanner(fileDoctores);
                while (scannerDocs.hasNextLine()) {
                    String linea = scannerDocs.nextLine();
                    String[] datos = linea.split(",");
                    if (datos.length == 3) {
                        doctores.add(new Doctor(datos[0], datos[1], datos[2]));
                    }
                }
                scannerDocs.close();
            }

            File filePacientes = new File("db/pacientes.csv");
            if (filePacientes.exists()) {
                Scanner scannerPac = new Scanner(filePacientes);
                while (scannerPac.hasNextLine()) {
                    String linea = scannerPac.nextLine();
                    String[] datos = linea.split(",");
                    if (datos.length == 2) {
                        pacientes.add(new Paciente(datos[0], datos[1]));
                    }
                }
                scannerPac.close();
            }
        } catch (Exception e) {
            System.out.println("Error al cargar los archivos: " + e.getMessage());
        }
    }
}