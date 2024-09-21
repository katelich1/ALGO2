package aed;

public class Recordatorio {
    private String m;
    private Fecha f;
    private Horario hs;

    public Recordatorio(String mensaje, Fecha fecha, Horario horario) {
        m = mensaje;
        f=  new Fecha(fecha);
        hs=  horario;
    }

    public Horario horario() {
        return hs;
    }

    public Fecha fecha() {
        Fecha copia = new Fecha(f); //fecha es modificable x la funcion incrementar dia, asi q la tengo q copiar por el tema de Aliasing
        return copia;
    }

    public String mensaje() {
        return m;
    }

    @Override
    public String toString() {
        // Implementar
        return "";
    }

    @Override
    public boolean equals(Object otro) {
        // Implementar
        return true;
    }

}
