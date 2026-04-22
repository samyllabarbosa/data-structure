public class ListaDuplamenteEncadeada {
    No inicio;
    No fim;
    //fim.prox=novo
    //novo.ant = fim
    //fim=novo

    void inserirFim(int valor){
        No a = new No(valor);
        if(fim == null) {
            inicio = fim = a;
            return;
        }
        fim.prox = a;
        a.ant = fim;
        fim = a;
    }

    No removerFim() {
        if (fim == null) {
            System.err.println("Lista vazia");
            return null;
        }
        No elementoRemovido = fim;
        if (fim == inicio) {
            inicio = fim = null;
        } else {
            fim = fim.ant;
            fim.prox = null;
            //armazene o fim numa variavel auxiliar e depois retorna o valor que ta removendo
        }
        return elementoRemovido;
    }

    void inserirInicio(int valor){
        No a = new No(valor);
        if(inicio == null) {
            inicio = fim = a;
            return;
        }
        inicio.ant = a;
        a.prox = inicio;
        inicio = a;
    }
    No removerInicio() {
        if (inicio == null) {
            System.err.println("Lista vazia");
            return null;
        }
        No elementoRemovido = inicio;
        if (inicio == fim) {
            inicio = fim = null;
        } else {
            inicio = inicio.prox;
            inicio.ant = null;

        }
        return elementoRemovido;
    }
    void limparLista(){
        inicio = fim = null;
    }
}
