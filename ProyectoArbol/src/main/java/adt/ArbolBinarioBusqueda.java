/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package adt;

import excepciones.ExcepcionDatoNoExiste;
import excepciones.ExcepcionDatoYaExiste;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Stack;

/**
 *
 * @author Nicolas Jr
 */
public class ArbolBinarioBusqueda <T extends Comparable<T>> implements IArbolBusqueda<T>{

    protected NodoBinario<T> raiz;
    
    public ArbolBinarioBusqueda() {
    }
    
    public ArbolBinarioBusqueda(List<T> listaRecorridoInOrden,List<T> listaRecorrido, int tipo) {
        if (tipo==0) {
            this.raiz = this.reconstruccionArbolInOrdenPreOrden(listaRecorridoInOrden, listaRecorrido);
        }else if (tipo==1) {
           this.raiz = this.reconstruccionArbolInOrdenPostOrden(listaRecorridoInOrden, listaRecorrido);
        }else{
            throw new IllegalArgumentException("Seleccione un valor entre 0 y 1");
        }
    }
    
    private NodoBinario<T> reconstruccionArbolInOrdenPreOrden (List<T> listaRecorridoInOrden,List<T> listaRecorridoPreOrden) {
        if (listaRecorridoInOrden.isEmpty() || listaRecorridoPreOrden.isEmpty()) {
            return null;
        }
        
        T datoDeListaPreOrden = listaRecorridoPreOrden.get(0);
        NodoBinario<T> nuevoNodo = new NodoBinario<>(datoDeListaPreOrden);
        int posDeDatoDeListaPreOrdenEnInOrden = listaRecorridoInOrden.indexOf(datoDeListaPreOrden);
        
        List<T> listaInOrdenXIzq = listaRecorridoInOrden.subList(0, posDeDatoDeListaPreOrdenEnInOrden);
        List<T> listaPreOrdenXIzq = listaRecorridoPreOrden.subList(1, listaInOrdenXIzq.size()+1);
        
        List<T> listaInOrdenXDer = listaRecorridoInOrden.subList(listaInOrdenXIzq.size()+1, listaRecorridoInOrden.size());
        List<T> listaPreOrdenXDer = listaRecorridoPreOrden.subList(listaPreOrdenXIzq.size()+1, listaRecorridoPreOrden.size());
        
        NodoBinario<T> nuevoHijoXIzq = reconstruccionArbolInOrdenPreOrden(listaInOrdenXIzq, listaPreOrdenXIzq);
        NodoBinario<T> nuevoHijoXDer = reconstruccionArbolInOrdenPreOrden(listaInOrdenXDer, listaPreOrdenXDer);
        
        nuevoNodo.setHijoIzquierdo(nuevoHijoXIzq);
        nuevoNodo.setHijoDerecho(nuevoHijoXDer);
        
        return nuevoNodo;
    }
    
    private NodoBinario<T> reconstruccionArbolInOrdenPostOrden (List<T> listaRecorridoInOrden,List<T> listaRecorridoPostOrden) {
        if (listaRecorridoInOrden.isEmpty() && listaRecorridoPostOrden.isEmpty()) {
            return null;
        }
        
        T datoDeListaPostOrden =  listaRecorridoPostOrden.get(listaRecorridoPostOrden.size()-1);
        NodoBinario<T> nuevoNodo = new NodoBinario<>(datoDeListaPostOrden);
        int posDeDatoDeListaPostOrdenEnInOrden = listaRecorridoInOrden.indexOf((T) datoDeListaPostOrden);
        
        List<T> listaInOrdenXIzq = listaRecorridoInOrden.subList(0, posDeDatoDeListaPostOrdenEnInOrden);
        List<T> listaPostOrdenXIzq = listaRecorridoPostOrden.subList(0, listaInOrdenXIzq.size());
        
        List<T> listaInOrdenXDer = listaRecorridoInOrden.subList(listaInOrdenXIzq.size()+1, listaRecorridoInOrden.size());
        List<T> listaPostOrdenXDer = listaRecorridoPostOrden.subList(listaPostOrdenXIzq.size(), listaRecorridoPostOrden.size()-1);
        
        NodoBinario<T> nuevoHijoIzq = reconstruccionArbolInOrdenPostOrden(listaInOrdenXIzq, listaPostOrdenXIzq);
        NodoBinario<T> nuevoHijoDer = reconstruccionArbolInOrdenPostOrden(listaInOrdenXDer, listaPostOrdenXDer);
        
        nuevoNodo.setHijoIzquierdo(nuevoHijoIzq);
        nuevoNodo.setHijoDerecho(nuevoHijoDer);
        
        return nuevoNodo;
    }
    
    @Override
    public void insertar(T datoAInsertar) throws ExcepcionDatoYaExiste {
        if (datoAInsertar==null) {
            throw new IllegalArgumentException("No se puden Insertar Datos Nulos");
        }
        this.raiz = this.insertar(raiz, datoAInsertar);
    }
    
