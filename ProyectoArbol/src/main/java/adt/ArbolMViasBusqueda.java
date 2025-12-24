/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package adt;

import excepciones.ExcepcionDatoNoExiste;
import excepciones.ExcepcionDatoYaExiste;
import excepciones.ExcepcionOrdenInvalido;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import javax.naming.LimitExceededException;

/**
 *
 * @author Nicolas Jr
 */
public class ArbolMViasBusqueda <T extends Comparable<T>> implements IArbolBusqueda<T>{
    protected static final int ORDEN_MINIMO = 3;
    protected static final int POSICION_INVALIDA = -1;
    protected NodoMVias<T> raiz;
    protected int orden;
    
    public ArbolMViasBusqueda(){
        this.orden=ORDEN_MINIMO;
    }
    
    public ArbolMViasBusqueda(int orden) throws ExcepcionOrdenInvalido {
        if (orden<ORDEN_MINIMO){
            throw new ExcepcionOrdenInvalido();
        }
        this.orden=orden;
    }

    @Override
    public void insertar(T datoAInsertar) throws ExcepcionDatoYaExiste {
        if (datoAInsertar==null) {
            throw new IllegalArgumentException("No se pueden Insertar Datos Nulos");
        }
        if (this.esArbolVacio()) {
            this.raiz = new NodoMVias<>(orden, datoAInsertar);
        }
        NodoMVias<T> nodoEnTurno = this.raiz;
        while (!NodoMVias.esNodoVacio(nodoEnTurno)) {
            int posicionDeDato = buscarPosicionDeDatoEnNodo(nodoEnTurno, datoAInsertar);
            if (posicionDeDato!=POSICION_INVALIDA) {
                throw new ExcepcionDatoYaExiste();
            }
            if (nodoEnTurno.esHoja()) {
                if (nodoEnTurno.estanDatosLlenos()) {
                    int posicionPorDondeBajar = buscarPosicionPorDondeBajar(nodoEnTurno, datoAInsertar);
                    NodoMVias<T> nuevoNodo = new NodoMVias<>(orden, datoAInsertar);
                    nodoEnTurno.setHijo(posicionPorDondeBajar, nuevoNodo);
                }else{
                    insertarDatoOrdenadoEnNodo(nodoEnTurno, datoAInsertar);
                }
                nodoEnTurno = NodoMVias.nodoVacio();
            }else{
                int posicionPorDondeBajar = buscarPosicionPorDondeBajar(nodoEnTurno, datoAInsertar);
                if (nodoEnTurno.esHijoVacio(posicionPorDondeBajar)) {
                    NodoMVias<T> nuevoNodo = new NodoMVias<>(orden, datoAInsertar);
                    nodoEnTurno.setHijo(posicionPorDondeBajar, nuevoNodo);
                    nodoEnTurno = NodoMVias.nodoVacio();
                }else{
                    nodoEnTurno= nodoEnTurno.getHijo(posicionPorDondeBajar);
                }
            }
        }
    }

    protected int buscarPosicionPorDondeBajar(NodoMVias<T> nodoEnTurno, T datoAInsertar){
        int posicion=0;
        while ((posicion<nodoEnTurno.nroDeDatosNoVacios()) && (datoAInsertar.compareTo(nodoEnTurno.getDato(posicion))>0)) {
            posicion++;
        }
        return posicion;
    }
    
    protected void insertarDatoOrdenadoEnNodo(NodoMVias<T> nodoEnTurno, T datoAInsertar){
        int posicion=0;
        while ((posicion<nodoEnTurno.nroDeDatosNoVacios()) && (datoAInsertar.compareTo(nodoEnTurno.getDato(posicion))>0)) {
            posicion++;
        }
        for (int i=nodoEnTurno.nroDeDatosNoVacios(); i>posicion; i--){
            T datoDeNodo=nodoEnTurno.getDato(i-1);
            nodoEnTurno.setDato(i, datoDeNodo);
        }
        nodoEnTurno.setDato(posicion, datoAInsertar);
    }
    
    protected int buscarPosicionDeDatoEnNodo(NodoMVias<T> nodoEnTurno, T datoAInsertar){
        for (int i=0; i<nodoEnTurno.nroDeDatosNoVacios(); i++){
            T datoEnTurno =nodoEnTurno.getDato(i);
            if (datoAInsertar.compareTo(datoEnTurno)==0){
                return i;
            }
        }
        return POSICION_INVALIDA;
    }
    //CORREGIR...
    @Override
    public void eliminar(T datoAEliminar) throws ExcepcionDatoNoExiste {
        this.raiz = eliminar(this.raiz, datoAEliminar);
    }

