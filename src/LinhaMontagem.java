public class LinhaMontagem {
    private FabricaCarros fabrica;

    public LinhaMontagem(FabricaCarros fabrica) {
        this.fabrica = fabrica;
    }

    public Carro montarCarroPersonalizado(String modelo, String motorSpec,
                                          String chassiSpec, String rodaSpec,
                                          String interiorSpec) throws ExcecaoIncompatibilidade {

        fabrica.validarCompatibilidade(motorSpec, chassiSpec, rodaSpec, interiorSpec);

        Motor motor = fabrica.criarMotor(motorSpec);
        Chassi chassi = fabrica.criarChassi(chassiSpec);
        Roda[] rodas = {
                fabrica.criarRoda(rodaSpec),
                fabrica.criarRoda(rodaSpec),
                fabrica.criarRoda(rodaSpec),
                fabrica.criarRoda(rodaSpec)
        };
        Interior interior = fabrica.criarInterior(interiorSpec);

        return new Carro(modelo, motor, chassi, rodas, interior);
    }

    // ✅ MÉTODO CORRIGIDO: Recebe o objeto Carro
    public void mostrarEspecificacoes(Carro carro) {
        try {
            System.out.println("=== " + carro.getModelo() + " Especificações ===");
            System.out.println("Motor: " + carro.getMotor().getTipo());
            System.out.println("Potência: " + carro.getMotor().getPotencia() + " HP");
            System.out.println("Chassi: " + carro.getChassi().getMaterial());
            System.out.println("Tipo de Chassi: " + carro.getChassi().getTipo());
            System.out.println("Tamanho das Rodas: " + carro.getRodas()[0].getTamanho() + " polegadas");
            System.out.println("Tipo de Pneu: " + carro.getRodas()[0].getTipoPneu());
            System.out.println("Material do Interior: " + carro.getInterior().getMaterial());
            System.out.println("Recursos Premium: " + carro.getInterior().temFeaturesPremium());
            System.out.println("✅ Carro montado com sucesso!");
            System.out.println("====================================\n");
        } catch (Exception e) {
            System.out.println("❌ Erro ao mostrar especificações: " + e.getMessage());
        }
    }
}