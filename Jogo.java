public class Jogo {
    private Competidor competidorA;
    private Competidor competidorB;
    private Ritmo ritmo;

    private Nota notaA;
    private Nota notaB;
    private Nota notaCompartilhada;

    Jogo(Competidor a, Competidor b, Ritmo ritmo, Nota notaA, Nota notaB, Nota notaCompartilhada) {
        this.competidorA = a;
        this.competidorB = b;
        this.ritmo = ritmo;

        this.notaA = notaA;
        this.notaB = notaB;
        this.notaCompartilhada = notaCompartilhada;
    }


    public Competidor getCompetidorA(){
        return competidorA;
    }

    public Competidor getCompetidorB() {
        return competidorB;
    }

    public double getpontuacaoA() {
        return notaA.getTotal()+ notaCompartilhada.getTotal();

    }

    public double getpontuacaoB(){
        return notaB.getTotal() + notaCompartilhada.getTotal();
    }


}