    private NodoBinario<T> insertar(NodoBinario<T> nodoEnTurno, T datoAInsertar) throws ExcepcionDatoYaExiste{
        if (NodoBinario.esNodoVacio(nodoEnTurno)) {
            return new NodoBinario<>(datoAInsertar);
        }
        T datoDelNodoEnTurno = nodoEnTurno.getDato();
        if (datoAInsertar.compareTo(datoDelNodoEnTurno)<0) {
            NodoBinario<T> supuestoNuevoHijoIzq = this.insertar(nodoEnTurno.getHijoIzquierdo(), datoAInsertar);
            nodoEnTurno.setHijoIzquierdo(supuestoNuevoHijoIzq);
            return nodoEnTurno;
        }
        if (datoAInsertar.compareTo(datoDelNodoEnTurno)>0) {
            NodoBinario<T> supuestoNuevoHijoDer = this.insertar(nodoEnTurno.getHijoDerecho(), datoAInsertar);
            nodoEnTurno.setHijoDerecho(supuestoNuevoHijoDer);
            return nodoEnTurno;
        }
        throw new ExcepcionDatoYaExiste();
    }
    
    public void insertarIt(T datoAInsertar) throws ExcepcionDatoYaExiste {
        if (datoAInsertar==null) {
            throw new IllegalArgumentException("No se puden insertar Da tos Nulos");
        }
        if (this.esArbolVacio()) {
            this.raiz = new NodoBinario<>(datoAInsertar);
            return;
        }
        NodoBinario<T> nodoEnTurno = this.raiz;
        NodoBinario<T> nodoAnterior = NodoBinario.nodoVacio();
        while (!NodoBinario.esNodoVacio(nodoEnTurno)) {
            nodoAnterior = nodoEnTurno;
            T datoDelNodoEnTurno = nodoEnTurno.getDato();
            if (datoAInsertar.compareTo(datoDelNodoEnTurno)<0) {
                nodoEnTurno= nodoEnTurno.getHijoIzquierdo();
            }else if (datoAInsertar.compareTo(datoDelNodoEnTurno)>0){
                nodoEnTurno = nodoEnTurno.getHijoDerecho();
            }else{
                throw new ExcepcionDatoYaExiste();
            }
        }
        NodoBinario<T> nuevoNodo = new NodoBinario<>(datoAInsertar);
        T datoDelNodoAnterior = nodoAnterior.getDato();
        if (datoAInsertar.compareTo(datoDelNodoAnterior)<0) {
            nodoAnterior.setHijoIzquierdo(nuevoNodo);
        }else{
            nodoAnterior.setHijoDerecho(nuevoNodo);
        }       
    }

    @Override
    public void eliminar(T datoAEliminar) throws ExcepcionDatoNoExiste {
        if (datoAEliminar==null) {
            throw new IllegalArgumentException("No se pueden eliminar Datos Nulos");
        }
        this.raiz = eliminar(raiz, datoAEliminar);
    }
    
    private NodoBinario<T> eliminar(NodoBinario<T> nodoEnTurno, T datoAEliminar) throws ExcepcionDatoNoExiste{
        if (NodoBinario.esNodoVacio(nodoEnTurno)) {
            throw new ExcepcionDatoNoExiste();
        }
        T datoDelNodoEnTurno = nodoEnTurno.getDato();
        if (datoAEliminar.compareTo(datoDelNodoEnTurno)<0) {
            NodoBinario<T> supestoNuevoHijoIzq = this.eliminar(nodoEnTurno.getHijoIzquierdo(), datoAEliminar);
            nodoEnTurno.setHijoIzquierdo(supestoNuevoHijoIzq);
            return nodoEnTurno;
        }
        if (datoAEliminar.compareTo(datoDelNodoEnTurno)>0) {
            NodoBinario<T> supestoNuevoHijoDer = this.eliminar(nodoEnTurno.getHijoDerecho(), datoAEliminar);
            nodoEnTurno.setHijoDerecho(supestoNuevoHijoDer);
            return nodoEnTurno;
        }
        //Caso 1
        if (nodoEnTurno.esHoja()) {
            return NodoBinario.nodoVacio();
        }
        //Caso 2 a
        if (!nodoEnTurno.esVacioHijoIzquierdo() && nodoEnTurno.esVacioHijoDerecho()) {
            return nodoEnTurno.getHijoIzquierdo();
        }
        //Caso 2 b
        if (nodoEnTurno.esVacioHijoIzquierdo() && !nodoEnTurno.esVacioHijoDerecho()) {
            return nodoEnTurno.getHijoDerecho();
        }
        //Caso 3
        T datoDeReemplazo = obtenerSucesorInOrden(nodoEnTurno.getHijoDerecho());
        NodoBinario<T> supuestoNuevoHijoDer = this.eliminar(nodoEnTurno.getHijoDerecho(), datoDeReemplazo);
        nodoEnTurno.setHijoDerecho(supuestoNuevoHijoDer);
        nodoEnTurno.setDato(datoDeReemplazo);
        return nodoEnTurno;
    }

    protected T obtenerSucesorInOrden(NodoBinario<T> nodoEnTurno) {
        while (!nodoEnTurno.esVacioHijoIzquierdo()) {
            nodoEnTurno = nodoEnTurno.getHijoIzquierdo();
        }
        return nodoEnTurno.getDato();
    }

