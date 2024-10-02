package aed;

public class Horario {
    private int hora;
    private int minutos; 
    
    public Horario(int hora, int minutos) {
        this.hora = hora;
        this.minutos = minutos;
    }

    public int hora() {
        return this.hora;
    }

    public int minutos() {
        return this.minutos;
    }

    @Override
    public String toString() {
        return this.hora+""+":"+this.minutos+"" ;
    }

    @Override
    public boolean equals(Object otro) {
        boolean otroEsNull = (otro==null);
        boolean claseDistinta = otro.getClass() != this.getClass();
        if (otroEsNull || claseDistinta) {
            return false;
        }
        Horario otroHora = (Horario) otro;
        return (this.hora == otroHora.hora && this.minutos==otroHora.minutos);
    }
}
