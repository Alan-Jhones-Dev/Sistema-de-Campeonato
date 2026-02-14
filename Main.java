public class Main {

    public static void main(String[] args) {

        Competidor a = new Competidor("Mestre A");
        Competidor b = new Competidor("Mestre B");

        Ritmo angola = new Ritmo("Angola");

        Nota notaA = new Nota(4.5, 4.0);
        Nota notaB = new Nota(4.0, 4.0);
        Nota notaCompartilhada = new Nota(5.0, 5.0);

        Jogo jogo = new Jogo(a, b, angola, notaA, notaB, notaCompartilhada);

        Categoria categoria = new Categoria("Adulto");
        categoria.adicionarCompetidor(a);
        categoria.adicionarCompetidor(b);
        categoria.adicionarJogo(jogo);

        Competidor campeao = categoria.obterCampeao();

        System.out.println("Campeão: " + campeao.getApelido());
    }
}