    @Override
    public T buscar(T datoABuscar) {
        if (datoABuscar==null) {
            throw new IllegalArgumentException("No se puden Buscar Datos Nulos");
        }
        NodoBinario<T> nodoEnTurno = this.raiz;
        while (!NodoBinario.esNodoVacio(nodoEnTurno)) {
            T datoDelNodoEnTurno = nodoEnTurno.getDato();
            if (datoABuscar.compareTo(datoDelNodoEnTurno)<0) {
                nodoEnTurno = nodoEnTurno.getHijoIzquierdo();
            }else if (datoABuscar.compareTo(datoDelNodoEnTurno)>0) {
                nodoEnTurno = nodoEnTurno.getHijoDerecho();
            }else{
                return datoDelNodoEnTurno;
            }
        }
        return null;
    }

    @Override
    public boolean contiene(T dato) {
        return this.buscar(dato)!=null;
    }

    @Override
    public int size() {
        int sizeArbol = 0;
        if (!this.esArbolVacio()) {
            Queue<NodoBinario<T>> colaDeNodos = new LinkedList<>();
            colaDeNodos.offer(raiz);
            while (!colaDeNodos.isEmpty()) {
                NodoBinario<T> nodoEnTurno = colaDeNodos.poll();
                if (!nodoEnTurno.esVacioHijoIzquierdo()) {
                    colaDeNodos.offer(nodoEnTurno.getHijoIzquierdo());
                }
                if (!nodoEnTurno.esVacioHijoDerecho()) {
                    colaDeNodos.offer(nodoEnTurno.getHijoDerecho());
                }  
                sizeArbol++;             
            }
        }
        return sizeArbol;
    }
    
    public int sizeR() {
        return size(this.raiz);
    }

    protected int size(NodoBinario<T> nodoEnTurno) {
        if (NodoBinario.esNodoVacio(nodoEnTurno)) {
            return 0;
        }
        int sizeXIzq = size(nodoEnTurno.getHijoIzquierdo());
        int sizeXDer = size(nodoEnTurno.getHijoDerecho());
        return sizeXIzq+sizeXDer+1;
    }
    
    @Override
    public int altura() {
        int alturaArbol = 0;
        if (!this.esArbolVacio()) {
            Queue<NodoBinario<T>> colaDeNodos = new LinkedList<>();
            colaDeNodos.offer(raiz);
            while (!colaDeNodos.isEmpty()) {
                int cantNodos = colaDeNodos.size();
                for (int i=0; i<cantNodos; i++) {
                NodoBinario<T> nodoEnTurno = colaDeNodos.poll();    
                if (!nodoEnTurno.esVacioHijoIzquierdo()) {
                        colaDeNodos.offer(nodoEnTurno.getHijoIzquierdo());
                    }
                    if (!nodoEnTurno.esVacioHijoDerecho()) {
                        colaDeNodos.offer(nodoEnTurno.getHijoDerecho());
                    }
                }
                alturaArbol++;
            }
        }
        return alturaArbol;
    }
    
    public int alturaR() {
        return altura(this.raiz);
    }

    protected int altura(NodoBinario<T> nodoEnTurno) {
        if (NodoBinario.esNodoVacio(nodoEnTurno)) {
            return 0;
        }
        int alturaXIzq = altura(nodoEnTurno.getHijoIzquierdo());
        int alturaXDer = altura(nodoEnTurno.getHijoDerecho());
        if (alturaXIzq>=alturaXDer) {
            return alturaXIzq + 1;
        }
        return alturaXDer + 1;
    }
 
    @Override
    public int nivel() {
        int nivelArbol=-1;
        if (!this.esArbolVacio()) {
            Queue<NodoBinario<T>> colaDeNodos = new LinkedList<>();
            colaDeNodos.offer(raiz);
            while (!colaDeNodos.isEmpty()) {
                int cantNodos= colaDeNodos.size();   
                for (int i=0; i<cantNodos; i++) {
                    NodoBinario<T> nodoEnTurno= colaDeNodos.poll();
                    if (!nodoEnTurno.esVacioHijoIzquierdo()) {
                        colaDeNodos.offer(nodoEnTurno.getHijoIzquierdo());
                    }
                    if (!nodoEnTurno.esVacioHijoDerecho()) {
                        colaDeNodos.offer(nodoEnTurno.getHijoDerecho());
                    }
                }
                nivelArbol++;
            }
        }
        return nivelArbol;
    }
        
    public int nivelR() {
        return nivel(this.raiz);
    }

    private int nivel(NodoBinario<T> nodoEnTurno) {
        if (NodoBinario.esNodoVacio(nodoEnTurno)) {
            return -1;
        }
        int nivelXIzq = nivel(nodoEnTurno.getHijoIzquierdo());
        int nivelXDer = nivel(nodoEnTurno.getHijoDerecho());
        if (nivelXIzq>=nivelXDer) {
            return nivelXIzq + 1;
        }
        return nivelXDer + 1;
    }
    
    @Override
    public void vaciar() {
        this.raiz= NodoBinario.nodoVacio();
    }

    @Override
    public boolean esArbolVacio() {
        return NodoBinario.esNodoVacio(raiz);
    }

