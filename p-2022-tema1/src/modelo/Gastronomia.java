package modelo;

import java.time.LocalDate;

public class Gastronomia extends Servicio {

	
	private String gastronomia;
	private double precio;
	private int diaSemDes;      /// dia de descuentos       int diaSemDes 
	
	
	public Gastronomia(String codServicio,String gastronomia ,double precio,int diaSemDes ,
			double porcentajeDescuento 	,boolean enPromocion ) {
		super(codServicio, porcentajeDescuento, enPromocion);
		this.gastronomia = gastronomia;
		this.precio = precio;
		this.diaSemDes = diaSemDes;
	}


	public String getGastronomia() {
		return gastronomia;
	}


	public void setGastronomia(String gastronomia) {
		this.gastronomia = gastronomia;
	}


	public double getPrecio() {
		return precio;
	}


	public void setPrecio(double precio) {
		this.precio = precio;
	}


	public int getDiaSemDes() {
		return diaSemDes;
	}


	public void setDiaSemDes(int diaSemDes) {
		this.diaSemDes = diaSemDes;
	}


	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + diaSemDes;
		result = prime * result + ((gastronomia == null) ? 0 : gastronomia.hashCode());
		long temp;
		temp = Double.doubleToLongBits(precio);
		result = prime * result + (int) (temp ^ (temp >>> 32));
		return result;
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!(obj instanceof Gastronomia))
			return false;
		Gastronomia other = (Gastronomia) obj;
		if (diaSemDes != other.diaSemDes)
			return false;
		if (gastronomia == null) {
			if (other.gastronomia != null)
				return false;
		} else if (!gastronomia.equals(other.gastronomia))
			return false;
		if (Double.doubleToLongBits(precio) != Double.doubleToLongBits(other.precio))
			return false;
		return true;
	}


	@Override
	public String toString() {
	    return "Gastronomia {\n" +
	           "  codServicio='" + codServicio + '\'' +
	           ",\n  gastronomia='" + gastronomia + '\'' +
	           ",\n  precio=" + precio +
	           ",\n  porcentajeDescuento=" + porcentajeDescuento +
	           ",\n  enPromocion=" + enPromocion +
	           "\n}";
	}


	
	
// si esta en promo aplica el descuento 
	  public double calcularPrecioFinal(LocalDate dia) {
	        double precioFinal = precio;

	        // Si está en promoción aplica descuento sin importar el día
	        if (enPromocion) {
	            precioFinal -= precioFinal * (porcentajeDescuento / 100);
	        }

	        return precioFinal;
	    }
	
}
