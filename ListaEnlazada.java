package aed;

import java.util.*;

public class ListaEnlazada<T> implements Secuencia<T> {
    private Nodo primero;
    private int size;

    private class Nodo {
        T valor;
        Nodo sig;
        Nodo ant;
        Nodo (T v){valor=v;}
    }

    public ListaEnlazada() {
        primero=null;
        size=0;
    }

    public int longitud() {
        return size;
    }

    public void agregarAdelante(T elem) {
        Nodo nuevo_nodo = new Nodo(elem);
        nuevo_nodo.ant=null;
        nuevo_nodo.sig=primero;
        if(primero!=null){
            primero.ant=nuevo_nodo;
        }
        primero=nuevo_nodo;
        size=size+1;
    }

    public void agregarAtras(T elem) {
        Nodo nuevo_nodo= new Nodo(elem);
        if (size==0) {
            primero=nuevo_nodo;
        } else {
            Nodo actual = primero;
            while (actual.sig != null) {
                actual=actual.sig;
            }
            actual.sig=nuevo_nodo;
            nuevo_nodo.ant=actual;
        }
        size=size+1;
    }

    public T obtener(int i) {
       int j =0;
       Nodo actual = primero;
       while (j<i){
        actual = actual.sig;
        j=j+1;
       }
       return actual.valor;
    }

    public void eliminar(int i) {
        int j=0;
        Nodo actual = primero;
        if (i==0){
            primero = actual.sig;
            if (primero!=null){
                primero.ant=null;
            }
        } else {
        while (j!=i) {
            actual=actual.sig;
            j=j+1;
        }
        if (i==size-1) {
            actual.ant.sig=null;
        } else{
            actual.ant.sig=actual.sig;
            actual.sig.ant=actual.ant;
        }
       
    }
    size--;
}
    public void modificarPosicion(int indice, T elem) {
        Nodo actual=primero;
        int j=0;
        while (j!=indice) {
            actual=actual.sig;
            j++;
        }
        actual.valor=elem;
    }

    public ListaEnlazada(ListaEnlazada<T> lista) {
        primero=null;
        size=0;
        Nodo actual=lista.primero;
        while (actual!=null){
            this.agregarAtras(actual.valor);
            actual=actual.sig;
    }
    }
    
    @Override
    public String toString() {
        Nodo actual = primero;
        String res = "[";
        while (actual!=null){
            res+=actual.valor;
            actual=actual.sig;
            if (actual!=null){
                res+=", "; 
            }
        }
        res+="]";
        return res;
    }

    private class ListaIterador implements Iterador<T> {
    	
        private int indice;

        public ListaIterador(){
            indice=0;
        }

        public boolean haySiguiente() {
	        return indice<size;
        }
        
        public boolean hayAnterior() {
	       return indice>0;
        }

        public T siguiente() {
            if (haySiguiente()){
                T res=obtener(indice);
                indice++;
                return res;
            } else {
                return null;
            }
        }
        

        public T anterior() {
            if (hayAnterior()) {
               return obtener(--indice);
            } else {
                return null;
            }
        }
    }

    public Iterador<T> iterador() {
    return new ListaIterador();
    }

}
