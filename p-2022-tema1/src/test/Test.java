package test;

import java.time.LocalDate;


import modelo.Gastronomia;
import modelo.Hospedaje;
import modelo.Servicio;
import modelo.Sistema;

public class Test {

	public static void main(String[] args) {
		// TODO Esbozo de método generado automáticamente
		
		Sistema sistema = new Sistema();
		
		
		System.out.println("test ------ 1 ");
		try {
			
			sistema.agregarGastronomia("4892",15.0, true,"hamburguesa criolla",180.0,4);
			sistema.agregarGastronomia("489235",15.0, true,"hamburguesa criolla",180.0,4);
			sistema.agregarHospedaje("287282","cabaña 3 personas",1500, 10, true);
			sistema.agregarHospedaje("2872","cabaña 3 personas",1500, 10, true);	
			
			for (Servicio s : sistema.getLstServicio()) {
			    System.out.println(s);
			}

		} catch (Exception e) {
			// TODO Bloque catch generado automáticamente
			e.printStackTrace();
		}
		
		
		System.out.println("test ------ 2 ");
		LocalDate dia = LocalDate.of(2020, 10, 28);
		
		 //También podés calcular precio final de un servicio específico
        Servicio s1 = sistema.traerServicioPorCodigo("489235");
        
        if (s1 != null) {
            double precioFinal = s1.calcularPrecioFinal(dia);
            System.out.println("Precio final de " + s1.getCodServicio() + ": " + precioFinal);
        }
        
        System.out.println("test ------ 3");
        LocalDate dia2 = LocalDate.of(2020, 10, 27);
    
        Servicio s2 = sistema.traerServicioPorCodigo("287282");
        
        if (s2 != null) {
            double precioFinal = s2.calcularPrecioFinal(dia2);
            System.out.println("Precio final de " + s2.getCodServicio() + ": " + precioFinal);
        }
		
        System.out.println("test ------ 4 \n");
		
        
        try {
			sistema.agregarGastronomia("858927",15.0, true,"Milanesa con pure",350.0,3);
		} catch (Exception e) {
			// TODO Bloque catch generado automáticamente
			e.printStackTrace();
		}
		
        
        try {
			sistema.agregarHospedaje("489259","habitacion triple",2200, 10, true);
		} catch (Exception e) {
			// TODO Bloque catch generado automáticamente
			e.printStackTrace();
		}
		
        try {
			sistema.agregarGastronomia("182835",20.0, false,"gaseosa",120.0,3);
		} catch (Exception e) {
			// TODO Bloque catch generado automáticamente
			e.printStackTrace();
		}
		
        try {
			sistema.agregarHospedaje("758972","habitacion simple",1000, 15, false);
		} catch (Exception e) {
			// TODO Bloque catch generado automáticamente
			e.printStackTrace();
		}
	


        System.out.println("test ------ 5 \n");
		
		System.out.println("Servicios en promoción:");
		sistema.traerServiciosPorPromocion(true).forEach(System.out::println);
		
		 System.out.println("test ------ 6 \n");
		System.out.println("\nServicios en promoción con precio final calculado:");
        sistema.traerServicio(true,dia).forEach(System.out::println);
		
		

	}

}
