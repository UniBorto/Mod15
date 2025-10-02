public class FabricaCarroEsportivo implements FabricaCarros {
    public Motor criarMotor(String especificacao) throws ExcecaoIncompatibilidade {
        return new MotorV8();
    }

    public Chassi criarChassi(String especificacao) throws ExcecaoIncompatibilidade {
        return new ChassiFibraCarbono();
    }

    public Roda criarRoda(String especificacao) throws ExcecaoIncompatibilidade {
        return new RodaLigaLevePremium(); // ✅ Corrigido para RodaLigaLevePremium
    }

    public Interior criarInterior(String especificacao) throws ExcecaoIncompatibilidade {
        return new InteriorCouro();
    }

    public void validarCompatibilidade(String motor, String chassi, String roda, String interior)
            throws ExcecaoIncompatibilidade {
        // Esportivo sempre usa combinação V8 + FibraCarbono + Esportiva + Couro
        if (!motor.equalsIgnoreCase("v8") || !chassi.equalsIgnoreCase("fibracarbono") ||
                !roda.equalsIgnoreCase("esportiva") || !interior.equalsIgnoreCase("couro")) {
            throw new ExcecaoIncompatibilidade("❌ Fábrica esportiva só produz combinações premium!");
        }
    }
}