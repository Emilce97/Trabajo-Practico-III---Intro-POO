
// 1. Registro de Estudiantes
class Estudiante {
    String nombre;
    String apellido;
    String curso;
    double calificacion;

    public Estudiante(String nombre, String apellido, String curso, double calificacion) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.curso = curso;
        this.calificacion = calificacion;
    }

    public void mostrarInfo() {
        System.out.println("Estudiante: " + nombre + " " + apellido +
                " | Curso: " + curso +
                " | Calificación: " + calificacion);
    }

    public void subirCalificacion(double puntos) {
        calificacion += puntos;
    }

    public void bajarCalificacion(double puntos) {
        calificacion -= puntos;
        if (calificacion < 0) calificacion = 0;
    }
}

// 2. Registro de Mascotas
class Mascota {
    String nombre;
    String especie;
    int edad;

    public Mascota(String nombre, String especie, int edad) {
        this.nombre = nombre;
        this.especie = especie;
        this.edad = edad;
    }

    public void mostrarInfo() {
        System.out.println("Mascota: " + nombre +
                " | Especie: " + especie +
                " | Edad: " + edad);
    }

    public void cumplirAnios() {
        edad++;
    }
}

// 3. Encapsulamiento con la Clase Libro
class Libro {
    private String titulo;
    private String autor;
    private int añoPublicacion;

    public Libro(String titulo, String autor, int añoPublicacion) {
        this.titulo = titulo;
        this.autor = autor;
        setAñoPublicacion(añoPublicacion);
    }

    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public int getAñoPublicacion() { return añoPublicacion; }

    public void setAñoPublicacion(int año) {
        if (año > 0 && año <= 2025) {
            this.añoPublicacion = año;
        } else {
            System.out.println(" Año inválido: " + año);
        }
    }
}

// 4. Gestión de Gallinas
class Gallina {
    int idGallina;
    int edad;
    int huevosPuestos;

    public Gallina(int idGallina, int edad) {
        this.idGallina = idGallina;
        this.edad = edad;
        this.huevosPuestos = 0;
    }

    public void ponerHuevo() {
        huevosPuestos++;
    }

    public void envejecer() {
        edad++;
    }

    public void mostrarEstado() {
        System.out.println("Gallina " + idGallina +
                " | Edad: " + edad +
                " | Huevos puestos: " + huevosPuestos);
    }
}

// 5. Simulación de Nave Espacial
class NaveEspacial {
    String nombre;
    int combustible;
    final int MAX_COMBUSTIBLE = 100;

    public NaveEspacial(String nombre, int combustible) {
        this.nombre = nombre;
        this.combustible = combustible;
    }

    public void despegar() {
        if (combustible >= 10) {
            combustible -= 10;
            System.out.println(" La nave " + nombre + " ha despegado.");
        } else {
            System.out.println(" No hay suficiente combustible para despegar.");
        }
    }

    public void avanzar(int distancia) {
        int consumo = distancia * 2;
        if (combustible >= consumo) {
            combustible -= consumo;
            System.out.println("La nave avanzó " + distancia + " unidades.");
        } else {
            System.out.println(" Combustible insuficiente para avanzar.");
        }
    }

    public void recargarCombustible(int cantidad) {
        if (combustible + cantidad <= MAX_COMBUSTIBLE) {
            combustible += cantidad;
            System.out.println(" Recargados " + cantidad + " de combustible.");
        } else {
            combustible = MAX_COMBUSTIBLE;
            System.out.println(" Se llenó el tanque al máximo (" + MAX_COMBUSTIBLE + ").");
        }
    }

    public void mostrarEstado() {
        System.out.println("Nave: " + nombre +
                " | Combustible: " + combustible + "/" + MAX_COMBUSTIBLE);
    }
}

// Clase principal para probar todo
public class Main {
    public static void main(String[] args) {

        // 1. Estudiante
        Estudiante e1 = new Estudiante("Juan", "Pérez", "2°A", 7.5);
        e1.mostrarInfo();
        e1.subirCalificacion(1.0);
        e1.bajarCalificacion(2.0);
        e1.mostrarInfo();

        System.out.println("---------------");

        // 2. Mascota
        Mascota m1 = new Mascota("Titina", "Perro", 3);
        m1.mostrarInfo();
        m1.cumplirAnios();
        m1.mostrarInfo();

        System.out.println("---------------");

        // 3. Libro
        Libro l1 = new Libro("El Quijote", "Cervantes", 1605);
        l1.setAñoPublicacion(3000); // inválido
        l1.setAñoPublicacion(1995); // válido
        System.out.println("Libro: " + l1.getTitulo() +
                " | Autor: " + l1.getAutor() +
                " | Año: " + l1.getAñoPublicacion());

        System.out.println("---------------");

        // 4. Gallinas
        Gallina g1 = new Gallina(1, 2);
        Gallina g2 = new Gallina(2, 1);
        g1.ponerHuevo();
        g1.envejecer();
        g2.ponerHuevo();
        g2.ponerHuevo();
        g1.mostrarEstado();
        g2.mostrarEstado();

        System.out.println("---------------");

        // 5. Nave espacial
        NaveEspacial nave = new NaveEspacial("Andrómeda", 50);
        nave.despegar();
        nave.avanzar(30); // debería fallar por falta de combustible
        nave.recargarCombustible(40);
        nave.avanzar(20); // ahora sí
        nave.mostrarEstado();
    }
}
