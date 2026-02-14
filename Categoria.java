import java.util.*;

class Categoria {
    private String nome;
    private List<Competidor> competidores = new ArrayList<>();
    private List<Jogo> jogos = new ArrayList<>();

    Categoria(String nome){
        this.nome = nome;
    }
    public void adicionarCompetidor(Competidor c){
        competidores.add(c);
    }

    public void removerCompetidor(Competidor c){
        competidores.remove(c);
    }

    public void adicionarJogo(Jogo jogo){
        jogos.add(jogo);
    }
    public Map<Competidor, Double> calcularPontuacao() {

        // 1) cria o mapa vazio para guardar: Competidor -> Pontuação total
        Map<Competidor, Double> pontuacao = new HashMap<>();

        // 2) percorre todos os competidores da categoria
        for (Competidor competidor : competidores) {
            double total = 0;

            // 3) percorre todos os jogos da categoria
            for (Jogo jogo : jogos) {

                // 4) verifica se o competidor é o A do jogo
                if (jogo.getCompetidorA().equals(competidor)) {
                    total += jogo.getpontuacaoA();
                } else if (jogo.getCompetidorB().equals(competidor)) {
                    total += jogo.getpontuacaoB();
                }
            }

            // 6) depois de somar todos os jogos, guarda no mapa
            pontuacao.put(competidor, total);
        }

        // 7) retorna o mapa completo com todas as pontuações
        return pontuacao;
    }

    public Competidor obterCampeao() {

        Map<Competidor, Double> pontuacoes = calcularPontuacao();

        Competidor campeao = null;
        double maior = -1;

        for (Map.Entry<Competidor, Double> entry : pontuacoes.entrySet()) {
            if (entry.getValue() > maior) {
                maior = entry.getValue();
                campeao = entry.getKey();
            }
        }

        return campeao;
    }

}