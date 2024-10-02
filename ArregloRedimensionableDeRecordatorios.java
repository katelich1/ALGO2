package aed;

class ArregloRedimensionableDeRecordatorios {
    private Recordatorio[] arreglo;
    private int longitud;

    public ArregloRedimensionableDeRecordatorios() {
        this.arreglo = new Recordatorio[0];
        this.longitud=0;
        return ; 
    }

    public int longitud() {
        return longitud;
    }

    public void agregarAtras(Recordatorio i) {
        this.longitud=this.longitud+1;
        Recordatorio[] nuevo_arreglo = new Recordatorio[this.longitud];
        for (int j=0;j<this.longitud-1;j++){
            nuevo_arreglo[j]=this.arreglo[j];
        }
        nuevo_arreglo[this.longitud-1]=i;
        this.arreglo=nuevo_arreglo;
        
    }

    public Recordatorio obtener(int i) {
        return this.arreglo[i];
    }

    public void quitarAtras() {
        this.longitud=this.longitud-1;
        Recordatorio[] modificado = new Recordatorio[this.longitud];
        for (int i=0;i<this.longitud;i++){
            modificado[i]=this.arreglo[i];
        }
        this.arreglo=modificado;
        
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
        this.longitud=vector.longitud;
        this.arreglo= new Recordatorio[vector.longitud];
      for (int i=0;i<vector.longitud;i++){
            this.arreglo[i]=vector.obtener(i); 
      }
      this.longitud=vector.longitud();
      
    }

    public ArregloRedimensionableDeRecordatorios copiar() {
        ArregloRedimensionableDeRecordatorios retorno = new ArregloRedimensionableDeRecordatorios();
        for (int i=0;i<this.longitud;i++){
            retorno.agregarAtras(this.arreglo[i]);
        }
        return retorno;
}
}
