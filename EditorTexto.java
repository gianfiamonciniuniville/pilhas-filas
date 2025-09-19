public class EditorTexto {
    private String textoAtual;
    private final Pilha pilhaDesfazer;
    private final Pilha pilhaRefazer;

    public EditorTexto(int capacidadeHistorico) {
        this.textoAtual = "";
        this.pilhaDesfazer = new Pilha(capacidadeHistorico);
        this.pilhaRefazer = new Pilha(capacidadeHistorico);
    }

    public void inserirTexto(String textoAdicional) {
        this.pilhaDesfazer.empilhar(this.textoAtual);
        this.textoAtual += textoAdicional;
        this.pilhaRefazer.limpar();
        
        mostrarEstadoAtual();
    }

    public void desfazer() {
        Object estadoAnterior = this.pilhaDesfazer.desempilhar();
        
        if (estadoAnterior != null) {
            this.pilhaRefazer.empilhar(this.textoAtual);
            this.textoAtual = (String) estadoAnterior;
        } else {
            System.out.println("Nada para desfazer.");
        }
        mostrarEstadoAtual();
    }

    public void refazer() {
        Object estadoFuturo = this.pilhaRefazer.desempilhar();

        if (estadoFuturo != null) {
            this.pilhaDesfazer.empilhar(this.textoAtual);
            this.textoAtual = (String) estadoFuturo;
        } else {
            System.out.println("Nada para refazer.");
        }
        mostrarEstadoAtual();
    }

    public void mostrarEstadoAtual() {
        System.out.println("Texto atual: '" + this.textoAtual + "'\n");
    }
}
