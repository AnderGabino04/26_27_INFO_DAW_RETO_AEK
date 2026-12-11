
import java.util.Scanner;

/**
 * Programa principal del sistema de gestion academica de la Escuela de Idiomas AEK.
 *
 * @author InfoServices S.L.
 * @version 1.0
 */
public class EscuelaDeIdiomasAEK {

    private static final String SEPARADOR =
            "==========================================================================";

    private static final String SEPARADOR_CORTO =
            "========================================";

    /**
     * Inicia el programa y controla el menu principal.
     *
     * @param args argumentos recibidos desde la linea de comandos
     */
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        GestionUsuarios usuarios = new GestionUsuarios();
        GestionMatriculas matriculas = new GestionMatriculas();
        OfertaAcademica oferta = new OfertaAcademica();

        int menu = 0;

        while (menu != 7) {

            mostrarMenu(usuarios);

            try {
                menu = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                menu = 0;
            }

            ejecutarOpcion(menu, sc, usuarios, matriculas, oferta);
        }

        sc.close();
    }

    /**
     * Muestra las opciones disponibles del menu principal.
     *
     * @param usuarios gestor de usuarios
     */
    private static void mostrarMenu(GestionUsuarios usuarios) {

        System.out.println(" ");
        System.out.println(SEPARADOR);
        System.out.println("====================SISTEMA DE GESTION ACADEMICA AEK======================");
        System.out.println(SEPARADOR);

        if (usuarios.isSesionIniciada()) {
            System.out.println(" [ Usuario: " + usuarios.getUsuarioRegistrado()
                    + " | Estado: SESION INICIADA ]");
        } else {
            System.out.println(" [ Estado: MODO INVITADO (Sin registrar) ]");
        }

        System.out.println("---------------------------------------------------------");
        System.out.println(" 1. Consultar oferta de cursos y horarios (Acceso libre)");
        System.out.println(" 2. Registrarse como nuevo usuario");

        if (usuarios.isSesionIniciada()) {
            System.out.println(" 3. Realizar preinscripcion");
            System.out.println(" 4. Realizar matricula oficial");
            System.out.println(" 5. Consultar mi ficha de alumno");
            System.out.println(" 6. Cerrar Sesion");
        } else {
            System.out.println(" 3. Iniciar sesion");
        }

        System.out.println(" 7. Salir");
        System.out.println(SEPARADOR);
        System.out.print("Seleccione una opcion (1-7): ");
    }

    /**
     * Ejecuta la opcion seleccionada por el usuario.
     *
     * @param menu opcion seleccionada
     * @param sc lector de teclado
     * @param usuarios gestor de usuarios
     * @param matriculas gestor de matriculas
     * @param oferta oferta academica
     */
    private static void ejecutarOpcion(
            int menu,
            Scanner sc,
            GestionUsuarios usuarios,
            GestionMatriculas matriculas,
            OfertaAcademica oferta) {

        switch (menu) {
            case 1:
                oferta.consultarOferta(sc);
                break;

            case 2:
                usuarios.registrar(sc);
                break;

            case 3:
                if (usuarios.isSesionIniciada()) {
                    matriculas.realizarPreinscripcion(sc);
                } else {
                    usuarios.iniciarSesion(sc);
                }
                break;

            case 4:
                if (usuarios.isSesionIniciada()) {
                    matriculas.realizarMatricula(sc);
                } else {
                    System.out.println("");
                    System.out.println(
                            "ACCESO RESTRINGIDO: Debes iniciar sesion para matricularte.");
                }
                break;

            case 5:
                if (usuarios.isSesionIniciada()) {
                    matriculas.consultarFicha(usuarios);
                } else {
                    System.out.println("Debes iniciar sesion primero.");
                }
                break;

            case 6:
                if (usuarios.isSesionIniciada()) {
                    usuarios.cerrarSesion();
                } else {
                    System.out.println("");
                    System.out.println(" Opcion no disponible en modo invitado.");
                }
                break;

            case 7:
                System.out.println("");
                System.out.println(" Saliendo de la plataforma AEK. ¡Hasta pronto!");
                System.out.println("");
                break;

            default:
                System.out.println("");
                System.out.println(" Opcion no valida. Introduce un numero entre 1 y 7.");
                break;
        }
    }

    /**
     * Gestiona el registro, el inicio y el cierre de sesion.
     */
    public static class GestionUsuarios {

        private boolean sesionIniciada = false;
        private boolean existeRegistro = true;
        private String usuarioRegistrado = "aimar";
        private String emailRegistrado = "aimar@gmail.com";
        private String contraRegistrada = "1234";

        public boolean isSesionIniciada() {
            return sesionIniciada;
        }

        public String getUsuarioRegistrado() {
            return usuarioRegistrado;
        }

        public String getEmailRegistrado() {
            return emailRegistrado;
        }

        /**
         * Registra un usuario nuevo y deja su sesion iniciada.
         *
         * @param sc lector de teclado
         */
        public void registrar(Scanner sc) {

            System.out.println("");
            System.out.println(SEPARADOR_CORTO);
            System.out.println("            REGISTRO EN AEK             ");
            System.out.println(SEPARADOR_CORTO);

            System.out.print(" Introduce tu nombre de usuario: ");
            usuarioRegistrado = sc.nextLine();

            System.out.print(" Introduce tu correo electronico: ");
            emailRegistrado = sc.nextLine();

            System.out.print(" Introduce tu contrasena: ");
            contraRegistrada = sc.nextLine();

            existeRegistro = true;
            sesionIniciada = true;

            System.out.println("");
            System.out.println(" [OK] Registro completado con exito.");
            System.out.println(" [OK] Sesion iniciada como: " + usuarioRegistrado);
        }

        /**
         * Comprueba las credenciales del usuario.
         *
         * @param sc lector de teclado
         */
        public void iniciarSesion(Scanner sc) {

            System.out.println("");
            System.out.println(SEPARADOR_CORTO);
            System.out.println("            INICIO DE SESION            ");
            System.out.println(SEPARADOR_CORTO);

            System.out.print(" Usuario o correo electronico: ");
            String usuarioIngresado = sc.nextLine();

            System.out.print(" Contrasena: ");
            String contraIngresada = sc.nextLine();

            if (existeRegistro
                    && (usuarioIngresado.equals(usuarioRegistrado)
                    || usuarioIngresado.equals(emailRegistrado))
                    && contraIngresada.equals(contraRegistrada)) {

                sesionIniciada = true;

                System.out.println("");
                System.out.println(" [OK] Acceso concedido. Bienvenido/a "
                        + usuarioRegistrado);

            } else {
                System.out.println("");
                System.out.println(" ERROR: Usuario/correo o contrasena incorrectos.");
            }
        }

        /**
         * Cierra la sesion actual.
         */
        public void cerrarSesion() {

            sesionIniciada = false;

            System.out.println("");
            System.out.println(" Has cerrado sesion correctamente.");
        }
    }

    /**
     * Gestiona la preinscripcion, la matricula y la ficha del alumno.
     */
    public static class GestionMatriculas {

        private boolean preinscripcionHecha = false;
        private boolean matriculadoHecha = false;

        private String cursoPreinscrito = "";
        private String nivelPreinscrito = "";
        private String turnoPreinscrito = "";

        private String ibanMatricula = "";
        private String titularMatricula = "";

        /**
         * Recoge los datos necesarios para realizar una preinscripcion.
         *
         * @param sc lector de teclado
         */
        public void realizarPreinscripcion(Scanner sc) {

            System.out.println("");
            System.out.println(SEPARADOR_CORTO);
            System.out.println("      FORMULARIO DE PREINSCRIPCION      ");
            System.out.println(SEPARADOR_CORTO);

            System.out.print(" Idioma (Euskera, Ingles, Frances, Aleman): ");
            cursoPreinscrito = sc.nextLine();

            System.out.print(" Nivel deseado (A1, A2, B1, B2, C1): ");
            nivelPreinscrito = sc.nextLine();

            System.out.print(" Turno de preferencia (Manana / Tarde): ");
            turnoPreinscrito = sc.nextLine();

            preinscripcionHecha = true;

            System.out.println("");
            System.out.println(" [OK] Preinscripcion realizada con exito.");
            System.out.println(" Solicitud: " + cursoPreinscrito
                    + " | Nivel: " + nivelPreinscrito
                    + " | Turno: " + turnoPreinscrito);
        }

        /**
         * Formaliza la matricula si existe una preinscripcion.
         *
         * @param sc lector de teclado
         */
        public void realizarMatricula(Scanner sc) {

            System.out.println("");
            System.out.println(SEPARADOR_CORTO);
            System.out.println("           MATRICULA OFICIAL            ");
            System.out.println(SEPARADOR_CORTO);

            if (preinscripcionHecha) {

                System.out.println("Preinscripcion activa: " + cursoPreinscrito
                        + " (Nivel " + nivelPreinscrito + ")");
                System.out.println("");

                System.out.print(" Nombre y apellidos del titular: ");
                titularMatricula = sc.nextLine();

                System.out.print(" Numero de IBAN para el cobro: ");
                ibanMatricula = sc.nextLine();

                matriculadoHecha = true;

                System.out.println("");
                System.out.println("[OK] Matricula oficial confirmada con exito.");
                System.out.println("Alumno matriculado en: "
                        + cursoPreinscrito + " " + nivelPreinscrito);

            } else {
                System.out.println(
                        "ERROR: Debes realizar la preinscripcion antes de matricularte.");
                System.out.println("Por favor, usa la Opcion 3 del menu principal.");
            }
        }

        /**
         * Muestra los datos y el estado academico del usuario.
         *
         * @param usuarios gestor de usuarios
         */
        public void consultarFicha(GestionUsuarios usuarios) {

            System.out.println("");
            System.out.println("FICHA DE ALUMNO");
            System.out.println("Usuario: " + usuarios.getUsuarioRegistrado());
            System.out.println("Email: " + usuarios.getEmailRegistrado());

            if (matriculadoHecha) {

                System.out.println("Estado: MATRICULADO OFICIALMENTE");
                System.out.println("Curso: " + cursoPreinscrito);
                System.out.println("Nivel: " + nivelPreinscrito);
                System.out.println("Turno: " + turnoPreinscrito);
                System.out.println("Titular: " + titularMatricula);
                System.out.println("IBAN: " + ibanMatricula);

            } else if (preinscripcionHecha) {

                System.out.println("Estado: PREINSCRITO");
                System.out.println("Curso: " + cursoPreinscrito);
                System.out.println("Nivel: " + nivelPreinscrito);
                System.out.println("Turno: " + turnoPreinscrito);

            } else {
                System.out.println("Estado: Sin solicitudes activas.");
            }
        }
    }

    /**
     * Muestra los idiomas disponibles, sus niveles y horarios.
     */
    public static class OfertaAcademica {

        /**
         * Permite consultar la oferta academica de AEK.
         *
         * @param sc lector de teclado
         */
        public void consultarOferta(Scanner sc) {

            int opcionCurso;

            System.out.println(" ");
            System.out.println(SEPARADOR);
            System.out.println("IDIOMAS DISPONIBLES");
            System.out.println(SEPARADOR);
            System.out.println("1.\tEuskera");
            System.out.println("2.\tIngles");
            System.out.println("3.\tFrances");
            System.out.println("4.\tAleman");
            System.out.println(SEPARADOR);
            System.out.print("Seleccione un idioma:\t");

            try {
                opcionCurso = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                opcionCurso = 0;
            }

            switch (opcionCurso) {

                case 1:
                    System.out.println("  ");
                    System.out.println("--- NIVELES Y HORARIOS DE EUSKERA ---");
                    System.out.println(" - Nivel A1: Lu y Mi (Mananas) 09:00-11:30 | Ma y Ju (Tardes) 17:00-19:30");
                    System.out.println(" - Nivel A2: Lu, Mi y Vi (Mananas) 10:00-12:30");
                    System.out.println(" - Nivel B1: Ma y Ju (Tardes) 18:00-20:30");
                    System.out.println(" - Nivel B2: Lu y Mi (Mananas) 08:30-11:00 | Ma y Ju (Tardes) 16:30-19:00");
                    System.out.println(" - Nivel C1: Sin plazos abiertos actualmente.");
                    break;

                case 2:
                    System.out.println("  ");
                    System.out.println("--- NIVELES Y HORARIOS DE INGLES ---");
                    System.out.println(" - Nivel A1: Lu y Mi (Mananas) 09:30-11:30");
                    System.out.println(" - Nivel A2: Ma y Ju (Tardes) 16:00-18:00");
                    System.out.println(" - Nivel B1: Lu y Mi (Mananas) 11:00-13:00 | Ma y Ju (Tardes) 18:00-20:00");
                    System.out.println(" - Nivel B2: Ma y Ju (Tardes) 19:00-21:00");
                    System.out.println(" - Nivel C1: Sin plazos abiertos actualmente.");
                    break;

                case 3:
                    System.out.println("  ");
                    System.out.println("--- NIVELES Y HORARIOS DE FRANCES ---");
                    System.out.println(" - Nivel A1: Ma y Ju (Tardes) 17:30-19:30");
                    System.out.println(" - Nivel A2: Sin plazos abiertos actualmente.");
                    System.out.println(" - Nivel B1: Lu, Mi y Vi (Mananas) 10:00-12:00");
                    System.out.println(" - Nivel B2: Lu y Mi (Mananas) 09:00-11:00 | Ma y Ju (Tardes) 18:00-20:00");
                    System.out.println(" - Nivel C1: Vi (Tardes intensivo) 16:00-20:00");
                    break;

                case 4:
                    System.out.println("  ");
                    System.out.println("--- NIVELES Y HORARIOS DE ALEMAN ---");
                    System.out.println(" - Nivel A1: Lu y Mi (Mananas) 08:30-10:30");
                    System.out.println(" - Nivel A2: Ma y Ju (Tardes) 16:30-18:30");
                    System.out.println(" - Nivel B1: Sin plazos abiertos actualmente.");
                    System.out.println(" - Nivel B2: Ma y Ju (Tardes) 18:30-20:30");
                    System.out.println(" - Nivel C1: Sin plazos abiertos actualmente.");
                    break;

                default:
                    System.out.println("\nERROR: Opcion de idioma no valida.");
                    break;
            }
        }
    }
}