    private NodoMVias<T> eliminar(NodoMVias<T> nodoActual, T datoAEliminar) throws ExcepcionDatoNoExiste {
        if (NodoMVias.esNodoVacio(nodoActual)) {
            throw new ExcepcionDatoNoExiste("Dato no existe en el árbol");
        }

        int posicionDelDato = buscarPosicionDeDatoEnNodo(nodoActual, datoAEliminar);

        if (posicionDelDato == POSICION_INVALIDA) {
            int posicionPorDondeBajar = buscarPosicionPorDondeBajar(nodoActual, datoAEliminar);
            NodoMVias<T> hijoModificado = eliminar(nodoActual.getHijo(posicionPorDondeBajar), datoAEliminar);
            nodoActual.setHijo(posicionPorDondeBajar, hijoModificado);
            return nodoActual;
        }

        // Caso 1: nodo hoja
        if (nodoActual.esHoja()) {
            eliminarDatoDePosicion(nodoActual, posicionDelDato);
            if (nodoActual.nroDeDatosNoVacios() == 0) {
                return NodoMVias.nodoVacio();
            }
            return nodoActual;
        }

        // Caso 2 y 3: nodo interno
        T datoReemplazo;
        if (existenHijosDespuesDePosicion(nodoActual, posicionDelDato)) {
            datoReemplazo = buscarSucesorInOrden(nodoActual, posicionDelDato);
        } else {
            datoReemplazo = buscarPredecesorInOrden(nodoActual, posicionDelDato);
        }

        nodoActual.setDato(posicionDelDato, datoReemplazo);
        int posicionParaEliminar = existenHijosDespuesDePosicion(nodoActual, posicionDelDato)
            ? posicionDelDato + 1
            : posicionDelDato;

        NodoMVias<T> hijoModificado = eliminar(nodoActual.getHijo(posicionParaEliminar), datoReemplazo);
        nodoActual.setHijo(posicionParaEliminar, hijoModificado);

        return nodoActual;
    }

    protected void eliminarDatoDePosicion(NodoMVias<T> nodo, int posicion) {
        nodo.setDato(posicion, null);
    }

    protected T buscarSucesorInOrden(NodoMVias<T> nodo, int posicion) {
        NodoMVias<T> actual = nodo.getHijo(posicion + 1);
        if (NodoMVias.esNodoVacio(actual)) {
            throw new IllegalStateException("No hay sucesor válido");
        }
        while (!actual.esHoja()) {
            actual = actual.getHijo(0);
        }
        return actual.getDato(0);
    }

    protected T buscarPredecesorInOrden(NodoMVias<T> nodo, int posicion) {
        NodoMVias<T> actual = nodo.getHijo(posicion);
        if (NodoMVias.esNodoVacio(actual)) {
            throw new IllegalStateException("No hay predecesor válido");
        }
        while (!actual.esHoja()) {
            int ultimaPos = actual.nroDeDatosNoVacios();
            actual = actual.getHijo(ultimaPos);
        }
        return actual.getDato(actual.nroDeDatosNoVacios() - 1);
    }