    @Override
    public List<T> recorridoEnInOrden() {
        List<T> listaDelRecorrido = new LinkedList<>();
        recorridoEnInOrden(raiz, listaDelRecorrido);
        return listaDelRecorrido;
    }   
    
    public void recorridoEnInOrden(NodoBinario<T> nodoEnTurno, List<T> listaDelRecorrido) {
        if (NodoBinario.esNodoVacio(nodoEnTurno)) {
            return;
        }
        recorridoEnInOrden(nodoEnTurno.getHijoIzquierdo(), listaDelRecorrido);
        listaDelRecorrido.add(nodoEnTurno.getDato());
        recorridoEnInOrden(nodoEnTurno.getHijoDerecho(), listaDelRecorrido);
    }
    
    public List<T> recorridoEnInOrdenIt() {
        List<T> listaDelRecorrido = new LinkedList<>();
        if (!this.esArbolVacio()) {
            Stack<NodoBinario<T>> pilaDeNodos = new Stack<>();
            insertarEnPilaInOrden(raiz, pilaDeNodos);
            while (!pilaDeNodos.isEmpty()) {
                NodoBinario<T> nodoEnTurno = pilaDeNodos.pop();
                T datoDelNodoEnTurno = nodoEnTurno.getDato();
                listaDelRecorrido.add(datoDelNodoEnTurno);
                insertarEnPilaInOrden(nodoEnTurno.getHijoDerecho(), pilaDeNodos);
            }
        }
        return listaDelRecorrido;
    }

    private void insertarEnPilaInOrden(NodoBinario<T> nodoEnTurno, Stack<NodoBinario<T>> pilaDeNodos) {
        while (!NodoBinario.esNodoVacio(nodoEnTurno)) {
            pilaDeNodos.push(nodoEnTurno);
            nodoEnTurno = nodoEnTurno.getHijoIzquierdo();
        }
    }
        
    @Override
    public List<T> recorridoEnPreOrden() {
        List<T> listaDelRecorrido = new LinkedList<>();
        recorridoEnPreOrden(raiz, listaDelRecorrido);
        return listaDelRecorrido;
    }   
    
    public void recorridoEnPreOrden(NodoBinario<T> nodoEnTurno, List<T> listaDelRecorrido) {
        if (NodoBinario.esNodoVacio(nodoEnTurno)) {
            return;
        }
        listaDelRecorrido.add(nodoEnTurno.getDato());
        recorridoEnPreOrden(nodoEnTurno.getHijoIzquierdo(), listaDelRecorrido);
        recorridoEnPreOrden(nodoEnTurno.getHijoDerecho(), listaDelRecorrido);
    }
    
    public List<T> recorridoEnPreOrdenIt() {
        List<T> listaDelRecorrido = new LinkedList<>();
        if (!this.esArbolVacio()) {
            Stack<NodoBinario<T>> pilaDeNodos = new Stack<>();
            pilaDeNodos.push(raiz);
            while (!pilaDeNodos.isEmpty()) {
                NodoBinario<T> nodoEnTurno = pilaDeNodos.pop();
                T datoDelNodoEnTurno = nodoEnTurno.getDato();
                listaDelRecorrido.add(datoDelNodoEnTurno);
                if (!nodoEnTurno.esVacioHijoIzquierdo()) {
                    pilaDeNodos.push(nodoEnTurno.getHijoIzquierdo());
                }
                if (!nodoEnTurno.esVacioHijoDerecho()) {
                    pilaDeNodos.push(nodoEnTurno.getHijoDerecho());
                }
            }
        }
        return listaDelRecorrido;
    }

    public List<T> recorridoEnPostOrdenR() {
        List<T> listaDelRecorrido = new LinkedList<>();
        recorridoEnPostOrden(raiz, listaDelRecorrido);
        return listaDelRecorrido;
    }   
    
    public void recorridoEnPostOrden(NodoBinario<T> nodoEnTurno, List<T> listaDelRecorrido) {
        if (NodoBinario.esNodoVacio(nodoEnTurno)) {
            return;
        }
        recorridoEnPostOrden(nodoEnTurno.getHijoIzquierdo(), listaDelRecorrido);
        recorridoEnPostOrden(nodoEnTurno.getHijoDerecho(), listaDelRecorrido);
        listaDelRecorrido.add(nodoEnTurno.getDato());
    }
    
    @Override
    public List<T> recorridoEnPostOrden() {
        List<T> listaDelRecorrido = new LinkedList<>();
        if (!this.esArbolVacio()) {
            Stack<NodoBinario<T>> pilaDeNodos = new Stack<>();
            insertarEnPilaPostOrden(raiz, pilaDeNodos);
            while (!pilaDeNodos.isEmpty()) {
                NodoBinario<T> nodoEnTurno = pilaDeNodos.pop();
                listaDelRecorrido.add(nodoEnTurno.getDato());
                if (!pilaDeNodos.isEmpty()) {
                    NodoBinario<T> nodoDelTope = pilaDeNodos.peek();
                    if (!nodoDelTope.esVacioHijoDerecho() && nodoEnTurno!=nodoDelTope.getHijoDerecho()) {
                        insertarEnPilaPostOrden(nodoDelTope.getHijoDerecho(), pilaDeNodos);
                    }
                }
            }
        }
        return listaDelRecorrido;
    }
    
