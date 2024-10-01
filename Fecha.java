package aed;

public class Fecha {
    private int elDia;
    private int elMes;
    public Fecha(int dia, int mes) {
        elDia = dia;
        elMes = mes;
    }

    public Fecha(Fecha fecha) {
        elDia=fecha.dia();
        elMes=fecha.mes();
    }

    public Integer dia() {
        return this.elDia;
    }

    public Integer mes() {
        return this.elMes;
    }

    public String toString() {
        String d=this.elDia+"";
        String m=this.elMes+"";
        String res = d+"/"+m;
        return res;
    }

    @Override
    public boolean equals(Object otra) {
        boolean otraEsNull = (otra==null);
        boolean claseDistinta = otra.getClass() != this.getClass();
        if (otraEsNull || claseDistinta) {
            return false;
        }
        Fecha otraFecha = (Fecha) otra;
        return (this.elDia == otraFecha.elDia && this.elMes==otraFecha.elMes);
    }

    public void incrementarDia() {
        if (elDia==diasEnMes(elMes)) {
            elDia=1;
            if (elMes==12) {
                elMes=1;
            } else {
                elMes++;
            }
        } else {
            elDia++;
        }
    }

    private int diasEnMes(int mes) {
        int dias[] = {
                // ene, feb, mar, abr, may, jun
                31, 28, 31, 30, 31, 30,
                // jul, ago, sep, oct, nov, dic
                31, 31, 30, 31, 30, 31
        };
        return dias[mes - 1];
    }

}
