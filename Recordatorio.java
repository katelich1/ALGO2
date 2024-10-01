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
        return this hs;
    }

    public Fecha fecha() {
        Fecha copia = new Fecha(f); //fecha es modificable x la funcion incrementar dia, asi q la tengo q copiar por el tema de Aliasing
        return copia;
    }

    public String mensaje() {
        return this.m;
    }

    @Override
    public String toString() {
        String fechaS = this.f+"";
        String horaS = this.hs+"";
        String res = this.m+" @ "+fechaS +" "+horaS;
        return res;
    }

    @Override
    public boolean equals(Object otro) {
        boolean otroEsNull =(otro==null);
        boolean claseDistinta = otro.getClass() != this.getClass();
        if (otroEsNull || claseDistinta) {
            return false;
        }
        Recordatorio otroRecordatorio = (Recordatorio) otro;
        return (this.m == otroRecordatorio.m && this.hs.equals(otroRecordatorio.hs) && this.f.equals(otroRecordatorio.f));
    }

}


