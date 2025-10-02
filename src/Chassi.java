public interface Chassi {
    String getMaterial();
    String getTipo();
}

class ChassiFibraCarbono implements Chassi {
    public String getMaterial() { return "Fibra de Carbono"; }
    public String getTipo() { return "Monocoque"; }
}

class ChassiAco implements Chassi {
    public String getMaterial() { return "Aço de Alta Resistência"; }
    public String getTipo() { return "Body-on-Frame"; }
}

class ChassiAluminio implements Chassi {
    public String getMaterial() { return "Alumínio"; }
    public String getTipo() { return "Unibody"; }
}