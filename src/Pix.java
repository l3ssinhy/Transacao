public class Pix implements Metpag {

    private String chavePix;

    public Pix(String chavePix) {
        this.chavePix = chavePix;
    }

    public void processar(double valor) {
        System.out.println("Pagamento de R$ " + valor + " aprovado no Pix");
        System.out.println("Chave Pix: " + chavePix);
    }
}