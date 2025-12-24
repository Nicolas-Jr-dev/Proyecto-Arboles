/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package adt;

import java.util.List;
import excepciones.ExcepcionDatoNoExiste;
import excepciones.ExcepcionDatoYaExiste;
/**
 *
 * @author Nicolas Jr
 */
public interface IArbolBusqueda <T extends Comparable<T>> {
    void insertar(T datoAInsertar) throws ExcepcionDatoYaExiste;
    void eliminar(T datoAEliminar) throws ExcepcionDatoNoExiste;
    T buscar(T datoABuscar);
    boolean contiene(T dato);
    int size();
    int altura();
    int nivel();
    void vaciar();
    boolean esArbolVacio();
    List<T> recorridoEnInOrden();
    List<T> recorridoEnPreOrden();
    List<T> recorridoEnPostOrden();
    List<T> recorridoPorNiveles();
    int cantidadDeHojas();
    int alturaDeUnDato(T dato);
    int nivelDeUnDato(T dato);
    List<T> caminoADato(T dato) throws ExcepcionDatoNoExiste;
    int contarNodosInternos();
    int contarNodosEnNivel(int nivel);
    List<T> listaDeDatosEnNivel(int nivel);
    boolean tieneHijosCompletosEnNivel(int nivel);
    int contarHojasDespuesDelNivel(int nivel);
    int contarHijosVaciosEnNivel(int nivel);
    int cantidadHojasYNodosConAlMenosUnHijo();
    String toStringVertical();
}