    protected boolean existenHijosDespuesDePosicion(NodoMVias<T> nodo, int posicion) {
        for (int i = posicion + 1; i <= nodo.nroDeDatosNoVacios(); i++) {
            if (!NodoMVias.esNodoVacio(nodo.getHijo(i))) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public T buscar(T datoABuscar) {
        if (!this.esArbolVacio()) {
            NodoMVias<T> nodoEnTurno = this.raiz;
            while (!NodoMVias.esNodoVacio(nodoEnTurno)) {
                if (nodoEnTurno.esHoja()) {
                    int posicionDeDato = buscarPosicionDeDatoEnNodo(nodoEnTurno, datoABuscar);
                    if (posicionDeDato!=POSICION_INVALIDA) {
                        return nodoEnTurno.getDato(posicionDeDato);
                    }
                    nodoEnTurno = NodoMVias.nodoVacio();
                }else{ 
                    int posicionPorDondeBajar = buscarPosicionPorDondeBajar(nodoEnTurno, datoABuscar);
                    nodoEnTurno = nodoEnTurno.getHijo(posicionPorDondeBajar);
                }
            }
        }
        return null;
    }
    
    public T buscarR(T datoABuscar) {
        if (datoABuscar==null) {
            throw new IllegalArgumentException("No se pueden Buscar Datos Nulos");
        }
        return buscar(raiz, datoABuscar);
    }
    
    private T buscar(NodoMVias<T> nodoEnTurno, T datoABuscar) {
        if (NodoMVias.esNodoVacio(nodoEnTurno)) {
            return null;
        }
        int posicionDeDato = buscarPosicionDeDatoEnNodo(nodoEnTurno, datoABuscar);
        if (posicionDeDato!=POSICION_INVALIDA) {
            T datoDelNodoEnTurno = nodoEnTurno.getDato(posicionDeDato);
            if (datoABuscar.compareTo(datoDelNodoEnTurno)==0) {
                return datoDelNodoEnTurno;
            }
        }    
        int posicionPorDondeBajar = buscarPosicionPorDondeBajar(nodoEnTurno, datoABuscar);
        return buscar(nodoEnTurno.getHijo(posicionPorDondeBajar), datoABuscar);
    }

    @Override
    public boolean contiene(T dato) {
        return buscar(dato)!=null;
    }

    @Override
    public int size() {
        return size(this.raiz);
    }
    
    private int size(NodoMVias<T> nodoEnTurno) {
        if (NodoMVias.esNodoVacio(nodoEnTurno)) {
            return 0;
        }
        int sizeArbol = 0;
        for (int i=0; i<=nodoEnTurno.nroDeDatosNoVacios(); i++) {
            sizeArbol += size(nodoEnTurno.getHijo(i));
        }
        return sizeArbol+1;
    }
        

    @Override
    public int altura() {
        int alturaArbol = 0;
        if (!this.esArbolVacio()) {
            Queue<NodoMVias<T>> colaDeNodos = new LinkedList<>();
            colaDeNodos.offer(raiz);
            while (!colaDeNodos.isEmpty()) {
                int cantNodos = colaDeNodos.size();
                for (int i=0; i<cantNodos; i++) {
                    NodoMVias<T> nodoEnTurno = colaDeNodos.poll();
                    for (int j=0; j<=nodoEnTurno.nroDeDatosNoVacios(); j++) {
                        if (!nodoEnTurno.esHijoVacio(j)) {
                            colaDeNodos.offer(nodoEnTurno.getHijo(j));
                        }    
                    }
                }
                alturaArbol++;
            }
        }
        return alturaArbol;
    }
    
    public int alturaR() {
        return altura(raiz);
    }

    private int altura(NodoMVias<T> nodoEnTurno) {
        if (NodoMVias.esNodoVacio(nodoEnTurno)) {
            return 0;
        }
        int alturaMayor = 0;
        for (int i=0; i<=nodoEnTurno.nroDeDatosNoVacios(); i++) {
            int alturaHijo = altura(nodoEnTurno.getHijo(i));
            if (alturaHijo>=alturaMayor) {
                alturaMayor = alturaHijo;
            }
        }
        return alturaMayor+1;
    }
    
    @Override
    public int nivel() {
        int nivelArbol=-1;
        if (!this.esArbolVacio()) {
            Queue<NodoMVias<T>> colaDeNodos = new LinkedList<>();
            colaDeNodos.offer(raiz);
            while (!colaDeNodos.isEmpty()) {
                int cantNodos = colaDeNodos.size();
                for (int i=0; i<cantNodos; i++) {
                    NodoMVias<T> nodoEnTurno = colaDeNodos.poll();
                    for (int j=0; j<=nodoEnTurno.nroDeDatosNoVacios(); j++) {
                        if (!nodoEnTurno.esHijoVacio(j)) {
                            colaDeNodos.offer(nodoEnTurno.getHijo(j));
                        }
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
    
    private int nivel(NodoMVias<T> nodoEnTurno) {
        if (NodoMVias.esNodoVacio(nodoEnTurno)) {
            return -1;
        }
        int nivelMayor = -1;
        for (int i=0; i<=nodoEnTurno.nroDeDatosNoVacios(); i++) {
            int nivelHijo = nivel(nodoEnTurno.getHijo(i));
            if (nivelHijo>=nivelMayor) {
                nivelMayor = nivelHijo;
            }
        }
        return nivelMayor+1;
    }
    
    @Override
    public void vaciar() {
        this.raiz = NodoMVias.nodoVacio();
    }

    @Override
    public boolean esArbolVacio() {
        return NodoMVias.esNodoVacio(raiz);
    }

    @Override
    public List<T> recorridoEnInOrden() {
        List<T> listaDelRecorrido = new LinkedList<>();
        recorridoEnInOrden(raiz, listaDelRecorrido);
        return listaDelRecorrido;
    }
    
    private void recorridoEnInOrden(NodoMVias<T> nodoEnTurno, List<T> listaDelRecorrido) {
        if (NodoMVias.esNodoVacio(nodoEnTurno)) {
            return;
        }
        
        for (int i=0; i<nodoEnTurno.nroDeDatosNoVacios(); i++) {
            recorridoEnInOrden(nodoEnTurno.getHijo(i), listaDelRecorrido);
            listaDelRecorrido.add(nodoEnTurno.getDato(i));
        }
        recorridoEnInOrden(nodoEnTurno.getHijo(nodoEnTurno.nroDeDatosNoVacios()), listaDelRecorrido);
    }

    @Override
    public List<T> recorridoEnPreOrden() {
        List<T> listaDelRecorrido = new LinkedList<>();
        recorridoEnPreOrden(raiz, listaDelRecorrido);
        return listaDelRecorrido;
    }

    private void recorridoEnPreOrden(NodoMVias<T> nodoEnTurno, List<T> listaDelRecorrido) {
        if (NodoMVias.esNodoVacio(nodoEnTurno)) {
            return;
        }
        for (int i=0; i<nodoEnTurno.nroDeDatosNoVacios(); i++) {
            listaDelRecorrido.add(nodoEnTurno.getDato(i));
            recorridoEnPreOrden(nodoEnTurno.getHijo(i), listaDelRecorrido);
        }
        recorridoEnPreOrden(nodoEnTurno.getHijo(nodoEnTurno.nroDeDatosNoVacios()), listaDelRecorrido);
    }
        
    @Override
    public List<T> recorridoEnPostOrden() {
        List<T> listaDelRecorrido = new LinkedList<>();
        recorridoEnPostOrden(raiz, listaDelRecorrido);
        return listaDelRecorrido;
    }

    private void recorridoEnPostOrden(NodoMVias<T> nodoEnTurno, List<T> listaDelRecorrido) {
        if (NodoMVias.esNodoVacio(nodoEnTurno)) {
            return;
        }
        recorridoEnPostOrden(nodoEnTurno.getHijo(0), listaDelRecorrido);
        for (int i=0; i<nodoEnTurno.nroDeDatosNoVacios(); i++) {
            recorridoEnPostOrden(nodoEnTurno.getHijo(i+1), listaDelRecorrido);
            listaDelRecorrido.add(nodoEnTurno.getDato(i));
        }
    }
    @Override
    public List<T> recorridoPorNiveles() {
        List<T> listaDelRecorrido = new LinkedList<>();
        if (!this.esArbolVacio()) {
            Queue<NodoMVias<T>> colaDeNodos = new LinkedList<>();
            colaDeNodos.offer(raiz);
            while (!colaDeNodos.isEmpty()) {
                NodoMVias<T> nodoEnTurno = colaDeNodos.poll();
                for (int i=0; i<nodoEnTurno.nroDeDatosNoVacios(); i++) {
                    listaDelRecorrido.add(nodoEnTurno.getDato(i));
                }
                for (int i=0; i<=nodoEnTurno.nroDeDatosNoVacios(); i++) {
                    if (!nodoEnTurno.esHijoVacio(i)) {
                        colaDeNodos.offer(nodoEnTurno.getHijo(i));
                    }
                }
            }
        }
        return listaDelRecorrido;
    }

    @Override
    public int cantidadDeHojas() {
        int cantHojas = 0;
        if (!this.esArbolVacio()) {
            Queue<NodoMVias<T>> colaDeNodos = new LinkedList<>();
            colaDeNodos.offer(raiz);
            while (!colaDeNodos.isEmpty()) {
                NodoMVias<T> nodoEnTurno = colaDeNodos.poll();
                if (nodoEnTurno.esHoja()) {
                    cantHojas++;
                }
                for (int i=0; i<nodoEnTurno.nroDeDatosNoVacios(); i++) {
                    if (!nodoEnTurno.esHijoVacio(i)) {
                        colaDeNodos.offer(nodoEnTurno.getHijo(i));
                    }
                }
            } 
        }
        return cantHojas;
    } 
    
    public int cantidadDeHojasR() {
       return cantidadDeHojas(raiz);
    }

    private int cantidadDeHojas(NodoMVias<T> nodoEnTurno) {
        if (NodoMVias.esNodoVacio(nodoEnTurno)) {
            return 0;
        }
        if (nodoEnTurno.esHoja()) {
            return 1;
        }
        int cantHojas = 0;
        for (int i=0; i<=nodoEnTurno.nroDeDatosNoVacios(); i++) {
            cantHojas += cantidadDeHojas(nodoEnTurno.getHijo(i));
        }
        return cantHojas;
    }
    
    @Override
    public int alturaDeUnDato(T dato) {
        if (dato==null) {
            throw new IllegalArgumentException("No se pueden Buscar la Altura de Datos Nulos");
        }
        int alturaActual = 1;
        if (!this.esArbolVacio()) {
            Queue<NodoMVias<T>> colaDeNodos = new LinkedList<>();
            colaDeNodos.offer(raiz);
            while (!colaDeNodos.isEmpty()) {
                int cantNodos= colaDeNodos.size();
                for (int i=0; i<cantNodos; i++) {
                    NodoMVias<T> nodoEnTurno = colaDeNodos.poll();
                    int posicionDeDato = buscarPosicionDeDatoEnNodo(nodoEnTurno, dato);
                    if (posicionDeDato!=POSICION_INVALIDA) {
                        return alturaActual;
                    }
                    for (int j=0; j<=nodoEnTurno.nroDeDatosNoVacios(); j++) {
                        if (!nodoEnTurno.esHijoVacio(j)) {
                            colaDeNodos.offer(nodoEnTurno.getHijo(j));
                        }
                    }
                }
                alturaActual++;
            }
        }
        return 0;
    }   
    
    public int alturaDeUnDatoR(T dato) {
        if (dato==null) {
            throw new IllegalArgumentException("No se pueden Buscar la Altura de Datos Nulos");
        }
        return alturaDeUnDato(raiz, dato, 1);
    }

    private int alturaDeUnDato(NodoMVias<T> nodoEnTurno,T dato, int nivelActual) {
        if (NodoMVias.esNodoVacio(nodoEnTurno)) {
            return 0;
        }
        int posicionDeDato = buscarPosicionDeDatoEnNodo(nodoEnTurno, dato);
        if (posicionDeDato!=POSICION_INVALIDA) {
            T datoDelNodoEnTurno = nodoEnTurno.getDato(posicionDeDato);
            if (dato.compareTo(datoDelNodoEnTurno)==0) {
                return nivelActual;
            }
        }
        int posicionPorDondeBajar = buscarPosicionPorDondeBajar(nodoEnTurno, dato);
        return alturaDeUnDato(nodoEnTurno.getHijo(posicionPorDondeBajar), dato, nivelActual+1);
    }
        
    @Override
    public int nivelDeUnDato(T dato) {
        if (dato==null) {
            throw new IllegalArgumentException("No se puede Buscar el Nivel de Datos Nulos");
        }
        int nivelActual = 0;
        if (!this.esArbolVacio()) {
            Queue<NodoMVias<T>> colaDeNodos = new LinkedList<>();
            colaDeNodos.offer(raiz);
            while (!colaDeNodos.isEmpty()) {
                int cantNodos= colaDeNodos.size();
                for (int i=0; i<cantNodos; i++) {
                    NodoMVias<T> nodoEnTurno = colaDeNodos.poll();
                    int posicionDeDato = buscarPosicionDeDatoEnNodo(nodoEnTurno, dato);
                    if (posicionDeDato!=POSICION_INVALIDA) {
                        return nivelActual;
                    }
                    for (int j=0; j<=nodoEnTurno.nroDeDatosNoVacios(); j++) {
                        if (!nodoEnTurno.esHijoVacio(j)) {
                            colaDeNodos.offer(nodoEnTurno.getHijo(j));
                        }
                    }
                }
                nivelActual++;
            }
        }
        return -1;
    }
    
    public int nivelDeUnDatoR(T dato) {
        if (dato==null) {
            throw new IllegalArgumentException("No se puede Buscar el Nivel de Datos Nulos");
        }
        return nivelDeUnDato(raiz, dato, 0);
    }

    private int nivelDeUnDato(NodoMVias<T> nodoEnTurno, T dato, int nivelActual) {
        if (NodoMVias.esNodoVacio(nodoEnTurno)) {
            return -1;
        }
        int posicionDeDato = buscarPosicionDeDatoEnNodo(nodoEnTurno, dato);
        if (posicionDeDato!=POSICION_INVALIDA) {
            T datoDelNodoEnTurno = nodoEnTurno.getDato(posicionDeDato);
            if (dato.compareTo(datoDelNodoEnTurno)==0) {
                return nivelActual;
            }
        }
        int posicionPorDondeBajar = buscarPosicionPorDondeBajar(nodoEnTurno, dato);
        return nivelDeUnDato(nodoEnTurno.getHijo(posicionPorDondeBajar), dato, nivelActual+1);
    }
    
    @Override
    public List<T> caminoADato(T dato) throws ExcepcionDatoNoExiste {
        if (dato==null) {
            throw new IllegalArgumentException("No se puede Buscar Camino a Dato de Datos Nulos");
        }
        List<T> listaDelRecorrido = new LinkedList<>();
        caminoADato(raiz, dato, listaDelRecorrido);
        return listaDelRecorrido;
    }

    public void caminoADato(NodoMVias<T> nodoEnTurno, T dato, List<T> listaDelRecorrido) throws ExcepcionDatoNoExiste {
        if (NodoMVias.esNodoVacio(nodoEnTurno)) {
            throw new ExcepcionDatoNoExiste();
        }
        int posicionDeDato = buscarPosicionDeDatoEnNodo(nodoEnTurno, dato);
        if (posicionDeDato == POSICION_INVALIDA) {
            for (int i=0; i< nodoEnTurno.nroDeDatosNoVacios(); i++) {
                T datoDelNodoEnTurno = nodoEnTurno.getDato(i);
                listaDelRecorrido.add(datoDelNodoEnTurno);
            }
        }else{
            for (int i=0; i<=posicionDeDato; i++) {
                T datoDelNodoEnTurno = nodoEnTurno.getDato(i);
                listaDelRecorrido.add(datoDelNodoEnTurno);
            }            
            return;
        }
        int posicionPorDondeBajar = buscarPosicionPorDondeBajar(nodoEnTurno, dato);
        caminoADato(nodoEnTurno.getHijo(posicionPorDondeBajar), dato, listaDelRecorrido); 
    }
    
    @Override
    public int contarNodosInternos() {
        int cantNodosInt = 0;
        if (!this.esArbolVacio()) {
            Queue<NodoMVias<T>> colaDeNodos = new LinkedList<>();
            colaDeNodos.offer(raiz);
            while (!colaDeNodos.isEmpty()) {
                NodoMVias<T> nodoEnTurno = colaDeNodos.poll();
                if (!nodoEnTurno.esHoja()) {
                    cantNodosInt++;
                }
                for (int i=0; i<=nodoEnTurno.nroDeDatosNoVacios(); i++) {
                    if (!nodoEnTurno.esHijoVacio(i)) {
                        colaDeNodos.offer(nodoEnTurno.getHijo(i));
                    }
                }
            }
        }
        return cantNodosInt;
    }
    
    public int contarNodosInternosR() {
        return contarNodosInternos(raiz);
    }

    private int contarNodosInternos(NodoMVias<T> nodoEnTurno) {
        if (NodoMVias.esNodoVacio(nodoEnTurno)) {
            return 0;
        }
        if (!nodoEnTurno.esHoja()) {
            return 1;
        }
        int cantNodosInt = 0;
        for (int i=0; i<=nodoEnTurno.nroDeDatosNoVacios(); i++) {
            cantNodosInt += contarNodosInternos(nodoEnTurno.getHijo(i));
        }
        return cantNodosInt;
    }
        
    @Override
    public int contarNodosEnNivel(int nivel) {
        int cantNodoEnNivel = 0;
        int nivelActual = 0;
        if (!this.esArbolVacio()) {
            Queue<NodoMVias<T>> colaDeNodos = new LinkedList<>();
            colaDeNodos.offer(raiz);
            while (!colaDeNodos.isEmpty()) {
                int cantNodos = colaDeNodos.size();
                for (int i=0; i<cantNodos; i++) {
                    NodoMVias<T> nodoEnTurno = colaDeNodos.poll();
                    if (nivelActual==nivel) {
                        cantNodoEnNivel++;
                    }
                    if (nivelActual!=nivel) {
                        for (int j=0; j<=nodoEnTurno.nroDeDatosNoVacios(); j++) {
                            if (!nodoEnTurno.esHijoVacio(j)) {
                                colaDeNodos.offer(nodoEnTurno.getHijo(j));
                            }
                        }
                    }    
                }
                nivelActual++;
            }
                    
        }
        return cantNodoEnNivel;
    }    
    
    public int contarNodosEnNivelR(int nivel) {
        return contarNodosEnNivel(this.raiz, nivel, 0);
    }

    private int contarNodosEnNivel(NodoMVias<T> nodoEnTurno, int nivel, int nivelActual) {
        if (NodoMVias.esNodoVacio(nodoEnTurno)) {
            return 0;
        }
        if (nivelActual==nivel) {
            return 1;
        }
        int cantNodosEnNiv = 0;
        for (int i=0; i<=nodoEnTurno.nroDeDatosNoVacios(); i++) {
            cantNodosEnNiv += contarNodosEnNivel(nodoEnTurno.getHijo(i), nivel, nivelActual+1);
        }
        return cantNodosEnNiv;
    }
    
    @Override
    public List<T> listaDeDatosEnNivel(int nivel) {
        List<T> listaDelRecorrido = new LinkedList<>();
        int nivelActual = 0;
        if (!this.esArbolVacio()) {
            Queue<NodoMVias<T>> colaDeNodos = new LinkedList<>();
            colaDeNodos.offer(raiz);
            while (!colaDeNodos.isEmpty()) {
                NodoMVias<T> nodoEnTurno = colaDeNodos.poll();
                int cantNodos = colaDeNodos.size();
                for (int i=0; i<cantNodos; i++) {
                    if (nivelActual==nivel) {
                        for (int j=0; j<nodoEnTurno.nroDeDatosNoVacios(); j++) {
                            listaDelRecorrido.add(nodoEnTurno.getDato(j));
                        }
                    }
                    if (nivelActual!=nivel) {
                        for (int j=0; j<=nodoEnTurno.nroDeDatosNoVacios(); j++) {
                            if (!nodoEnTurno.esHijoVacio(j)) {
                                colaDeNodos.offer(nodoEnTurno.getHijo(j));
                            }
                        }
                    }
                }
            }
        }
        return listaDelRecorrido;
    }
    
    public List<T> listaDeDatosEnNivelR(int nivel) {
        List<T> listaDelRecorrido = new LinkedList<>();
        listaDeDatosEnNivel(raiz, nivel, 0, listaDelRecorrido);
        return listaDelRecorrido;
    }
    
    private void listaDeDatosEnNivel(NodoMVias<T> nodoEnTurno, int nivel, int nivelActual, List<T> listaDelRecorrido) {
        if (NodoMVias.esNodoVacio(nodoEnTurno)) {
            return;
        }
        if (nivelActual==nivel) {
            for (int i=0; i<nodoEnTurno.nroDeDatosNoVacios(); i++) {
                listaDelRecorrido.add(nodoEnTurno.getDato(i));
            }
        }
        for (int i=0; i<=nodoEnTurno.nroDeDatosNoVacios(); i++) {
            listaDeDatosEnNivel(nodoEnTurno.getHijo(i), nivel, nivelActual+1, listaDelRecorrido);
        }
    }
    
    @Override
    public boolean tieneHijosCompletosEnNivel(int nivel) {
        int nivelActual = 0;
        if (!this.esArbolVacio()) {
            Queue<NodoMVias<T>> colaDeNodos = new LinkedList<>();
            colaDeNodos.offer(raiz);
            while (!colaDeNodos.isEmpty()) {
                int cantNodos = colaDeNodos.size();
                for (int i=0; i<cantNodos; i++) {
                    NodoMVias<T> nodoEnTurno = colaDeNodos.poll();
                    if (nivelActual==nivel) {
                        for (int j=0; j<=nodoEnTurno.nroDeDatosNoVacios(); j++) {
                            if (nodoEnTurno.esHijoVacio(j)) {
                                return false;
                            }
                        }
                    }
                    if (nivelActual!=nivel) {
                        for (int j=0; j<=nodoEnTurno.nroDeDatosNoVacios(); j++) {
                            if (!nodoEnTurno.esHijoVacio(j)) {
                                colaDeNodos.offer(nodoEnTurno.getHijo(j));
                            }
                        }
                    }
                }
                nivelActual++;
            }
        }
        return nivelActual>nivel;
    }
    
    public boolean tieneHijosCompletosEnNivelR(int nivel) {
        if (nivel>=0) {
            return tieneHijosCompletosEnNivel(raiz, nivel, 0);
        }
        return false;
    }

    private boolean tieneHijosCompletosEnNivel(NodoMVias<T> nodoEnTurno,int nivel, int nivelActual) {
        if (NodoMVias.esNodoVacio(nodoEnTurno)) {
            return false;
        }
        if (nivelActual==nivel) {
            for (int i=0; i<=nodoEnTurno.nroDeDatosNoVacios(); i++) {
                if (nodoEnTurno.esHijoVacio(i)) {
                    return false;
                }
            }
            return true;
        }
        for (int i=0; i<=nodoEnTurno.nroDeDatosNoVacios(); i++) {
            return tieneHijosCompletosEnNivel(nodoEnTurno.getHijo(i), nivel, nivelActual+1);
        }
        return true;
    }
        
    @Override
    public int contarHojasDespuesDelNivel(int nivel) {
        int cantHojas = 0;
        int nivelActual = 0;
        if (!this.esArbolVacio()) {
            Queue<NodoMVias<T>> colaDeNodos = new LinkedList<>();
            colaDeNodos.offer(raiz);
            while (!colaDeNodos.isEmpty()) {
                int cantNodos = colaDeNodos.size();
                for (int i=0; i<cantNodos; i++) {
                    NodoMVias<T> nodoEnTurno = colaDeNodos.poll();
                    if (nivelActual>nivel && nodoEnTurno.esHoja()) {
                        cantHojas++;
                    }
                    for (int j=0; j<=nodoEnTurno.nroDeDatosNoVacios(); j++) {
                        if (!nodoEnTurno.esHijoVacio(j)) {
                            colaDeNodos.offer(nodoEnTurno.getHijo(j));
                        }
                    }
                }
                nivelActual++;
            }
        }
        return cantHojas;
    }
    
    public int contarHojasDespuesDelNivelR(int nivel) {
        if (nivel>=0) {
            return contarHojasDespuesDelNivel(raiz, nivel, 0);
        }
        return 0;
    }
    
    private int contarHojasDespuesDelNivel(NodoMVias<T> nodoEnTurno,int nivel, int nivelActual) {
        if (NodoMVias.esNodoVacio(nodoEnTurno)) {
            return 0;
        }
        if (nivelActual>nivel && nodoEnTurno.esHoja()) {
            return 1;
        }
        int cantHojas = 0;
        for (int i=0; i<=nodoEnTurno.nroDeDatosNoVacios(); i++) {
            cantHojas +=contarHojasDespuesDelNivel(nodoEnTurno.getHijo(i), nivel, nivelActual+1);
        }
        return cantHojas;
    }

    @Override
    public int contarHijosVaciosEnNivel(int nivel) {
        int cantHijos = 0;
        int nivelActual = 0;
        if (!this.esArbolVacio()) {
            Queue<NodoMVias<T>> colaDeNodos = new LinkedList<>();
            colaDeNodos.offer(raiz);
            while (!colaDeNodos.isEmpty()) {
                int cantNodos = colaDeNodos.size();
                for (int i=0; i<cantNodos; i++) {
                    NodoMVias<T> nodoEnTurno = colaDeNodos.poll();
                    if (nivelActual==nivel) {
                        for (int j=0; j<orden; j++) {
                            if (nodoEnTurno.esHijoVacio(j)) {
                                cantHijos++;
                            }
                        }
                    }
                    if (nivelActual!=nivel) {
                        for (int j=0; j<=nodoEnTurno.nroDeDatosNoVacios(); j++) {
                            if (!nodoEnTurno.esHijoVacio(j)) {
                                colaDeNodos.offer(nodoEnTurno.getHijo(j));
                            }
                        }       
                    }    
                }
                nivelActual++;
            } 
        }
        
        return cantHijos;
    }
    
    public int contarHijosVaciosEnNivelR(int nivel) {
        if (nivel>=0) {
            return contarHijosVaciosEnNivel(raiz, nivel, 0);
        }
        return 0;
    }
    
    private int contarHijosVaciosEnNivel(NodoMVias<T> nodoEnTurno,int nivel, int nivelActual) {
        if (NodoMVias.esNodoVacio(nodoEnTurno)) {
            return 0;
        }
        int cantHijos = 0;
        if (nivelActual==nivel) {
            for (int i=0; i<orden; i++) {
                if (nodoEnTurno.esHijoVacio(i)) {
                    cantHijos++;
                }
            }  
            return cantHijos;
        }
        int cantHijosVaciosEnNivel = 0;
        for (int i=0; i<=nodoEnTurno.nroDeDatosNoVacios(); i++) {
            cantHijosVaciosEnNivel += contarHijosVaciosEnNivel(nodoEnTurno.getHijo(i), nivel, nivelActual+1);
        }
        return cantHijosVaciosEnNivel;
    }
   
    @Override
    public int cantidadHojasYNodosConAlMenosUnHijo() {
        int contador = 0;
        if (!this.esArbolVacio()) {
            Queue<NodoMVias<T>> colaDeNodos = new LinkedList<>();
            colaDeNodos.offer(raiz);
            while (!colaDeNodos.isEmpty()) {
                NodoMVias<T> nodoEnTurno = colaDeNodos.poll();

                if (nodoEnTurno.esHoja()) {
                    contador++;
                } else {
                    boolean tieneAlMenosUnHijo = false;
                    for (int i = 0; i <= nodoEnTurno.nroDeDatosNoVacios(); i++) {
                        if (!nodoEnTurno.esHijoVacio(i)) {
                            colaDeNodos.offer(nodoEnTurno.getHijo(i));
                            tieneAlMenosUnHijo = true;
                        }
                    }
                    if (tieneAlMenosUnHijo) {
                        contador++;
                    }
                }
            }
        }
        return contador;
    }

    
    public int cantidadHojasYNodosConAlMenosUnHijoR() {
    return cantidadHojasYNodosConAlMenosUnHijo(raiz);
}

    private int cantidadHojasYNodosConAlMenosUnHijo(NodoMVias<T> nodoEnTurno) {
        if (NodoMVias.esNodoVacio(nodoEnTurno)) {
            return 0;
        }
        if (nodoEnTurno.esHoja()) {
            return 1;
        }
        int contador = 0;
        boolean tieneAlMenosUnHijo = false;
        for (int i = 0; i <= nodoEnTurno.nroDeDatosNoVacios(); i++) {
            if (!nodoEnTurno.esHijoVacio(i)) {
                contador += cantidadHojasYNodosConAlMenosUnHijo(nodoEnTurno.getHijo(i));
                tieneAlMenosUnHijo = true;
            }
        }
        if (tieneAlMenosUnHijo) {
            contador++;
        }
        return contador;
    }


    @Override
    public String toStringVertical() {
        if (NodoMVias.esNodoVacio(raiz)) {
            return "(raíz) ||\n";
        }
        return toStringVertical("", "(raíz)", raiz, true);
    }

    private String toStringVertical(String prefix, String branchLabel, NodoMVias<T> nodoActual, boolean esUltimo) {
        if (NodoMVias.esNodoVacio(nodoActual)) {
            return prefix + branchLabel + " ||\n";
        }
        StringBuilder sb = new StringBuilder();
        // Mostrar datos del nodo
        sb.append(prefix)
          .append(branchLabel)
          .append(" [");

        for (int i = 0; i < nodoActual.nroDeDatosNoVacios(); i++) {
            sb.append(nodoActual.getDato(i));
            if (i < nodoActual.nroDeDatosNoVacios() - 1) {
                sb.append(", ");
            }
        }
        sb.append("]\n");
        // Prefijo para los hijos
        String nuevoPrefijo = prefix + (esUltimo ? "   " : "|  ");
        // Mostrar hijos
        int cantidadDeHijos = nodoActual.nroDeDatosNoVacios() + 1;
        for (int i = 0; i < cantidadDeHijos; i++) {
            boolean hijoEsUltimo = (i == cantidadDeHijos - 1);
            String etiqueta = hijoEsUltimo ? "\\--(H" + i + ")" : "|--(H" + i + ")";
            NodoMVias<T> hijo = nodoActual.getHijo(i);

            if (NodoMVias.esNodoVacio(hijo)) {
                sb.append(nuevoPrefijo).append(etiqueta).append(" ||\n");
            } else {
                sb.append(toStringVertical(nuevoPrefijo, etiqueta, hijo, hijoEsUltimo));
            }
        }
        return sb.toString();
    } 
}