    private void insertarEnPilaPostOrden(NodoBinario<T> nodoEnTurno, Stack<NodoBinario<T>> pilaDeNodos) {
        while (!NodoBinario.esNodoVacio(nodoEnTurno)) {
            pilaDeNodos.push(nodoEnTurno);
            if (!nodoEnTurno.esVacioHijoIzquierdo()) {
                nodoEnTurno = nodoEnTurno.getHijoIzquierdo();
            }else{
                nodoEnTurno = nodoEnTurno.getHijoDerecho();
            }
        }
    }    
        
    @Override
    public List<T> recorridoPorNiveles() {
        List<T> listaDelRecorrido = new LinkedList<>();
        if (!this.esArbolVacio()) {
            Queue<NodoBinario<T>> colaDeNodos = new LinkedList<>();
            colaDeNodos.offer(raiz);
            while (!colaDeNodos.isEmpty()) {
                NodoBinario<T> nodoEnTurno = colaDeNodos.poll();
                T datoDelNodoEnTurno = nodoEnTurno.getDato();
                listaDelRecorrido.add(datoDelNodoEnTurno);;
                if (!nodoEnTurno.esVacioHijoIzquierdo()) {
                    colaDeNodos.offer(nodoEnTurno.getHijoIzquierdo());
                }
                if (!nodoEnTurno.esVacioHijoDerecho()) {
                    colaDeNodos.offer(nodoEnTurno.getHijoDerecho());
                }
            }
        }
        return listaDelRecorrido;
    }

    @Override
    public int cantidadDeHojas() {
        int cantHojas = 0;
        if (!this.esArbolVacio()) {
            Queue<NodoBinario<T>> colaDeNodos = new LinkedList<>();
            colaDeNodos.offer(raiz);
            while (!colaDeNodos.isEmpty()) {
                NodoBinario<T> nodoEnTurno = colaDeNodos.poll();
                if (nodoEnTurno.esHoja()) {
                    cantHojas++;
                }
                if (!nodoEnTurno.esVacioHijoIzquierdo()) {
                    colaDeNodos.offer(nodoEnTurno.getHijoIzquierdo());
                }
                if (!nodoEnTurno.esVacioHijoDerecho()) {
                    colaDeNodos.offer(nodoEnTurno.getHijoDerecho());
                }
            }        
        }
        return cantHojas;
    }
    
    public int cantidadDeHojasR() {
        return cantidadDeHojas(raiz);
    }

    private int cantidadDeHojas(NodoBinario<T> nodoEnTurno) {
        if (!NodoBinario.esNodoVacio(nodoEnTurno)) {
            return 0;
        }
        if (nodoEnTurno.esHoja()) {
            return 1;
        }
        int cantHojasXIzq = cantidadDeHojas(nodoEnTurno.getHijoIzquierdo());
        int cantHojasXDer = cantidadDeHojas(nodoEnTurno.getHijoDerecho());
        return cantHojasXIzq+cantHojasXDer;
    }
        
    @Override
    public int alturaDeUnDato(T dato) {
        int alturaDato = 1;
        if (!this.esArbolVacio()) {
            Queue<NodoBinario<T>> colaDeNodos = new LinkedList<>();
            colaDeNodos.offer(raiz);
            while (!colaDeNodos.isEmpty()) {
                int cantNodos = colaDeNodos.size();
                for (int i=0; i<cantNodos; i++) {
                    NodoBinario<T> nodoEnTurno = colaDeNodos.poll();
                    if (nodoEnTurno.getDato()==dato) {
                        return alturaDato;
                    }
                    if (!nodoEnTurno.esVacioHijoIzquierdo()) {
                        colaDeNodos.offer(nodoEnTurno.getHijoIzquierdo());
                    }
                    if (!nodoEnTurno.esVacioHijoDerecho())  {
                        colaDeNodos.offer(nodoEnTurno.getHijoDerecho());
                    }
                }
                alturaDato++;
            }
        }
        return 0;
    } 
    
    public int alturaDeUnDatoR(T dato) {
        return alturaDeUnDato(raiz, dato, 0);
    }

    private int alturaDeUnDato(NodoBinario<T> nodoEnTurno,T dato, int alturaActual) {
        if (NodoBinario.esNodoVacio(nodoEnTurno)) {
            return 0;
        }
        if (dato==nodoEnTurno.getDato()) {
            return alturaActual;
        }        
        if (dato.compareTo(nodoEnTurno.getDato())<0) {
            return alturaDeUnDato(nodoEnTurno.getHijoIzquierdo(), dato, alturaActual+1);
        }else{
            return alturaDeUnDato(nodoEnTurno.getHijoDerecho(), dato, alturaActual+1);
        }
    }
    
