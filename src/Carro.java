public class Carro {
    private String modelo;
    private Motor motor;
    private Chassi chassi;
    private Roda[] rodas;
    private Interior interior;

    public Carro(String modelo, Motor motor, Chassi chassi,
                 Roda[] rodas, Interior interior) {
        this.modelo = modelo;
        this.motor = motor;
        this.chassi = chassi;
        this.rodas = rodas;
        this.interior = interior;
    }

    // Getters
    public Motor getMotor() { return motor; }
    public Chassi getChassi() { return chassi; }
    public Roda[] getRodas() { return rodas; }
    public Interior getInterior() { return interior; }
    public String getModelo() { return modelo; }
}
