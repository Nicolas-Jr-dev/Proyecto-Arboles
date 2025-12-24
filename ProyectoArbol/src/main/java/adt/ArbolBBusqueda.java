/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package adt;

import excepciones.ExcepcionDatoNoExiste;
import excepciones.ExcepcionDatoYaExiste;
import excepciones.ExcepcionOrdenInvalido;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Stack;

/**
 *
 * @author Nicolas Jr
 */
public class ArbolBBusqueda <T extends Comparable<T>> extends ArbolMViasBusqueda<T>{
    public ArbolBBusqueda() {
        super();
    }
    
    private int getNroMaximoDeDatos() {
        return super.orden-1;
    }
    
    private int getNroMinimoDeDatos() {
        return getNroMaximoDeDatos()/2;
    }
    
    private int getNroMinimoDeHijos() {
        return getNroMinimoDeDatos() + 1;
    }
    
    @Override
    public void insertar(T datoAInsertar) throws ExcepcionDatoYaExiste {
        if (datoAInsertar==null) {
            throw new IllegalArgumentException("No se puden Insertar Datos Nulos");
        }
        if (this.esArbolVacio()) {
            this.raiz=new NodoMVias<>(super.orden, datoAInsertar);
            return;
        }
        NodoMVias<T> nodoEnTurno = super.raiz;
        Stack<NodoMVias<T>> pilaDeAncestros = new Stack<>();
        do {
            int posicionDeDato = buscarPosicionDeDatoEnNodo(nodoEnTurno, datoAInsertar);
            if (posicionDeDato!=POSICION_INVALIDA) {
                throw new ExcepcionDatoYaExiste();
            }
            if (nodoEnTurno.esHoja()) {
                if (!nodoEnTurno.estanDatosLlenos()) {
                    super.insertarDatoOrdenadoEnNodo(nodoEnTurno, datoAInsertar);
                }else{
                    this.dividirYEmpujar(nodoEnTurno, pilaDeAncestros, datoAInsertar, NodoMVias.nodoVacio());
                }
                nodoEnTurno = NodoMVias.nodoVacio();
            }else{
                int posicionPorDondeBajar = super.buscarPosicionPorDondeBajar(nodoEnTurno, datoAInsertar);
                pilaDeAncestros.push(nodoEnTurno);
                nodoEnTurno = nodoEnTurno.getHijo(posicionPorDondeBajar);
            }
        }while (!NodoMVias.esNodoVacio(nodoEnTurno));
    }
    //Corregir Metodos extras
    private void dividirYEmpujar(NodoMVias<T> nodoLleno, Stack<NodoMVias<T>> pilaDeAncestros,
                                  T datoAInsertar, NodoMVias<T> hijoCorrespondiente) {
        // Paso 1: Copiar todos los datos y referencias del nodo lleno a listas auxiliares
        List<T> datosTemporales = new LinkedList<>();
        List<NodoMVias<T>> hijosTemporales = new LinkedList<>();

        for (int i = 0; i < nodoLleno.nroDeDatosNoVacios(); i++) {
            datosTemporales.add(nodoLleno.getDato(i));
        }
        datosTemporales.add(datoAInsertar);
        Collections.sort(datosTemporales);

        for (int i = 0; i <= nodoLleno.nroDeDatosNoVacios(); i++) {
            hijosTemporales.add(nodoLleno.getHijo(i));
        }
        hijosTemporales.add(hijoCorrespondiente); // hijo que venía con el dato nuevo

        // Paso 2: Calcular la posición media
        int posMedio = datosTemporales.size() / 2;
        T datoMedio = datosTemporales.get(posMedio);

        // Paso 3: Crear dos nuevos nodos (izquierdo y derecho)
        NodoMVias<T> nuevoNodoIzquierdo = new NodoMVias<>(orden);
        NodoMVias<T> nuevoNodoDerecho = new NodoMVias<>(orden);

        for (int i = 0; i < posMedio; i++) {
            nuevoNodoIzquierdo.setDato(i, datosTemporales.get(i));
            nuevoNodoIzquierdo.setHijo(i, hijosTemporales.get(i));
        }
        nuevoNodoIzquierdo.setHijo(posMedio, hijosTemporales.get(posMedio));

        for (int i = posMedio + 1, j = 0; i < datosTemporales.size(); i++, j++) {
            nuevoNodoDerecho.setDato(j, datosTemporales.get(i));
            nuevoNodoDerecho.setHijo(j, hijosTemporales.get(i));
        }
        nuevoNodoDerecho.setHijo(datosTemporales.size() - posMedio, hijosTemporales.get(hijosTemporales.size() - 1));

        // Paso 4: Si la pila está vacía, estamos en la raíz → crear nueva raíz
        if (pilaDeAncestros.isEmpty()) {
            NodoMVias<T> nuevaRaiz = new NodoMVias<>(orden);
            nuevaRaiz.setDato(0, datoMedio);
            nuevaRaiz.setHijo(0, nuevoNodoIzquierdo);
            nuevaRaiz.setHijo(1, nuevoNodoDerecho);
            this.raiz = nuevaRaiz;
        } else {
            // Paso 5: Empujar el dato medio al padre
            NodoMVias<T> nodoPadre = pilaDeAncestros.pop();
            if (!nodoPadre.estanDatosLlenos()) {
                insertarDatoYReorganizar(nodoPadre, datoMedio, nuevoNodoIzquierdo, nuevoNodoDerecho);
            } else {
                dividirYEmpujar(nodoPadre, pilaDeAncestros, datoMedio, nuevoNodoDerecho);
                // El nuevo hijo izquierdo se mantiene en la pila implícitamente
            }
        }
    }
    
