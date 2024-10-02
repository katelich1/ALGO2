package aed;

class ArregloRedimensionableDeRecordatorios {
    private Recordatorio[] arreglo;
    private int longitud;
    public ArregloRedimensionableDeRecordatorios() {
        this.arreglo = new Recordatorio[longitud];
        return ; 
    }

    public int longitud() {
        return this.longitud;
    }

    public void agregarAtras(Recordatorio i) {
        Recordatorio[] nuevo_arreglo = new Recordatorio[this.longitud+1];
        for (int j=0;j<this.longitud;j++){
            nuevo_arreglo[j]=this.arreglo[j];
        }
        nuevo_arreglo[this.longitud]=i;
        this.arreglo=nuevo_arreglo;
        this.longitud=this.longitud+1;
    }

    public Recordatorio obtener(int i) {
        return this.arreglo[i];
    }

    public void quitarAtras() {
        Recordatorio[] modificado = new Recordatorio[this.longitud-1];
        for (int i=0;i<(this.longitud-1);i++){
            modificado[i]=this.arreglo[i];
        }
        this.arreglo=modificado;
        this.longitud=this.longitud-1;
    }

    public void modificarPosicion(int indice, Recordatorio valor) {
        Recordatorio[] copia = new Recordatorio[this.longitud];
        for (int i=0;i<longitud;i++) {
            if (i==indice) {
                copia[i]=valor;
            } else{
                copia[i]=this.arreglo[i];
            }
        }
        this.arreglo=copia;
    }

    public ArregloRedimensionableDeRecordatorios(ArregloRedimensionableDeRecordatorios vector) {
      Recordatorio[] arr = new Recordatorio[vector.longitud];
      for (int i=0;i<vector.longitud;i++){
            arr[i]=vector.arreglo[i]; //no estoy haciendo una copia profunda? solo superficila? como lo arreglo? Tendria que meterme en cada elemento (cada recordatorio) y copiar su Fecha, Horario y Mensaje?
      }
      this.arreglo=arr;
      this.longitud=vector.longitud;
    }

    public ArregloRedimensionableDeRecordatorios copiar() {
        ArregloRedimensionableDeRecordatorios retorno = new ArregloRedimensionableDeRecordatorios(this);
        return retorno;
}
}
