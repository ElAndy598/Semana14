package abstractas.negocio;

public abstract class MetodoAutenticacion {
    private int nivelSeguridad;
    private String tipo;

    public int getNivelSeguridad() {
        return nivelSeguridad;
    }

    public void setNivelSeguridad(int nivelSeguridad, String tipo) {
        this.nivelSeguridad = nivelSeguridad;
        this.tipo = tipo;
    }

    public MetodoAutenticacion(int nivelSeguridad, String huellaDigital) {
        this.nivelSeguridad = nivelSeguridad;

    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        return "nivelSeguridad=" + nivelSeguridad + ", \ntipo=" + tipo;
    }

    public abstract boolean autenticar(String dato);
}
