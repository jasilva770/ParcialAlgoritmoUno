/**
 * Pila genérica con capacidad fija, implementada sobre arreglo.
 * Disciplina LIFO: el último en entrar es el primero en salir.
 * Complejidad O(1) para todas las operaciones.
 */
public class Pila<T> {
 
    private final Object[] elementos;
    private int tope;
    private final int capacidad;
 
    public Pila(int capacidad) {
        if (capacidad <= 0) {
            throw new IllegalArgumentException("Capacidad debe ser positiva.");
        }
        this.capacidad = capacidad;
        this.elementos = new Object[capacidad];
        this.tope = -1;
    }
 
    public void push(T elemento) {
        if (estaLlena()) {
            throw new IllegalStateException("Pila llena: no se puede apilar.");
        }
        elementos[++tope] = elemento;
    }
 
    @SuppressWarnings("unchecked")
    public T pop() {
        if (isEmpty()) {
            throw new PilaVaciaException("No se puede hacer pop sobre pila vacía.");
        }
        T elemento = (T) elementos[tope];
        elementos[tope] = null;   // libera referencia para el GC
        tope--;
        return elemento;
    }
 
    @SuppressWarnings("unchecked")
    public T peek() {
        if (isEmpty()) {
            throw new PilaVaciaException("No se puede consultar tope: pila vacía.");
        }
        return (T) elementos[tope];
    }
 
    public boolean isEmpty()    { return tope == -1; }
    public boolean estaLlena()  { return tope + 1 == capacidad; }
    public int size()           { return tope + 1; }
    public int getCapacidad()   { return capacidad; }
 
    /**
     * Recorre la pila desde el tope hasta la base sin modificarla.
     * Devuelve copia del estado actual.
     */
    @SuppressWarnings("unchecked")
    public Object[] aArregloDesdeTope() {
        Object[] copia = new Object[size()];
        for (int i = 0; i < size(); i++) {
            copia[i] = elementos[tope - i];
        }
        return copia;
    }
}
