public interface Motor {
    String getTipo();
    double getPotencia();
}

class MotorV8 implements Motor {
    public String getTipo() { return "V8 Biturbo"; }
    public double getPotencia() { return 650; }
}

class Motor4Cilindros implements Motor {
    public String getTipo() { return "4-Cilindros"; }
    public double getPotencia() { return 150; }
}

class MotorEletrico implements Motor {
    public String getTipo() { return "Motor Elétrico Duplo"; }
    public double getPotencia() { return 500; }
}
class MotorHibrido implements Motor {
    public String getTipo() { return "Motor Híbrido"; }
    public double getPotencia() { return 350; }
}