    private void insertarDatoYReorganizar(NodoMVias<T> nodo, T dato, NodoMVias<T> hijoIzquierdo, NodoMVias<T> hijoDerecho) {
        List<T> datos = new LinkedList<>();
        List<NodoMVias<T>> hijos = new LinkedList<>();

        for (int i = 0; i < nodo.nroDeDatosNoVacios(); i++) {
            datos.add(nodo.getDato(i));
        }
        datos.add(dato);
        Collections.sort(datos);

        for (int i = 0; i <= nodo.nroDeDatosNoVacios(); i++) {
            hijos.add(nodo.getHijo(i));
        }

        int pos = datos.indexOf(dato);
        hijos.set(pos, hijoIzquierdo);
        hijos.add(pos + 1, hijoDerecho);

        // Limpiar y reinsertar
        for (int i = 0; i < orden - 1; i++) {
            nodo.setDato(i, i < datos.size() ? datos.get(i) : null);
        }
        for (int i = 0; i < orden; i++) {
            nodo.setHijo(i, i < hijos.size() ? hijos.get(i) : NodoMVias.nodoVacio());
        }
    }
    
    @Override
    public void eliminar(T datoAEliminar) throws ExcepcionDatoNoExiste {
        if (datoAEliminar==null) {
            throw new IllegalArgumentException("No se puden Eliminar Datos Nulos");
        }
        Stack<NodoMVias<T>> pilaDeAncestros = new Stack<>();        
        NodoMVias<T> nodoEnTurno = super.raiz;
        NodoMVias<T> nodoDelDatoAEliminar = NodoMVias.nodoVacio();
        int posicionDelDatoAEliminar = POSICION_INVALIDA;
        while (!NodoMVias.esNodoVacio(nodoEnTurno)) {
            int posicionDeDatoAEliminar = buscarPosicionDeDatoEnNodo(nodoEnTurno, datoAEliminar);
            if (posicionDeDatoAEliminar==POSICION_INVALIDA) {
                int posicionPorDondeBajar = super.buscarPosicionPorDondeBajar(nodoEnTurno, datoAEliminar);
                pilaDeAncestros.push(nodoEnTurno);
                nodoEnTurno = nodoEnTurno.getHijo(posicionPorDondeBajar);
            }else{
                nodoDelDatoAEliminar = nodoEnTurno;
                nodoEnTurno = NodoMVias.nodoVacio();
            }
        }
        if (!NodoMVias.esNodoVacio(nodoDelDatoAEliminar)) {
            throw new ExcepcionDatoNoExiste();
        }
        
        if (nodoDelDatoAEliminar.esHoja()) {
            super.eliminarDatoDePosicion(nodoDelDatoAEliminar, posicionDelDatoAEliminar);
            if (nodoDelDatoAEliminar.nroDeDatosNoVacios()<this.getNroMinimoDeDatos()) {
                prestarOFusionar(nodoEnTurno, pilaDeAncestros);
            }
        }
    }
    //Corregir Metodos Extras
    private void prestarOFusionar(NodoMVias<T> nodoActual, Stack<NodoMVias<T>> pilaDeAncestros) {
        if (pilaDeAncestros.isEmpty()) {
            // Si es la raíz y quedó vacía
            if (nodoActual.nroDeDatosNoVacios() == 0) {
                this.raiz = NodoMVias.nodoVacio();
            }
            return;
        }

        NodoMVias<T> padre = pilaDeAncestros.pop();
        int posicionDelHijo = buscarPosicionPorDondeBajar(padre, nodoActual.getDato(0));

        NodoMVias<T> hermanoIzquierdo = (posicionDelHijo > 0) ? padre.getHijo(posicionDelHijo - 1) : NodoMVias.nodoVacio();
        NodoMVias<T> hermanoDerecho = (posicionDelHijo < orden - 1) ? padre.getHijo(posicionDelHijo + 1) : NodoMVias.nodoVacio();

        // Intentar prestar desde el hermano izquierdo
        if (!NodoMVias.esNodoVacio(hermanoIzquierdo) && hermanoIzquierdo.nroDeDatosNoVacios() > getNroMinimoDeDatos()) {
            T datoPadre = padre.getDato(posicionDelHijo - 1);
            T datoPrestado = hermanoIzquierdo.getDato(hermanoIzquierdo.nroDeDatosNoVacios() - 1);

            super.insertarDatoOrdenadoEnNodo(nodoActual, datoPadre);
            padre.setDato(posicionDelHijo - 1, datoPrestado);
            super.eliminarDatoDePosicion(hermanoIzquierdo, hermanoIzquierdo.nroDeDatosNoVacios() - 1);
            return;
        }

        // Intentar prestar desde el hermano derecho
        if (!NodoMVias.esNodoVacio(hermanoDerecho) && hermanoDerecho.nroDeDatosNoVacios() > getNroMinimoDeDatos()) {
            T datoPadre = padre.getDato(posicionDelHijo);
            T datoPrestado = hermanoDerecho.getDato(0);

            super.insertarDatoOrdenadoEnNodo(nodoActual, datoPadre);
            padre.setDato(posicionDelHijo, datoPrestado);
            super.eliminarDatoDePosicion(hermanoDerecho, 0);
            return;
        }

        // Si no se puede prestar, fusionar con hermano izquierdo
        if (!NodoMVias.esNodoVacio(hermanoIzquierdo)) {
            T datoPadre = padre.getDato(posicionDelHijo - 1);
            super.insertarDatoOrdenadoEnNodo(hermanoIzquierdo, datoPadre);
            for (int i = 0; i < nodoActual.nroDeDatosNoVacios(); i++) {
                super.insertarDatoOrdenadoEnNodo(hermanoIzquierdo, nodoActual.getDato(i));
            }
            padre.setHijo(posicionDelHijo, NodoMVias.nodoVacio());
            super.eliminarDatoDePosicion(padre, posicionDelHijo - 1);
        }
        // O fusionar con hermano derecho
        else if (!NodoMVias.esNodoVacio(hermanoDerecho)) {
            T datoPadre = padre.getDato(posicionDelHijo);
            super.insertarDatoOrdenadoEnNodo(nodoActual, datoPadre);
            for (int i = 0; i < hermanoDerecho.nroDeDatosNoVacios(); i++) {
                super.insertarDatoOrdenadoEnNodo(nodoActual, hermanoDerecho.getDato(i));
            }
            padre.setHijo(posicionDelHijo + 1, NodoMVias.nodoVacio());
            super.eliminarDatoDePosicion(padre, posicionDelHijo);
        }

        // Si el padre quedó con menos datos, aplicar recursivamente
        if (padre.nroDeDatosNoVacios() < getNroMinimoDeDatos()) {
            prestarOFusionar(padre, pilaDeAncestros);
        }
    }
}
