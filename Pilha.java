public class Pilha {
    private final int capacidade;
    private final Object[] dados;
    private int topo;

    public Pilha(int capacidade) {
        this.capacidade = capacidade;
        this.dados = new Object[capacidade];
        this.topo = -1; 
    }

    public boolean estaVazia() {
        return this.topo == -1;
    }

    public boolean estaCheia() {
        return this.topo == this.capacidade - 1;
    }

    public boolean empilhar(Object valor) {
        if (estaCheia()) {
            System.out.println("Erro: Pilha cheia!");
            return false;
        }
        this.topo++;
        this.dados[this.topo] = valor;
        return true;
    }

    public Object desempilhar() {
        if (estaVazia()) {
            System.out.println("Erro: Pilha vazia!");
            return null;
        }
        Object valorTopo = this.dados[this.topo];
        this.dados[this.topo] = null;
        this.topo--;
        return valorTopo;
    }
    
    public void limpar() {
        while (!estaVazia()) {
            desempilhar();
        }
    }
}
