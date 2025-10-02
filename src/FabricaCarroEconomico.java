public class FabricaCarroEconomico implements FabricaCarros {
    public Motor criarMotor(String especificacao) throws ExcecaoIncompatibilidade {
        return new Motor4Cilindros();
    }

    public Chassi criarChassi(String especificacao) throws ExcecaoIncompatibilidade {
        return new ChassiAco();
    }

    public Roda criarRoda(String especificacao) throws ExcecaoIncompatibilidade {
        return new RodaAco();
    }

    public Interior criarInterior(String especificacao) throws ExcecaoIncompatibilidade {
        return new InteriorTecido();
    }

    public void validarCompatibilidade(String motor, String chassi, String roda, String interior)
            throws ExcecaoIncompatibilidade {
        // Economico só permite combinações básicas
        if (!motor.equalsIgnoreCase("4cilindros") || !chassi.equalsIgnoreCase("aco") ||
                !roda.equalsIgnoreCase("padrao") || !interior.equalsIgnoreCase("tecido")) {
            throw new ExcecaoIncompatibilidade("❌ Fábrica econômica só produz combinações básicas!");
        }
    }
}