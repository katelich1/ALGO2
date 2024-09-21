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
        String fechaS = f+"";
        String horaS = hs+"";
        return m+" @ "+fechaS+" "+horaS;
    }

    @Override
    public boolean equals(Object otro) {
        boolean otroEsNull =(otro==null);
        boolean claseDistinta = otro.getClass() != this.getClass();
        if (otroEsNull || claseDistinta) {
            return false;
        }
        Recordatorio otroRecordatorio = (Recordatorio) otro;
        Fecha copia = new Fecha(f);
        Fecha copia2 = new Fecha(otroRecordatorio.f);
        return (this.m == otroRecordatorio.m && this.hs==otroRecordatorio.hs && this.copia==otroRecordatorio.copia2);
    }

}
