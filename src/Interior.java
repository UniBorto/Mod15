public interface Interior {
    String getMaterial();
    boolean temFeaturesPremium();
}

class InteriorCouro implements Interior {
    public String getMaterial() { return "Couro"; }
    public boolean temFeaturesPremium() { return true; }
}

class InteriorTecido implements Interior {
    public String getMaterial() { return "Tecido"; }
    public boolean temFeaturesPremium() { return false; }
}

class InteriorPremium implements Interior {
    public String getMaterial() { return "Materiais Reciclados Premium"; }
    public boolean temFeaturesPremium() { return true; }
}