public class MainImpressao {
    public static void main(String[] args) {
        FilaDeImpressao filaImpressao = new FilaDeImpressao(5);

        System.out.println("Adicionando Relatorio_Anual.docx...");
        filaImpressao.adicionarDocumento(new Documento("Relatorio_Anual.docx", 150));

        System.out.println("Adicionando Apresentacao_Marketing.pptx...");
        filaImpressao.adicionarDocumento(new Documento("Apresentacao_Marketing.pptx", 30));

        System.out.println("Adicionando Contrato_Servicos.pdf...");
        filaImpressao.adicionarDocumento(new Documento("Contrato_Servicos.pdf", 10));

        System.out.println("Mostrando fila:");
        filaImpressao.mostrarFila();
        
        System.out.println("Imprimindo próximo documento...");
        filaImpressao.imprimirProximo();
        
        System.out.println("Mostrando fila:");
        filaImpressao.mostrarFila();
        
        System.out.println("Imprimindo próximo documento...");
        filaImpressao.imprimirProximo();
        
        System.out.println("Mostrando fila:");
        filaImpressao.mostrarFila();
        
        System.out.println("Adicionando Foto_Equipe.jpg...");
        filaImpressao.adicionarDocumento(new Documento("Foto_Equipe.jpg", 1));
        
        System.out.println("Mostrando fila:");
        filaImpressao.mostrarFila();
        
        System.out.println("Imprimindo próximo documento...");
        filaImpressao.imprimirProximo();
        
        System.out.println("Imprimindo próximo documento...");
        filaImpressao.imprimirProximo();
        
        System.out.println("Imprimindo próximo documento...");
        filaImpressao.imprimirProximo();
        
        System.out.println("Mostrando fila:");
        filaImpressao.mostrarFila();
        
    }
}
