/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ui;

import adt.ArbolAVLBusqueda;
import adt.ArbolBinarioBusqueda;
import adt.ArbolMViasBusqueda;
import adt.IArbolBusqueda;
import excepciones.ExcepcionDatoNoExiste;
import excepciones.ExcepcionDatoYaExiste;
import excepciones.ExcepcionOrdenInvalido;

/**
 *
 * @author Nicolas Jr
 */

public class TestArboles {
    enum TipoArbol { ABB, AVL, MVIAS }
    private static IArbolBusqueda<Integer> crearArbol(TipoArbol tipo) throws ExcepcionOrdenInvalido {
        switch (tipo) {
            case ABB:
                return new ArbolBinarioBusqueda<>();
            case AVL:  
                return new ArbolAVLBusqueda<>();
            case MVIAS:  
                return new ArbolMViasBusqueda<>(4);
            default:
                throw new IllegalArgumentException("Tipo de árbol no soportado");
        }
    }
    
    public static void main(String[] args) throws ExcepcionDatoYaExiste, ExcepcionDatoNoExiste, ExcepcionOrdenInvalido{         
        IArbolBusqueda<Integer> arbolBusqueda = crearArbol(TipoArbol.ABB);
        //ABB
        arbolBusqueda.insertar(60);
        arbolBusqueda.insertar(50);
        arbolBusqueda.insertar(30);
        arbolBusqueda.insertar(56);
        arbolBusqueda.insertar(20);
        arbolBusqueda.insertar(25);
        arbolBusqueda.insertar(22);
        arbolBusqueda.insertar(27);
        arbolBusqueda.insertar(80);
        arbolBusqueda.insertar(70);
        arbolBusqueda.insertar(65);
        arbolBusqueda.insertar(74);
        arbolBusqueda.insertar(72);
        arbolBusqueda.insertar(90);
        arbolBusqueda.insertar(35);
        arbolBusqueda.insertar(100);
        arbolBusqueda.insertar(63);
          

//        M vias
//        arbolBusqueda.insertar(80);
//        arbolBusqueda.insertar(120);
//        arbolBusqueda.insertar(200);
//        arbolBusqueda.insertar(50);
//        arbolBusqueda.insertar(70);
//        arbolBusqueda.insertar(75);
//        arbolBusqueda.insertar(72);
//        arbolBusqueda.insertar(98);
//        arbolBusqueda.insertar(110);
//        arbolBusqueda.insertar(130);
//        arbolBusqueda.insertar(140);
//        arbolBusqueda.insertar(150);
//        arbolBusqueda.insertar(134);
//        arbolBusqueda.insertar(400);
//        arbolBusqueda.insertar(500);
//        arbolBusqueda.insertar(560);
//        arbolBusqueda.insertar(160);
//        arbolBusqueda.insertar(170);
//        arbolBusqueda.insertar(190);
//        arbolBusqueda.insertar(158);

        System.out.println(arbolBusqueda.toStringVertical());

        System.out.println("¿El dato 65 esta en el arbol? => " + 
                arbolBusqueda.contiene(80));
        System.out.println("¿El dato 71 esta en el arbol? => " + 
                arbolBusqueda.contiene(71));
        System.out.println("Recorrido por niveles: " + 
                arbolBusqueda.recorridoPorNiveles());
        System.out.println("Recorrido en preOrden: " + 
                arbolBusqueda.recorridoEnPreOrden());       
        System.out.println("Recorrido en InOrden: " + 
                arbolBusqueda.recorridoEnInOrden());
        System.out.println("Recorrido en PostOrden: " +
                arbolBusqueda.recorridoEnPostOrden());
        System.out.println("Size: " +
                arbolBusqueda.size());
        System.out.println("Altura: " +
                arbolBusqueda.altura());
        System.out.println("Nivel: " +
                arbolBusqueda.nivel());
        System.out.println("Cantidad de Hojas: " + 
                arbolBusqueda.cantidadDeHojas());
        System.out.println("Altura de Dato: " + 
                arbolBusqueda.alturaDeUnDato(110));        
        System.out.println("Nivel de Dato: " +
                arbolBusqueda.nivelDeUnDato(72));
        System.out.println("Camino a Dato: " + 
                arbolBusqueda.caminoADato(72));
        System.out.println("Contar Nodos Internos: " + 
                arbolBusqueda.contarNodosInternos());
        System.out.println("Cantidad Nodos En Nivel: " + 
                arbolBusqueda.contarNodosEnNivel(2));
        System.out.println("datos de Nodos En Nivel: " + 
                arbolBusqueda.listaDeDatosEnNivel(2));
        System.out.println("Tiene Hijos Completos hasta el Nivel: " + 
                arbolBusqueda.tieneHijosCompletosEnNivel(1));
        System.out.println("Cantidad de Hojas despues del Nivel: " + 
                arbolBusqueda.contarHojasDespuesDelNivel(1));
        System.out.println("Cantidad de Hijos vacios en Nivel: " + 
                arbolBusqueda.contarHijosVaciosEnNivel(2));
        System.out.println("Cantidad Hojas y Nodos con al Menos un Hijo No Vacio: " +
                arbolBusqueda.cantidadHojasYNodosConAlMenosUnHijo());
        
        IArbolBusqueda<Integer> ArbolBinarioR = new ArbolBinarioBusqueda<>();
        
        ArbolBinarioR = new ArbolBinarioBusqueda<>(arbolBusqueda.recorridoEnInOrden(), 
                arbolBusqueda.recorridoEnPreOrden(), 0);
        System.out.println(ArbolBinarioR.toStringVertical());
        
        ArbolBinarioR = new ArbolBinarioBusqueda<>(arbolBusqueda.recorridoEnInOrden(), 
                arbolBusqueda.recorridoEnPostOrden(), 1);
        System.out.println(ArbolBinarioR.toStringVertical());
    }
}
