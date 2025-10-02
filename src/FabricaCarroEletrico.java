public class FabricaCarroEletrico implements FabricaCarros {
    public Motor criarMotor(String especificacao) throws ExcecaoIncompatibilidade {
        return new MotorEletrico();
    }

    public Chassi criarChassi(String especificacao) throws ExcecaoIncompatibilidade {
        return new ChassiAluminio();
    }

    public Roda criarRoda(String especificacao) throws ExcecaoIncompatibilidade {
        return new RodaAro20();
    }

    public Interior criarInterior(String especificacao) throws ExcecaoIncompatibilidade {
        return new InteriorPremium();
    }

    public void validarCompatibilidade(String motor, String chassi, String roda, String interior)
            throws ExcecaoIncompatibilidade {
        // Elétrico só permite combinações específicas
        if (!motor.equalsIgnoreCase("eletrico") || !chassi.equalsIgnoreCase("aluminio") ||
                !roda.equalsIgnoreCase("aro20") || !interior.equalsIgnoreCase("premium")) {
            throw new ExcecaoIncompatibilidade("❌ Fábrica elétrica só produz combinações ecológicas!");
        }
    }
}