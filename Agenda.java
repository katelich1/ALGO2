package aed;

public class Agenda {
    private Fecha fecha;
    private ArregloRedimensionableDeRecordatorios recordatorios;

    public Agenda(Fecha fechaActual) {
        this.fecha = new Fecha(fechaActual);
        this.recordatorios = new ArregloRedimensionableDeRecordatorios();
    }

    public void agregarRecordatorio(Recordatorio recordatorio) {
        recordatorios.agregarAtras(recordatorio);
    }

    @Override
    public String toString() {
        String string = new String(fechaActual()+"\n=====\n");
        for (int i=0;i<this.recordatorios.longitud();i++){
            if (fechaActual().equals(this.recordatorios.obtener(i).fecha())){
                string += this.recordatorios.obtener(i)+"" + "\n";
            }
        }
        return string;
    }

    public void incrementarDia() {
        this.fecha.incrementarDia();
    }

    public Fecha fechaActual() {
        Fecha copia = new Fecha(this.fecha);
        return copia;
    }

}
