package modelo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Sistema {

	List<Servicio> lstServicio;

	public Sistema() {
		super();
		this.lstServicio = new ArrayList<Servicio>();
	}

	public List<Servicio> getLstServicio() {
		return lstServicio;
	}

	public void setLstServicio(List<Servicio> lstServicio) {
		this.lstServicio = lstServicio;
	}


	
	
	@Override
	public String toString() {
		return "Sistema [lstServicio=" + lstServicio + "]";
	}

	public void agregarServicio(Servicio s) {
		
           lstServicio.add(s);	
	}
	
	// traer un servicio por su codigo 
    public Servicio traerServicioPorCodigo(String codServicio) {
        boolean encontrado = false;
        int i = 0;
        Servicio s = null;

        while (i < lstServicio.size() && !encontrado) {
            if (lstServicio.get(i).getCodServicio().equals(codServicio)) {
                encontrado = true;
                s = lstServicio.get(i);
            } else {
                i++;
            }
        }
        return s; // Devuelve null si no encuentra
    }
	
    // Traer lista de servicios por promoción (boolean)
    public List<Servicio> traerServiciosPorPromocion(boolean enPromocion) {
        List<Servicio> resultado = new ArrayList<>();
        int i = 0;
        int n = lstServicio.size();

        while (i < n) {
            Servicio s = lstServicio.get(i);
            if (s.isEnPromocion() == enPromocion) {
                resultado.add(s);
            }
            i++;
            if (i >= n) break; // doble corte
        }
        return resultado;
    }
	// //retorna una lista de los servicios según la  fecha parámetros
    public List<Servicio> traerServicio(boolean enPromocion, LocalDate dia) {
        List<Servicio> resultado = new ArrayList<>();
        int i = 0;
        int n = lstServicio.size();

        while (i < n) {
            Servicio s = lstServicio.get(i);

            // Solo agregamos si coincide enPromocion
            if (s.isEnPromocion() == enPromocion) {
                // Calculamos el precio final para la fecha
                double precioFinal = s.calcularPrecioFinal(dia);
                // Si quisieras, podrías usar precioFinal para filtrar más, aquí solo se agrega
                resultado.add(s);
            }

            // Doble corte
            i++;
            if (i >= n) break;
        }

        return resultado;
    }
	
	/// agregaciones 
	///
	///
	
   public boolean agregarGastronomia(String codServicio, double porcentajeDescuento,boolean enPromocion, String gastronomia, double precio, int diaSemDesc) throws Exception {
	
	    // Verificar si ya existe un servicio con ese código
       Servicio existente = (Servicio) traerServicioPorCodigo(codServicio);
       
       if (existente != null) {
           throw new Exception("Ya existe un servicio con código: " + codServicio);
       }
       
       // se crea el objeto gastronomia... 
       Gastronomia g = new Gastronomia(codServicio, gastronomia, precio, diaSemDesc, porcentajeDescuento, enPromocion);
      
       lstServicio.add(g);
       
       return true;
	     
   };	
	
   public boolean agregarHospedaje(String codServicio,String hospedaje, double precioPorNoche,double porcentajeDescuento, boolean enPromocion) throws Exception {
	
	   Servicio existente = (Servicio) traerServicioPorCodigo(codServicio);
	   
	   // verifico si es que existe un servicio con el mismo codigo 
	   if (existente != null) {
           throw new Exception("Ya existe un servicio con código: " + codServicio);
       }
	   
	   // creamos el objeto 
	   Hospedaje h = new Hospedaje(codServicio, hospedaje, precioPorNoche, porcentajeDescuento, enPromocion);
	   
	   // lo agregamos a la lista... 
	   lstServicio.add(h); 
	   
	   return true;  
   }
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
