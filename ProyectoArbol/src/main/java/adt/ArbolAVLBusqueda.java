/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package adt;
import adt.NodoBinario;
import excepciones.ExcepcionDatoNoExiste;
import excepciones.ExcepcionDatoYaExiste;
/**
 *
 * @author Nicolas Jr
 */
public class ArbolAVLBusqueda <T extends Comparable<T>> extends ArbolBinarioBusqueda<T>{
    private final static int RANGO_LIMITE =1;
    
    @Override
    public void insertar(T datoAInsertar) throws ExcepcionDatoYaExiste {
        if (datoAInsertar==null) {
            throw new IllegalArgumentException("No se pueden Insertar Datos Nulos");
        }
        super.raiz = this.insertar(raiz, datoAInsertar);
    }
    
    private NodoBinario<T> insertar(NodoBinario<T> nodoEnTurno, T datoAInsertar) throws ExcepcionDatoYaExiste{
        if (NodoBinario.esNodoVacio(nodoEnTurno)) {
            return new NodoBinario<>(datoAInsertar);
        }
        T datoDelNodoEnTurno = nodoEnTurno.getDato();
        if (datoAInsertar.compareTo(datoDelNodoEnTurno)<0) {
            NodoBinario<T> supuestoNuevoHijoIzq = this.insertar(nodoEnTurno.getHijoIzquierdo(), datoAInsertar);
            nodoEnTurno.setHijoIzquierdo(supuestoNuevoHijoIzq);
            return this.balancear(nodoEnTurno);
        }
        if (datoAInsertar.compareTo(datoDelNodoEnTurno)>0) {
            NodoBinario<T> supuestoNuevoHijoDer = this.insertar(nodoEnTurno.getHijoDerecho(), datoAInsertar);
            nodoEnTurno.setHijoDerecho(supuestoNuevoHijoDer);
            return this.balancear(nodoEnTurno);
        }
        throw new ExcepcionDatoYaExiste();
    }
    
    @Override
    public void eliminar(T datoAEliminar) throws ExcepcionDatoNoExiste {
        if (datoAEliminar==null) {
            throw new IllegalArgumentException("No se pueden Eliminar Datos Nulos");
        }
        super.raiz = this.eliminar(super.raiz, datoAEliminar);
    }
    
    private NodoBinario<T> eliminar(NodoBinario<T> nodoEnTurno, T datoAEliminar) throws ExcepcionDatoNoExiste {
        if (NodoBinario.esNodoVacio(nodoEnTurno)) {
            throw new ExcepcionDatoNoExiste();
        }
        T datoDelNodoEnTurno = nodoEnTurno.getDato();
        if (datoAEliminar.compareTo(datoDelNodoEnTurno)<0) {
            NodoBinario<T> supuestoNuevoHijoIzq = this.eliminar(nodoEnTurno.getHijoIzquierdo(), datoAEliminar);
            nodoEnTurno.setHijoIzquierdo(supuestoNuevoHijoIzq);
            return this.balancear(nodoEnTurno);
        }
        if (datoAEliminar.compareTo(datoDelNodoEnTurno)>0) {
            NodoBinario<T> supuestoNuevoHijoDer = this.eliminar(nodoEnTurno.getHijoDerecho(), datoAEliminar);
            nodoEnTurno.setHijoDerecho(supuestoNuevoHijoDer);
            return this.balancear(nodoEnTurno);
        }
        //Caso 1
        if (NodoBinario.esNodoVacio(nodoEnTurno)) {
            return (NodoBinario.nodoVacio());
        }
        //Caso 2 a
        if (!nodoEnTurno.esVacioHijoIzquierdo() && nodoEnTurno.esVacioHijoDerecho()) {
            return this.balancear(nodoEnTurno.getHijoIzquierdo());
        }
        //Caso 2 b
        if (nodoEnTurno.esVacioHijoIzquierdo() && !nodoEnTurno.esVacioHijoDerecho()) {
            return this.balancear(nodoEnTurno.getHijoDerecho());
        }
        //Caso 3
        T datoDeReemplazo = super.obtenerSucesorInOrden(nodoEnTurno.getHijoDerecho());
        NodoBinario<T> supestoNuevoHijoDer = this.eliminar(nodoEnTurno.getHijoDerecho(), datoDeReemplazo);
        nodoEnTurno.setHijoDerecho(supestoNuevoHijoDer);
        nodoEnTurno.setDato(datoDeReemplazo);
        return balancear(nodoEnTurno);
    }
    
    private NodoBinario<T> balancear(NodoBinario<T> nodoEnTurno) {
        int diferencia = diferenciaDeAlturaHijos(nodoEnTurno);
        if (diferencia>RANGO_LIMITE) {
            if (diferenciaDeAlturaHijos(nodoEnTurno.getHijoIzquierdo())<0) {
                return rotacionDobleADerecha(nodoEnTurno);
            }
            return rotarDerecha(nodoEnTurno);
        }else if (diferencia<-RANGO_LIMITE) {
            if (diferenciaDeAlturaHijos(nodoEnTurno.getHijoDerecho())>0) {
                return rotacionDobleAIzquierda(nodoEnTurno);
            }
            return rotarIzquierda(nodoEnTurno);
        }
        return nodoEnTurno; 
    }
    
    private NodoBinario<T> rotarIzquierda(NodoBinario<T> nodoEnTurno) {
        NodoBinario<T> nuevaRaiz = nodoEnTurno.getHijoDerecho();
        nodoEnTurno.setHijoDerecho(nuevaRaiz.getHijoIzquierdo());
        nuevaRaiz.setHijoIzquierdo(nodoEnTurno);
        return nodoEnTurno;
    }
    
    private NodoBinario<T> rotarDerecha(NodoBinario<T> nodoEnTurno) {
        NodoBinario<T> nuevaRaiz = nodoEnTurno.getHijoIzquierdo();
        nodoEnTurno.setHijoIzquierdo(nuevaRaiz.getHijoDerecho());
        nuevaRaiz.setHijoDerecho(nodoEnTurno);
        return nodoEnTurno;
    }

    private NodoBinario<T> rotacionDobleAIzquierda(NodoBinario<T> nodoEnTurno) {
        nodoEnTurno.setHijoDerecho(rotarDerecha(nodoEnTurno.getHijoDerecho()));
        return rotarIzquierda(nodoEnTurno);
    }
    
    private NodoBinario<T> rotacionDobleADerecha(NodoBinario<T> nodoEnTurno) {
        nodoEnTurno.setHijoIzquierdo(rotarIzquierda(nodoEnTurno.getHijoIzquierdo()));
        return rotarDerecha(nodoEnTurno);
    }
    
    private int diferenciaDeAlturaHijos(NodoBinario<T> nodoEnTurno) {
        if (NodoBinario.esNodoVacio(nodoEnTurno)) {
            return 0;
        }
        return altura(nodoEnTurno.getHijoIzquierdo()) - altura(nodoEnTurno.getHijoDerecho());
    }
}
