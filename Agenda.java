package aed;

public class Agenda {
    private Fecha fecha;
    private ArregloRedimensionableDeRecordatorios recordatorios;

    public Agenda(Fecha fechaActual) {
        this.fecha = new Fecha(fechaActual);
        this.recordatorios = new ArregloRedimensionableDeRecordatorios();
    }

    public void agregarRecordatorio(Recordatorio recordatorio) {
        Recordatorio nuevoRecordatorio = new Recordatorio(recordatorio.mensaje(), this.fechaActual(), recordatorio.horario());
        this.recordatorios.agregarAtras(nuevoRecordatorio);
    }

    private String imprimirPorLinea(ArregloRedimensionableDeRecordatorios rec) {
        String res = "";
         for (int i = 0; i < rec.longitud(); i++) {
            Recordatorio recordatorio = rec.arreglo[i];
            res += recordatorio.toString() + "\n";
         }
    return res;
    }

    @Override
    public String toString() {
        return fecha.toString()+"\n=====\n"+imprimirPorLinea(this.recordatorios);
    }

    public void incrementarDia() {
        this.fecha.incrementarDia();
    }

    public Fecha fechaActual() {
        Fecha copia = new Fecha(this.fecha);
        return copia;
    }

}
