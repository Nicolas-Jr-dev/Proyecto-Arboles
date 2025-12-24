/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Exception.java to edit this template
 */
package excepciones;

/**
 *
 * @author Nicolas Jr
 */
public class ExcepcionOrdenInvalido extends Exception{

    /**
     * Creates a new instance of <code>ExcepcionDatoNoExiste</code> without
     * detail message.
     */
    public ExcepcionOrdenInvalido() {
        this("Orden de Árbol M-Vías Inválido");
    }

    /**
     * Constructs an instance of <code>ExcepcionDatoNoExiste</code> with the
     * specified detail message.
     *
     * @param msg the detail message.
     */
    public ExcepcionOrdenInvalido(String msg) {
        super(msg);
    }
}
