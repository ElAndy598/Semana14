package negocio;

public abstract class Vehiculo {//CLASE ABSTRACTA (CARRO, BICI, ETC)
    private String marca;
    private String modelo;
    private int anio;
    private Propietario duenio; //relacion, la clase es un tipo de dato

    public Vehiculo(Propietario duenio, int anio, String modelo, String marca) {
        this.duenio = duenio;
        this.anio = anio;
        this.modelo = modelo;
        this.marca = marca;
    }

    public Propietario getDuenio() {
        return duenio;
    }

    public int getAnio() {
        return anio;
    }

    public String getModelo() {
        return modelo;
    }


    public String getMarca() {
        return marca;
    }
    

    @Override
    public String toString() {
        return
                "\n-Marca del vehiculo=" + marca +
                "\n-Modelo del vehiculo= " + modelo +
                "\n-Anio del vehiculo= " + anio +
                "\n-Duenio del vehiculo= " + duenio;
    }

    public abstract int matricula();
}
