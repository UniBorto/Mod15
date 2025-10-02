public class CarroManufaturado {
    public static void main(String[] args) {
        try {
            // Produzindo um carro esportivo
            FabricaCarros sportsFactory = new FabricaCarroEsportivo();
            LinhaMontagem sportsLine = new LinhaMontagem(sportsFactory);
            Carro sportsCar = sportsLine.montarCarroPersonalizado("SuperSport GT", "v8", "fibracarbono", "esportiva", "couro");
            sportsLine.mostrarEspecificacoes(sportsCar);

            // Produzindo um carro econômico
            FabricaCarros economyFactory = new FabricaCarroEconomico();
            LinhaMontagem economyLine = new LinhaMontagem(economyFactory);
            Carro economyCar = economyLine.montarCarroPersonalizado("EconoCar", "4cilindros", "aco", "padrao", "tecido");
            economyLine.mostrarEspecificacoes(economyCar);

            // Produzindo um carro elétrico
            FabricaCarros electricFactory = new FabricaCarroEletrico();
            LinhaMontagem electricLine = new LinhaMontagem(electricFactory);
            Carro electricCar = electricLine.montarCarroPersonalizado("EcoVolt 500", "eletrico", "aluminio", "aro20", "premium");
            electricLine.mostrarEspecificacoes(electricCar);

        } catch (ExcecaoIncompatibilidade e) {
            System.out.println("❌ Erro: " + e.getMessage());
        }
    }
}