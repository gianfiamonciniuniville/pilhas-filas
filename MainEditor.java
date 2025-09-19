public class MainEditor {
    public static void main(String[] args) {
        EditorTexto editor = new EditorTexto(10);
        // Adiciona e remove em sequencia, fiz pra simular só, e em outro arquivo para simular
        editor.inserirTexto("Olá, ");
        editor.inserirTexto("mundo!");
        editor.desfazer();
        editor.refazer();
        editor.inserirTexto(" Como vai você?");
        editor.refazer();
        editor.desfazer();
        editor.desfazer();
        editor.desfazer();
        editor.desfazer();
    }
}
