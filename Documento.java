public class Documento {
    private final String nome;
    private final int tamanho;

    public Documento(String nome, int tamanho) {
        this.nome = nome;
        this.tamanho = tamanho;
    }

    public String getNome() { return nome; }

    @Override
    public String toString() {
        return "Documento(nome='" + this.nome + "', tamanho=" + this.tamanho + " páginas)";
    }
}
