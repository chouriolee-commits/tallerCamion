public class Pila<T> {

    private T[] elementos;
    private int tope;
    private int capacidad;

    public Pila(int capacidad) {
        this.capacidad = capacidad;
        this.elementos = (T[]) new Object[capacidad];
        this.tope = -1;
    }

    public void push(T elemento) throws Exception {
        if (estaLlena()) {
            throw new Exception("Pila llena");
        }
        tope++;
        elementos[tope] = elemento;
    }

    public T pop() throws Exception {
        if (isEmpty()) {
            throw new Exception("Pila vacia");
        }
        T elemento = elementos[tope];
        elementos[tope] = null;
        tope--;
        return elemento;
    }

    public T peek() throws Exception {
        if (isEmpty()) {
            throw new Exception("Pila vacia");
        }
        return elementos[tope];
    }

    public boolean isEmpty() {
        return tope == -1;
    }

    public int size() {
        return tope + 1;
    }

    public boolean estaLlena() {
        return tope == capacidad - 1;
    }

    public T getElemento(int indice) {
        return elementos[indice];
    }
}
