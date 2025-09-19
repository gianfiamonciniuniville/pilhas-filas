public class Fila {
    private final int capacidade;
    private final Object[] dados;
    private int inicio;
    private int fim;
    private int tamanho;

    public Fila(int capacidade) {
        this.capacidade = capacidade;
        this.dados = new Object[capacidade];
        this.inicio = 0;
        this.fim = -1;
        this.tamanho = 0;
    }

    public boolean estaVazia() {
        return this.tamanho == 0;
    }

    public boolean estaCheia() {
        return this.tamanho == this.capacidade;
    }

    public boolean enfileirar(Object valor) {
        if (estaCheia()) {
            System.out.println("Erro: Fila cheia!");
            return false;
        }
        this.fim = (this.fim + 1) % this.capacidade;
        this.dados[this.fim] = valor;
        this.tamanho++;
        return true;
    }

    public Object desenfileirar() {
        if (estaVazia()) {
            System.out.println("Erro: Fila vazia!");
            return null;
        }
        Object valorInicio = this.dados[this.inicio];
        this.dados[this.inicio] = null;
        this.inicio = (this.inicio + 1) % this.capacidade;
        this.tamanho--;
        return valorInicio;
    }
    
    public int getTamanho() { return this.tamanho; }
    public Object[] getDados() { return this.dados; }
    public int getInicio() { return this.inicio; }
}