    @Override
    public int nivelDeUnDato(T dato) {
        int nivelDato = 0;
        if (!this.esArbolVacio()) {
            Queue<NodoBinario<T>> colaDeNodos = new LinkedList<>();
            colaDeNodos.offer(raiz);
            while (!colaDeNodos.isEmpty()) {
                int cantNodos = colaDeNodos.size();
                for (int i=0; i<cantNodos; i++) {
                    NodoBinario<T> nodoEnTurno = colaDeNodos.poll();
                    if (nodoEnTurno.getDato()==dato) {
                        return nivelDato;
                    }
                    if (!nodoEnTurno.esVacioHijoIzquierdo()) {
                        colaDeNodos.offer(nodoEnTurno.getHijoIzquierdo());
                    }
                    if (!nodoEnTurno.esVacioHijoDerecho()) {
                        colaDeNodos.offer(nodoEnTurno.getHijoDerecho());
                    }
                }
                nivelDato++;
            }
        }
        return nivelDato;
    }
    
    public int nivelDeUnDatoR(T dato) {
        return nivelDeUnDato(raiz, dato, -1);
    }
    
    private int nivelDeUnDato(NodoBinario<T> nodoEnTurno, T dato, int nivelActual) {
        if (NodoBinario.esNodoVacio(nodoEnTurno)) {
            return -1;
        }
        if (dato==nodoEnTurno.getDato()) {
            return nivelActual;
        }
        if (dato.compareTo(nodoEnTurno.getDato())<0) {
            return nivelDeUnDato(nodoEnTurno.getHijoIzquierdo(), dato, nivelActual+1);
        }else{
            return nivelDeUnDato(nodoEnTurno.getHijoDerecho(), dato, nivelActual+1);
        }
    }

    @Override
    public List<T> caminoADato(T dato) throws ExcepcionDatoNoExiste {
        if (dato==null) {
            throw new IllegalArgumentException("No se pueden buscar Datos Nulos");
        }
        List<T> listaDelRecorrido = new LinkedList<>();
        NodoBinario<T> nodoEnTurno = this.raiz;
        while (!NodoBinario.esNodoVacio(nodoEnTurno)) {
            listaDelRecorrido.add(nodoEnTurno.getDato());
            T datoDelNodoEnTurno = nodoEnTurno.getDato();
            if (dato.compareTo(datoDelNodoEnTurno)<0) {
                nodoEnTurno = nodoEnTurno.getHijoIzquierdo();
            }else if (dato.compareTo(datoDelNodoEnTurno)>0) {
                nodoEnTurno = nodoEnTurno.getHijoDerecho();
            }else{
                break;
            }
        }
        return listaDelRecorrido;
    }
    
    public List<T> caminoADatoR(T dato) throws ExcepcionDatoNoExiste {
        List<T> listaDelRecorrido = new LinkedList<>();
        caminoADato(raiz, dato, listaDelRecorrido);
        return listaDelRecorrido;
    }
    
    private void caminoADato(NodoBinario<T> nodoEnTurno, T dato, List<T> listaDelRecorrido) throws ExcepcionDatoNoExiste {
        if (NodoBinario.esNodoVacio(nodoEnTurno)) {
            return;
        }
        if (dato.compareTo(nodoEnTurno.getDato())<0) {
            listaDelRecorrido.add(nodoEnTurno.getDato());
            caminoADato(nodoEnTurno.getHijoIzquierdo(), dato, listaDelRecorrido);
        }else if (dato.compareTo(nodoEnTurno.getDato())>0) {
            listaDelRecorrido.add(nodoEnTurno.getDato());
            caminoADato(nodoEnTurno.getHijoDerecho(), dato, listaDelRecorrido);
        }else if (dato==nodoEnTurno.getDato()) {
            listaDelRecorrido.add(dato);
            return;
        }else{
            throw new ExcepcionDatoNoExiste(); 
        } 
    }

    @Override
    public int contarNodosInternos() {
        int cantNodos = 0;
        if (!this.esArbolVacio()) {
            Queue<NodoBinario<T>> colaDeNodos = new LinkedList<>();
            colaDeNodos.offer(raiz);
            while (!colaDeNodos.isEmpty()) {
                NodoBinario<T> nodoEnTurno = colaDeNodos.poll();
                if (!nodoEnTurno.esHoja()) {
                    cantNodos++;
                }
                if (!nodoEnTurno.esVacioHijoIzquierdo()) {
                    colaDeNodos.offer(nodoEnTurno.getHijoIzquierdo());
                }
                if (!nodoEnTurno.esVacioHijoDerecho()) {
                    colaDeNodos.offer(nodoEnTurno.getHijoDerecho());
                }
            }
        }
        return cantNodos;
    }
        
    public int contarNodosInternosR() {
        return contarNodosInternos(raiz);
    }
    
    private int contarNodosInternos(NodoBinario<T> nodoEnTurno) {
        if (NodoBinario.esNodoVacio(nodoEnTurno)) {
            return 0;
        }
        if (!nodoEnTurno.esHoja()) {
            return 1;
        }
        int cantNodosIntXIzq = contarNodosInternos(nodoEnTurno.getHijoIzquierdo());
        int cantNodosIntXDer = contarNodosInternos(nodoEnTurno.getHijoDerecho());
        return cantNodosIntXIzq+cantNodosIntXDer;
    }

