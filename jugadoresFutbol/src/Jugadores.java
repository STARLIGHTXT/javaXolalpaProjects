public class Jugadores {
    private String nombre;
    private String posicion;
    private int goles;
    private int partidosJugados;
    public Jugadores(String nombre,String posicion,int goles,int partidosJugados){
        setNombre(nombre);
        setPosicion(posicion);
        setGoles(goles);
        setPartidosJugados(partidosJugados);
    }
    //getters y setters

    public int getGoles() {
        return goles;
    }

    public void setGoles(int goles) {
        if (goles<0){
            throw new IllegalArgumentException("Goles ingresados no validos");
        }
        this.goles = goles;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre.trim().isEmpty()){
            throw new IllegalArgumentException("Nombre no introducido");
        }
        this.nombre = nombre;
    }

    public int getPartidosJugados() {
        return partidosJugados;
    }

    public void setPartidosJugados(int partidosJugados) {
        if (partidosJugados<0){
            throw new IllegalArgumentException("Partidos jugados no validos");
        }
        this.partidosJugados = partidosJugados;
    }

    public String getPosicion() {
        return posicion;
    }

    public void setPosicion(String posicion) {
        if (posicion.trim().isEmpty()){
            throw new IllegalArgumentException("Posicion no ingresada");
        }
        this.posicion = posicion;
    }
    //metodos

    @Override
    public String toString() {
        return "Jugadores{" +
                "goles=" + goles +
                ", nombre='" + nombre + '\'' +
                ", posicion='" + posicion + '\'' +
                ", partidosJugados=" + partidosJugados +
                '}';
    }
}
