public class FabricaCarroPersonalizado implements FabricaCarros {

    public void validarCompatibilidade(String motor, String chassi, String roda, String interior)
            throws ExcecaoIncompatibilidade {

        // Regra 1: Motor V8 é muito pesado para chassi de alumínio
        if (motor.equalsIgnoreCase("v8") && chassi.equalsIgnoreCase("aluminio")) {
            throw new ExcecaoIncompatibilidade("❌ Motor V8 é muito pesado para chassi de alumínio!");
        }

        // Regra 2: Motor elétrico precisa de rodas aerodinâmicas
        if (motor.equalsIgnoreCase("eletrico") && !roda.equalsIgnoreCase("aro20")) {
            throw new ExcecaoIncompatibilidade("❌ Motor elétrico requer rodas aerodinâmicas (Aro20)!");
        }

        // Regra 3: Chassi de fibra de carbono não combina com interior básico
        if (chassi.equalsIgnoreCase("fibracarbono") && interior.equalsIgnoreCase("tecido")) {
            throw new ExcecaoIncompatibilidade("❌ Chassi de fibra de carbono merece interior premium!");
        }

        // Regra 4: Motor 4 cilindros é fraco para rodas esportivas grandes
        if (motor.equalsIgnoreCase("4cilindros") && roda.equalsIgnoreCase("esportiva")) {
            throw new ExcecaoIncompatibilidade("❌ Motor 4 cilindros não tem potência para rodas esportivas!");
        }

        // Regra 5: Carro híbrido precisa de materiais ecológicos
        if (motor.equalsIgnoreCase("hibrido") && !interior.equalsIgnoreCase("premium")) {
            throw new ExcecaoIncompatibilidade("❌ Carro híbrido deve ter interior ecológico premium!");
        }

        // Regra 6: Rodas muito grandes para chassi convencional
        if (roda.equalsIgnoreCase("esportiva") && chassi.equalsIgnoreCase("aco")) {
            throw new ExcecaoIncompatibilidade("❌ Rodas esportivas são muito pesadas para chassi de aço!");
        }
    }

    public Motor criarMotor(String especificacao) throws ExcecaoIncompatibilidade {
        if (!especificacao.matches("(?i)v8|4cilindros|eletrico|hibrido")) {
            throw new ExcecaoIncompatibilidade("❌ Tipo de motor inválido: " + especificacao);
        }

        return switch (especificacao.toLowerCase()) {
            case "v8" -> new MotorV8();
            case "4cilindros" -> new Motor4Cilindros();
            case "eletrico" -> new MotorEletrico();
            case "hibrido" -> new MotorHibrido();
            default -> throw new ExcecaoIncompatibilidade("❌ Motor não suportado: " + especificacao);
        };
    }

    public Chassi criarChassi(String especificacao) throws ExcecaoIncompatibilidade {
        if (!especificacao.matches("(?i)fibracarbono|aco|aluminio")) {
            throw new ExcecaoIncompatibilidade("❌ Tipo de chassi inválido: " + especificacao);
        }

        return switch (especificacao.toLowerCase()) {
            case "fibracarbono" -> new ChassiFibraCarbono();
            case "aco" -> new ChassiAco();
            case "aluminio" -> new ChassiAluminio();
            default -> throw new ExcecaoIncompatibilidade("❌ Chassi não suportado: " + especificacao);
        };
    }

    public Roda criarRoda(String especificacao) throws ExcecaoIncompatibilidade {
        if (!especificacao.matches("(?i)esportiva|padrao|aro20")) {
            throw new ExcecaoIncompatibilidade("❌ Tipo de roda inválido: " + especificacao);
        }

        return switch (especificacao.toLowerCase()) {
            case "esportiva" -> new RodaLigaLevePremium(); // ✅ Corrigido
            case "padrao" -> new RodaAco();
            case "aro20" -> new RodaAro20();
            default -> throw new ExcecaoIncompatibilidade("❌ Roda não suportada: " + especificacao);
        };
    }

    public Interior criarInterior(String especificacao) throws ExcecaoIncompatibilidade {
        if (!especificacao.matches("(?i)couro|tecido|premium")) {
            throw new ExcecaoIncompatibilidade("❌ Tipo de interior inválido: " + especificacao);
        }

        switch(especificacao.toLowerCase()) {
            case "couro": return new InteriorCouro();
            case "tecido": return new InteriorTecido();
            case "premium": return new InteriorPremium();
            default: throw new ExcecaoIncompatibilidade("❌ Interior não suportado: " + especificacao);
        }
    }
}