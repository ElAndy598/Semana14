package negocio;

import java.util.GregorianCalendar;

public class Motocicleta extends Vehiculo{
    private double altura;
    private String arranque;

    public Motocicleta(Propietario duenio, int anio, String modelo, String marca, double altura, String arranque) {
        super(duenio, anio, modelo, marca);
        this.altura = altura;
        this.arranque = arranque;
    }


    public double getAltura() {
        return altura;
    }


    public String getArranque() {
        return arranque;
    }

    @Override
    public String toString() {
        return super.toString() +
                "\n-Altura= " + altura +
                "\n-Arranque=" + arranque;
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
