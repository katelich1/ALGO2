package aed;

class ArregloRedimensionableDeRecordatorios {
    private Recordatorio[] arreglo;
    private int l;
    public ArregloRedimensionableDeRecordatorios() {
        arreglo = new Recordatorio[l];
        return ; 
    }

    public int longitud() {
        return l;
    }

    public void agregarAtras(Recordatorio i) {
        Recordatorio[] nuevo_arreglo = new Recordatorio[l+1];
        for (int j=0;j<l;j++){
            nuevo_arreglo[j]=arreglo[j];
        }
        nuevo_arreglo[l]=i;
        arreglo=nuevo_arreglo;
        l=l+1;
    }

    public Recordatorio obtener(int i) {
        return arreglo[i];
    }

    public void quitarAtras() {
        Recordatorio[] modificado = new Recordatorio[l-1];
        for (int i=0;i<(l-1);i++){
            modificado[i]=arreglo[i];
        }
        arreglo=modificado;
        l=l-1;
    }

    public void modificarPosicion(int indice, Recordatorio valor) {
        Recordatorio[] copia = new Recordatorio[l];
        for (int i=0;i<l;i++) {
            if (i==indice) {
                copia[i]=valor;
            } else{
                copia[i]=arreglo[i];
            }
        }
        arreglo=copia;
    }

    public ArregloRedimensionableDeRecordatorios(ArregloRedimensionableDeRecordatorios vector) {
      Recordatorio[] arr = new Recordatorio[vector.l];
      for (int i=0;i<vector.l;i++){
            arr[i]=vector.arreglo[i]; //no estoy haciendo una copia profunda? solo superficila? como lo arreglo? Tendria que meterme en cada elemento (cada recordatorio) y copiar su Fecha, Horario y Mensaje?
      }
      arreglo=arr;
      l=vector.l;
    }

    public ArregloRedimensionableDeRecordatorios copiar() {
        ArregloRedimensionableDeRecordatorios retorno = new ArregloRedimensionableDeRecordatorios(this);
        return retorno;
}
}