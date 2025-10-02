public interface Roda {
    int getTamanho();
    String getTipoPneu();
}

class RodaAco implements Roda {
    public int getTamanho() { return 15; }
    public String getTipoPneu() { return "All-Season"; }
}

class RodaLigaLevePremium implements Roda {
    public int getTamanho() { return 18; }
    public String getTipoPneu() { return "Esportivo"; }
}

class RodaAro20 implements Roda {
    public int getTamanho() { return 20; }
    public String getTipoPneu() { return "Baixa Resistência ao Rolamento"; }
}