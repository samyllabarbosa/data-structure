public class ListaEstatica {
    int cap;
    int qntElem;
    int vetor[];

    public ListaEstatica(int cap){
        this.vetor = new int[cap];
        this.cap = cap;
        this.qntElem = 0;
    }

    public void inserirFim(int elem){
        if(estaCheio()){
            System.err.println("Array lotado");
            return;
        }
        vetor[qntElem] = elem;
        qntElem++;
    }
    public int removerFim(){ //retornar o elemento removido
        if(estaVazia()){
            System.err.println("Array limpo");
            return -1;
        }
        int elementoRemovido = vetor[qntElem - 1];
        qntElem--;
        return elementoRemovido;
    }
    public void zeraLista(){
        qntElem = 0;
    }
    public void inserirInicio(int elem){
        if(estaCheio()) System.err.println("A lista tá cheiaa!!");
        for (int i = qntElem; i > 0; i--) {
            vetor[i] = vetor[i - 1];
        }
        vetor[0] = elem;
        qntElem++;
    }
    void removerInicio(){
        if(estaVazia()){
            System.err.println("Lista vazia");
            return;
        }
        for (int i = 0; i < qntElem - 1; i++) {
            vetor[i] = vetor[i + 1];
        }
        qntElem--;
    }

    boolean estaCheio(){
        if(this.qntElem == this.cap){
            return true;
        }
        return false;
    }
    boolean estaVazia(){
        if(this.qntElem == 0){
            return true;
        }
        return false;
    }

    public void removerPos(int pos){
        if(estaVazia()){
            System.err.println("A lista está vaziaaa!!!");
            return;
        }
        if( pos < 0 || pos > (qntElem - 1)) {
            System.err.println("Não foi possível remover elemento");
        }
        for (int i = pos; i < (qntElem - 1); i++) {
            vetor[i] = vetor[i + 1];
        }
        qntElem--;
    }
    public void inserirPos(int pos, int valor){
        // 0 até qntElem + 1
        // para na posição q eu qro inserir
        if(estaCheio()) System.err.println("Lista está cheia");
        if(pos < 0 || pos > qntElem) System.err.println("Posição inválida");

        for (int i = qntElem; i > pos ; i--) {
            vetor[i] = vetor[i - 1];
        }
        vetor[pos] = valor;
        qntElem++;

    }
    void imprimir(){
        for (int i = 0; i < qntElem; i++) {
            System.out.println("["+ vetor[i]+"]");
        }
    }
    //inserir inicio okk
    //inserir fim ok
    //inserir posicao ok
    //remover inicio ok
    // remover fim okk
    //remover posicao ok
    //imprimir
    //limpar okk
    // array é de elementos sequenciais
    public static void main(String[] args) {
        ListaEstatica lista = new ListaEstatica(5);
    }


    }
