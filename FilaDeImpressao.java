public class FilaDeImpressao {
    private final Fila fila;

    public FilaDeImpressao(int capacidade) {
        this.fila = new Fila(capacidade);
    }

    public void adicionarDocumento(Documento doc) {
        System.out.println("Adicionando à fila: " + doc.getNome());
        boolean sucesso = this.fila.enfileirar(doc);
        if (!sucesso) {
            System.out.println("Não foi possível adicionar '" + doc.getNome() + "'. A fila está cheia.");
        }
    }

    public void imprimirProximo() {
        if (this.fila.estaVazia()) {
            System.out.println("Fila de impressão vazia. Nenhum documento para imprimir.");
            return;
        }
        Documento doc = (Documento) this.fila.desenfileirar();
        if (doc != null) {
            System.out.println("Imprimindo... " + doc);
        }
    }

    public void mostrarFila() {
        if (this.fila.estaVazia()) {
            System.out.println("A fila está vazia.");
        } else {
            System.out.println("Número de documentos na fila: " + this.fila.getTamanho());
            int indice = this.fila.getInicio();
            Object[] dadosFila = this.fila.getDados();

            for (int i = 0; i < this.fila.getTamanho(); i++) {
                System.out.println("  - " + dadosFila[indice]);
                indice = (indice + 1) % dadosFila.length;
            }
        }
    }
}
