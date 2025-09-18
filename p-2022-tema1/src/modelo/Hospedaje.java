package modelo;

import java.time.LocalDate;

public  class Hospedaje extends Servicio {


	private String hospedaje;
	private double precioPorNoche;       //Si está en promoción aplica el porcentajeDescuento 
	
	//+ agregarHospedaje(String codServicio,String hospedaje, double precioPorNoche,double porcentajeDescuento, boolean enPromocion) : boolean
	
	public Hospedaje(String codServicio,String hospedaje ,double precioPorNoche ,double porcentajeDescuento ,
			boolean enPromocion	) {
		super(codServicio, porcentajeDescuento, enPromocion);

		this.hospedaje = hospedaje;
		this.precioPorNoche = precioPorNoche;
	}


	public String getHospedaje() {
		return hospedaje;
	}


	public void setHospedaje(String hospedaje) {
		this.hospedaje = hospedaje;
	}


	public double getPrecioPorNoche() {
		return precioPorNoche;
	}


	public void setPrecioPorNoche(double precioPorNoche) {
		this.precioPorNoche = precioPorNoche;
	}


	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		long temp;
		temp = Double.doubleToLongBits(precioPorNoche);
		result = prime * result + (int) (temp ^ (temp >>> 32));
		return result;
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!(obj instanceof Hospedaje))
			return false;
		Hospedaje other = (Hospedaje) obj;
		if (Double.doubleToLongBits(precioPorNoche) != Double.doubleToLongBits(other.precioPorNoche))
			return false;
		return true;
	}


	@Override
	public String toString() {
	    return "Hospedaje {" +
	           "\n  codServicio='" + codServicio + '\'' +
	           ",\n  hospedaje='" + hospedaje + '\'' +
	           ",\n  precioPorNoche=" + precioPorNoche +
	           ",\n  porcentajeDescuento=" + porcentajeDescuento +
	           ",\n  enPromocion=" + enPromocion +
	           "\n}";
	}


    public double calcularPrecioFinal(LocalDate dia) {
        double precioFinal = precioPorNoche;

        int numeroDia = dia.getDayOfWeek().getValue(); 
        // Lunes = 1 ... Domingo = 7

        if (enPromocion && numeroDia >= 1 && numeroDia <= 5) { 
            precioFinal -= precioFinal * (porcentajeDescuento / 100);
        }

        return precioFinal;
    }


	
	
	
	
	
	
}
