public class ListaEnlazada { 
    private class Nodo {  //Creación de nodo (doblemente enlazado)
        Youtubers youtuber;
        Nodo anterior;
        Nodo siguiente;

        public Nodo(Youtubers youtuber) {
            this.youtuber = youtuber;
            this.anterior = null;
            this.siguiente = null;
        }
    }

    private Nodo cabeza;

    public ListaEnlazada() {
        cabeza = null;
    }

    //Crea un nuevo nodo apartir del canal creado
     public void agregarCanal(String nombre, long suscriptores, int videos, long vistas, String descripcion) {
        Youtubers nuevoCanal = new Youtubers(nombre, suscriptores, videos, vistas, descripcion);
        Nodo nuevo = new Nodo(nuevoCanal);

        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Nodo temp = cabeza;
            Nodo anterior = null;

            // Buscar dónde insertar (mayor a menor suscriptores)
            while (temp != null && temp.youtuber.suscriptores > suscriptores) {
                anterior = temp;
                temp = temp.siguiente;
            }

            if (anterior == null) {
                nuevo.siguiente = cabeza;
                cabeza.anterior = nuevo;
                cabeza = nuevo;
            } else {
                nuevo.siguiente = temp;
                nuevo.anterior = anterior;
                anterior.siguiente = nuevo;
                if (temp != null) temp.anterior = nuevo;
            }
        }
        System.out.println("Se ha agregado un nuevo Canal");
    }

    public void imprimirCanal() {
        if (cabeza == null) {
        System.out.println("No hay canales en la lista.");
        return;
        }

        Nodo temp = cabeza;
        int indice = 1;
        System.out.println("\nLISTA DE YOUTUBERS SUSCRITOS");
        while (temp != null) {
        System.out.println(indice + ")" + temp.youtuber.nombre);
        temp = temp.siguiente;
        indice++;
        }
    }


    public void consultar(int num) {  
        Nodo temp = cabeza;
        int indice = 1;
        
        while (temp != null) {
            if (indice == num) {
            System.out.println("Canal Encontrado :)");
            System.out.println(temp.youtuber.toString());
            return;
        }
            temp = temp.siguiente;
            indice++;
        }
        System.out.println("No se encontró ningún canal con ese número");
    }


    public void eliminar(int numero) {
        Nodo temp = cabeza;
        int indice = 1;

        while (temp != null) {
            if (indice == numero) {
                String nombre = temp.youtuber.nombre;
                if (temp == cabeza) {
                cabeza = temp.siguiente;
                    if (cabeza != null) cabeza.anterior = null;
                }else {
                temp.anterior.siguiente = temp.siguiente;
                if (temp.siguiente != null) temp.siguiente.anterior = temp.anterior;
                }
                System.out.println("Canal '" + nombre + "' ha sido eliminado de tu lista");
                return;
            }
            temp = temp.siguiente;
            indice++;
        }

        System.out.println("No se encontró ningún canal con ese número");
    }       

}