    @Override
    public int contarNodosEnNivel(int nivel) {
        int cantNodosEnNivel = 0;
        int nivelActual = 0;
        if (!this.esArbolVacio()) {
            Queue<NodoBinario<T>> colaDeNodos = new LinkedList<>();
            colaDeNodos.offer(raiz);
            while (!colaDeNodos.isEmpty() && (nivelActual<=nivel)) {
                int cantNodos = colaDeNodos.size();
                for (int i=0; i<cantNodos; i++) {
                    NodoBinario<T> nodoEnTurno = colaDeNodos.poll();
                    if (nivelActual==nivel) {
                        cantNodosEnNivel++;
                    }
                    if (!nodoEnTurno.esVacioHijoIzquierdo()) {
                        colaDeNodos.offer(nodoEnTurno.getHijoIzquierdo());
                    }
                    if (!nodoEnTurno.esVacioHijoDerecho()) {
                        colaDeNodos.offer(nodoEnTurno.getHijoDerecho());
                    }
                }    
                nivelActual++;
            }
        }
        return cantNodosEnNivel;
    }
    
    public int contarNodosEnNivelR(int nivel) {
        return contarNodosEnNivel(raiz, nivel, 0);
    }

    private int contarNodosEnNivel(NodoBinario<T> nodoEnTurno, int nivel, int nivelActual) {
        if (NodoBinario.esNodoVacio(nodoEnTurno)) {
            return 0;
        }
        if (nivelActual==nivel) {
            return 1;
        }
        int cantNodosEnNivelXIzq = contarNodosEnNivel(nodoEnTurno.getHijoIzquierdo(), nivel, nivelActual+1);
        int cantNodosEnNivelXDer = contarNodosEnNivel(nodoEnTurno.getHijoDerecho(), nivel, nivelActual+1);
        return cantNodosEnNivelXIzq + cantNodosEnNivelXDer;
    }
    
    @Override
    public List<T> listaDeDatosEnNivel(int nivel) {
        List<T> listaDelRecorrido = new LinkedList<>();
        listaDeDatosEnNivel(raiz, listaDelRecorrido, nivel, 0);
        return listaDelRecorrido;
    }

    private void listaDeDatosEnNivel(NodoBinario<T> nodoEnTurno, List<T> listaDelRecorrido, int nivel, int nivelActual) {
        if (NodoBinario.esNodoVacio(nodoEnTurno)) {
            return;
        }
        if (nivelActual==nivel) {
           listaDelRecorrido.add(nodoEnTurno.getDato());
        }
        listaDeDatosEnNivel(nodoEnTurno.getHijoIzquierdo(), listaDelRecorrido, nivel, nivelActual+1);
        listaDeDatosEnNivel(nodoEnTurno.getHijoDerecho(), listaDelRecorrido, nivel, nivelActual+1);
    }
    
    @Override
    public boolean tieneHijosCompletosEnNivel(int nivel) {
        int nivelActual = 0;
        if (!this.esArbolVacio()) {
            Queue<NodoBinario<T>> colaDeNodos = new LinkedList<>();
            colaDeNodos.offer(raiz);
            while (!colaDeNodos.isEmpty()) {
                int cantNodos = colaDeNodos.size();
                for (int i=0; i<cantNodos; i++) {
                    NodoBinario<T> nodoEnTurno = colaDeNodos.poll();
                    if (nivelActual==nivel) {
                        if (nodoEnTurno.esVacioHijoIzquierdo() || nodoEnTurno.esVacioHijoDerecho()) {
                            return false;
                        }
                    }
                }
                nivelActual++;
            }
        }
        return nivelActual>nivel;
    }
    
    public boolean tieneHijosCompletosEnNivelR(int nivel) {
        return tieneHijosCompletosEnNivel(raiz, nivel, 0);
    }
    
    private boolean tieneHijosCompletosEnNivel(NodoBinario<T> nodoEnTurno,int nivel, int nivelActual) {
        if (NodoBinario.esNodoVacio(nodoEnTurno)) {
            return false;
        }
        if (nivelActual==nivel) {
            return nodoEnTurno.esVacioHijoIzquierdo() && nodoEnTurno.esVacioHijoDerecho();
        }
        boolean tieneHijosCompXIzq = tieneHijosCompletosEnNivel(nodoEnTurno.getHijoIzquierdo(), nivel, nivelActual+1);
        boolean tieneHijosCompXDer = tieneHijosCompletosEnNivel(nodoEnTurno.getHijoDerecho(), nivel, nivelActual+1);
        return tieneHijosCompXIzq && tieneHijosCompXDer;
    }    

    @Override
    public int contarHojasDespuesDelNivel(int nivel) {
        int cantHojas = 0;
        int nivelActual = 0;
        if (!this.esArbolVacio()){
            Queue<NodoBinario<T>> colaDeNodos = new LinkedList<>();
            colaDeNodos.offer(raiz);
            while (!colaDeNodos.isEmpty()) {
                int cantNodos = colaDeNodos.size();
                for (int i=0; i<cantNodos; i++) {
                    NodoBinario<T> nodoEnTurno = colaDeNodos.poll();
                    if (nivelActual>nivel && nodoEnTurno.esHoja()) {
                        cantHojas++;
                    }
                    if (!nodoEnTurno.esVacioHijoIzquierdo()) {
                        colaDeNodos.offer(nodoEnTurno.getHijoIzquierdo());
                    }
                    if (!nodoEnTurno.esVacioHijoDerecho()) {
                        colaDeNodos.offer(nodoEnTurno.getHijoDerecho());
                    }
                }
                nivelActual++;
            }
        }
        return cantHojas;
    }
    
