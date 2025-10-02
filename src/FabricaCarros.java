public interface FabricaCarros {
    Motor criarMotor(String especificacao) throws ExcecaoIncompatibilidade;
    Chassi criarChassi(String especificacao) throws ExcecaoIncompatibilidade;
    Roda criarRoda(String especificacao) throws ExcecaoIncompatibilidade;
    Interior criarInterior(String especificacao) throws ExcecaoIncompatibilidade;

    void validarCompatibilidade(String motor, String chassi, String roda, String interior)
            throws ExcecaoIncompatibilidade;
}