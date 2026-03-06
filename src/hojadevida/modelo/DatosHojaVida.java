package hojadevida.modelo;

/**
 * Modelo de datos para la Hoja de Vida.
 */
public class DatosHojaVida {

    // ========== PERSONALIZA TUS DATOS AQUÍ ==========
    private String nombre = "MABEL IVEHT DIAZ GUERRERO ";
    private String titulo = "Estudiante de ingenieria informatica";
    private String ciudad = "popayan, cauca,colombia ";
    private String telefono = "+573006317307";
    private String email = "m.diazg@unimayor.edu.co";
    private String github = "github.com/mabeldiaz";
    //----------------------------------------------------------------primer commit//
    private String[] habilidadesTecnicas = {"Java", "Git y GitHub", "Programación"};
    private String[] habilidadesBlandas = {"Trabajo en equipo y resolucion de problemas ", "Comunicación acertiva ", "Resolución de problemas"};
    private String idiomas = "Español - Nativo\nEnglish - Básico (B2)";
    //--------------------------------------------------------------segundo commit//
    private String perfil = "estudiante de informatica, le gusta la laectura,sueña con viajar y ser feliz";
    private String experiencia = "2024-2025\n[estudiante] - [univesidad coleguio mayor del cauca]\n[popayan]";
    private String educacion = "2020-2025\n[ingenieria informatica] - [coleguio mayor del cauca]\n[popayan]";
    private String[] areasInteres = {"Estructura de Datos", "Algoritmos", "Ingeniería de Software"};
    private String proyectos = "• [arduinos ] - [calcular datos por panles solares]";
    // =================================================tercer commit//

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getGithub() { return github; }
    public void setGithub(String github) { this.github = github; }
    public String[] getHabilidadesTecnicas() { return habilidadesTecnicas; }
    public void setHabilidadesTecnicas(String[] h) { this.habilidadesTecnicas = h; }
    public String[] getHabilidadesBlandas() { return habilidadesBlandas; }
    public void setHabilidadesBlandas(String[] h) { this.habilidadesBlandas = h; }
    public String getIdiomas() { return idiomas; }
    public void setIdiomas(String idiomas) { this.idiomas = idiomas; }
    public String getPerfil() { return perfil; }
    public void setPerfil(String perfil) { this.perfil = perfil; }
    public String getExperiencia() { return experiencia; }
    public void setExperiencia(String exp) { this.experiencia = exp; }
    public String getEducacion() { return educacion; }
    public void setEducacion(String ed) { this.educacion = ed; }
    public String[] getAreasInteres() { return areasInteres; }
    public void setAreasInteres(String[] a) { this.areasInteres = a; }
    public String getProyectos() { return proyectos; }
    public void setProyectos(String p) { this.proyectos = p; }

    public String getHabilidadesTecnicasFormateadas() {
        return "• " + String.join("\n• ", habilidadesTecnicas);
    }
    public String getHabilidadesBlandasFormateadas() {
        return "• " + String.join("\n• ", habilidadesBlandas);
    }
    public String getAreasInteresFormateadas() {
        return "• " + String.join("\n• ", areasInteres);
    }
}