    public int contarHojasDespuesDelNivelR(int nivel) {    
        return contarHojasDespuesDelNivel(raiz, nivel, 0);
    }
    
    private int contarHojasDespuesDelNivel(NodoBinario<T> nodoEnTurno, int nivel, int nivelActual) {
        if (NodoBinario.esNodoVacio(nodoEnTurno)) {
            return 0;
        }
        if (nivelActual>nivel && nodoEnTurno.esHoja()) {
            return 1;
        }
        int cantHojasXIzq = contarHojasDespuesDelNivel(nodoEnTurno.getHijoIzquierdo(), nivel, nivelActual+1);
        int cantHojasXDer = contarHojasDespuesDelNivel(nodoEnTurno.getHijoDerecho(), nivel, nivelActual+1);
        return cantHojasXIzq+cantHojasXDer;
    }    

    @Override
    public int contarHijosVaciosEnNivel(int nivel) {
        if (nivel>0) {
            return contarHijosVaciosEnNivel(raiz, nivel, 0);
        }
        return 0;
    }
    
    private int contarHijosVaciosEnNivel(NodoBinario<T> nodoEnTurno, int nivel, int nivelActual) {
        if (NodoBinario.esNodoVacio(nodoEnTurno)) {
            return 0;
        }
        if (nivel==nivelActual) {
            if (nodoEnTurno.esHoja()) {
                return 2;
            }else if (nodoEnTurno.esVacioHijoIzquierdo()) {
                return 1;
            }else if (nodoEnTurno.esVacioHijoDerecho()) {
                return 1;
            }
        }
        int cantHijosVaciosEnNivelXIzq = contarHijosVaciosEnNivel(nodoEnTurno.getHijoIzquierdo(), nivel, nivelActual+1);
        int cantHijosVaciosEnNivelXDer = contarHijosVaciosEnNivel(nodoEnTurno.getHijoDerecho(), nivel, nivelActual+1);
        return cantHijosVaciosEnNivelXIzq+cantHijosVaciosEnNivelXDer;
    }
    
    @Override
    public  int cantidadHojasYNodosConAlMenosUnHijo() {
        int cantHojas=0;
        if (!this.esArbolVacio()) {
            Stack<NodoBinario<T>> pilaDeNodos = new Stack<>();
            insertarEnPilaPostOrden(raiz, pilaDeNodos);
            while (!pilaDeNodos.isEmpty()) {
                NodoBinario<T> nodoEnTurno = pilaDeNodos.pop();
                if (nodoEnTurno.esVacioHijoIzquierdo() || nodoEnTurno.esVacioHijoDerecho()) {
                    cantHojas++;
                }
                if (!pilaDeNodos.isEmpty()) {
                    NodoBinario<T> nodoDelTope = pilaDeNodos.peek();
                    if (!nodoDelTope.esVacioHijoDerecho() && nodoEnTurno!=nodoDelTope.getHijoDerecho()) {
                        insertarEnPilaPostOrden(nodoDelTope.getHijoDerecho(), pilaDeNodos);
                    }
                }
            }
        }
        return cantHojas;
    } 
    
    @Override
    public String toStringVertical() {
        if (this.raiz == null) {
            return "(raíz) ||\n";
        }
        return toStringVertical("", "(raíz)", this.raiz, true);
    }

    private String toStringVertical(String prefix, String branchLabel, NodoBinario<T> nodoActual, boolean esUltimo) {
        if (nodoActual == null) {
            return prefix + branchLabel + " ||\n";
        }

        StringBuilder sb = new StringBuilder();
        sb.append(prefix)
          .append(branchLabel)
          .append(" ")
          .append(nodoActual.getDato() == null ? "||" : nodoActual.getDato())
          .append("\n");

        // Prefijo nuevo: si es el último hijo, solo espacios, si no, línea vertical
        String nuevoPrefijo = prefix + (esUltimo ? "   " : "|  ");

        // Hijo izquierdo (si existe, no es el último si también hay derecho)
        boolean izqEsUltimo = (nodoActual.getHijoDerecho()== null);
        if (nodoActual.getHijoIzquierdo()!= null) {
            sb.append(toStringVertical(nuevoPrefijo, "|--(I)", nodoActual.getHijoIzquierdo(), izqEsUltimo));
        } else {
            sb.append(nuevoPrefijo).append("|--(I) ||\n");
        }

        // Hijo derecho (si existe, siempre es el último)
        if (nodoActual.getHijoDerecho()!= null) {
            sb.append(toStringVertical(nuevoPrefijo, "\\--(D)", nodoActual.getHijoDerecho(), true));
        } else {
            sb.append(nuevoPrefijo).append("\\--(D) ||\n");
        }
        return sb.toString();
    }      
}
