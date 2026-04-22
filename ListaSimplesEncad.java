public class ListaSimplesEncad {

    Node start; //atributo

    void inserirFinal(int value){
        Node a = start;
        if(start == null) {
            start = new Node(value);
            return;
        }
        while (a.next != null) {
            a = a.next;
        } // isso faz andar de nó em nó
        a.next = new Node(value);
    }
    void removerFinal(){
        Node a = start;
        if(start == null) {
            System.err.println("A lista está vazia");
            return;
        }
        if(a.next == null) {
            start = null;
            return;
        }

        while(a.next.next != null){
            a = a.next;
        }
        a.next = null;
    }
    void limparLista(){
        if(start == null) System.err.println("A lista está vazia");
        start = null;
    }
    void inserirInicio(int value){
        Node b = new Node(value);
        Node aux = start; // para guardar o valor antigo
        start = b; // inicio agora recebe o novo nó
        b.next = aux; // o antigo inicio agora vai ser o próximo do atual
        System.out.println("["+value+"]");

    }
    void RemoverInicio(){
        if(start == null){
            System.err.println("A lista está vazia");
            return;
        }
        start = start.next;

    }
    void printList(){
        Node a = start;
        while(a != null){
            System.out.println(a.value);
            a = a.next;

        }
    }

    public static void main(String[] args) {
        ListaSimplesEncad lista = new ListaSimplesEncad();
        lista.inserirInicio(1);
        lista.inserirInicio(2);
        lista.printList();
    }


}
