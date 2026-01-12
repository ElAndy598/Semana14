package negocio;

import java.util.GregorianCalendar;

public class Automovil extends Vehiculo {
    private String traccion;
    private String tipo;

    public Automovil(Propietario duenio, int anio, String modelo, String marca, String traccion, String tipo) {
        super(duenio, anio, modelo, marca);
        this.traccion = traccion;
        this.tipo = tipo;
    }

    public String getTraccion() {
        return traccion;
    }

    public String getTipo() {
        return tipo;
    }

    @Override
    public String toString() {
        return super.toString() +
                "\n-Traccion= " + traccion +
                "\n-Tipo= " + tipo;
    }

    @Override
    public int matricula(){
        GregorianCalendar gc = new GregorianCalendar();
        int anio = gc.get(GregorianCalendar.YEAR);
        int calculo = 300-(anio-getAnio());
        if(calculo>0){
            return calculo;
        }else{
            return 10;
        }

    }
}
