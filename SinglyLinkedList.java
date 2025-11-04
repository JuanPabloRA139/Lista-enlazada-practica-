public class SinglyLinkedList {
    private Node head;


    public void add(int data){
        Node newNode = new Node(data);
        if(head==null){
            //Verificando si la lista esta vacia entonces el nuevo nodo es el head
            head = newNode;
            return;
        }
        //En caso de que la lista este vacia
        //Vamos a recorrer todos los nodos hasta encontrar el que tenga referencia(next) en null

        Node current = head; //Comenzamos desde el primero
        while (current.next != null) {
            current = current.next;
        }
        //Se agrega el nuevo nodo en la referencia del último nodo
        current.next = newNode;
    }
    public boolean contiene(int data){
        Node current = head;
        while(current.next != null){
            if(current.data == data){
                return true;
            }
            current = current.next;
        }
        return false;
    }
    public void remove(int data){
        if(head == null) return;

        if(head.data == data){
            head = head.next;
        }
        Node current = head;
        while(current != null && current.next.data != data){
            current = current.next;
            return;
        }
        current.next = current.next.next;
    }
    public void mostrarInfo(){
        Node current = head;
        while(current != null){
            System.out.println(current.data);
            current = current.next;
        }
        System.out.println("Null");
    }
public void parImpar() {
        SinglyLinkedList pares = new SinglyLinkedList();
        SinglyLinkedList impares = new SinglyLinkedList();

        Node current = head;
        while (current != null) {
            if (current.data % 2 == 0) {
                pares.add(current.data);
            } else {
                impares.add(current.data);
            }
            current = current.next;
        }

        System.out.println("Lista original:");
        mostrarInfo();

        System.out.println("Lista de pares:");
        pares.mostrarInfo();

        System.out.println("Lista de impares:");
        impares.mostrarInfo();
    }
}