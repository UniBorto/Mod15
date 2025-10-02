import java.util.Scanner;

public class ConfigCarro {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.println("🎯 CONFIGURADOR DE CARRO PERSONALIZADO 🎯");
        System.out.println("⚠️  Atenção: Algumas combinações podem ser incompatíveis!");

        try {
            String motor, chassi, roda, interior;

            // Validar motor
            while (true) {
                System.out.print("Tipo de motor (V8, 4Cilindros, Eletrico, Hibrido): ");
                motor = scanner.nextLine().trim().toLowerCase();
                if (motor.matches("v8|4cilindros|eletrico|hibrido")) {
                    break;
                }
                System.out.println("❌ Opção inválida! Escolha entre: V8, 4Cilindros, Eletrico, Hibrido");
            }

            // Validar chassi
            while (true) {
                System.out.print("Tipo de chassi (FibraCarbono, Aco, Aluminio): ");
                chassi = scanner.nextLine().trim().toLowerCase();
                if (chassi.matches("fibracarbono|aco|aluminio")) {
                    break;
                }
                System.out.println("❌ Opção inválida! Escolha entre: FibraCarbono, Aco, Aluminio");
            }

            // Validar roda
            while (true) {
                System.out.print("Tipo de roda (Esportiva, Padrao, Aro20): ");
                roda = scanner.nextLine().trim().toLowerCase();
                if (roda.matches("esportiva|padrao|aro20")) {
                    break;
                }
                System.out.println("❌ Opção inválida! Escolha entre: Esportiva, Padrao, Aro20");
            }

            // Validar interior
            while (true) {
                System.out.print("Tipo de interior (Couro, Tecido, Premium): ");
                interior = scanner.nextLine().trim().toLowerCase();
                if (interior.matches("couro|tecido|premium")) {
                    break;
                }
                System.out.println("❌ Opção inválida! Escolha entre: Couro, Tecido, Premium");
            }

            // Gerar modelo automático baseado nas escolhas
            String modelo = gerarNomeModelo(motor, chassi, roda, interior);

            FabricaCarros fabrica = new FabricaCarroPersonalizado();
            LinhaMontagem linha = new LinhaMontagem(fabrica);

            // Tentar montar o carro
            Carro carroPersonalizado = linha.montarCarroPersonalizado(
                    modelo, motor, chassi, roda, interior
            );

            System.out.println("✅ Carro montado com sucesso: " + modelo);
            linha.mostrarEspecificacoes(carroPersonalizado); // ✅ Passa o carro real

        } catch (ExcecaoIncompatibilidade e) {
            System.out.println("❌ Erro de compatibilidade: " + e.getMessage());
            System.out.println("Por favor, escolha uma combinação diferente.");
        } catch (Exception e) {
            System.out.println("❌ Erro inesperado: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }

    private static String gerarNomeModelo(String motor, String chassi, String roda, String interior) {
        String nomeMotor = "";
        switch(motor) {
            case "v8": nomeMotor = "Sport"; break;
            case "4cilindros": nomeMotor = "Econo"; break;
            case "eletrico": nomeMotor = "EcoVolt"; break;
            case "hibrido": nomeMotor = "Hybrid"; break;
        }

        String nomeChassi = "";
        switch(chassi) {
            case "fibracarbono": nomeChassi = "Carbon"; break;
            case "aco": nomeChassi = "Steel"; break;
            case "aluminio": nomeChassi = "Aluminum"; break;
        }

        return nomeMotor + " " + nomeChassi + " Edition";
    }
}