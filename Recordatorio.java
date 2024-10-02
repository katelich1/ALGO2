package aed;

public class Recordatorio {
    private String mensaje;
    private Fecha fecha;
    private Horario horario;

    public Recordatorio(String mensaje, Fecha fecha, Horario horario) {
        this.mensaje = mensaje;
        this.fecha=  new Fecha(fecha);
        this.horario=  horario;
    }

    public Horario horario() {
        return this.horario;
    }

    public Fecha fecha() {
        Fecha copia = new Fecha(this.fecha); //fecha es modificable x la funcion incrementar dia, asi q la tengo q copiar por el tema de Aliasing
        return copia;
    }

    public String mensaje() {
        return this.mensaje;
    }

    @Override
    public String toString() {
        return this.mensaje+" @ "+this.fecha+"" + " " + this.horario+"";
    }

    @Override
    public boolean equals(Object otro) {
        boolean otroEsNull =(otro==null);
        boolean claseDistinta = otro.getClass() != this.getClass();
        if (otroEsNull || claseDistinta) {
            return false;
        }
        Recordatorio otroRecordatorio = (Recordatorio) otro;
        return (this.mensaje == otroRecordatorio.mensaje && this.horario.equals(otroRecordatorio.horario) && this.fecha.equals(otroRecordatorio.fecha));
    }

}
