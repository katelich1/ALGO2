package aed;

public class Horario {
    private int h;
    private int m; 
    public Horario(int hora, int minutos) {
        h = hora;
        m = minutos;
    }

    public int hora() {
        return this.h;
    }

    public int minutos() {
        return this.m;
    }

    @Override
    public String toString() {
        String horita = this.h+"";
        String minutito = this.m+"";
        String res = horita+":"+minutito;
        return res ;
    }

    @Override
    public boolean equals(Object otro) {
        boolean otroEsNull = (otro==null);
        boolean claseDistinta = otro.getClass() != this.getClass();
        if (otroEsNull || claseDistinta) {
            return false;
        }
        Horario otroHora = (Horario) otro;
        return (this.h == otroHora.h && this.m==otroHora.m);
    }
}
