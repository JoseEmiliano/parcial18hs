package ar.com.unpaz.repo;

	import java.io.BufferedReader;
	import java.io.File;
	import java.io.FileNotFoundException;
	import java.io.FileReader;
	import java.io.IOException;
	import java.util.ArrayList;
	import java.util.List;

	import ar.com.unpaz.model.CuentaCorriente;


	public class LecturaArchivo {

		public List<CuentaCorriente> leerArchivo(){
			//crear una lista 
			List<CuentaCorriente> cuentasCorrientes = new ArrayList<CuentaCorriente>();
			// primero crear un objeto de tipo File
			File sFile = new File("fileCuentas.txt");
			try {
				//segundo paso +  controlar con la exception
				FileReader  sFileReader  = new FileReader(sFile);
				BufferedReader  buffer = new BufferedReader(sFileReader);
				String linea = "";
				while((linea =  buffer.readLine())!= null) {
				     String [] array = linea.split(";");
				     CuentaCorriente  cc = new CuentaCorriente();
				     cc.setTitular(array[0]);
				     cc.setNumeroCuenta(array[1]);
				     cc.setSaldo(array[2]);
				     cc.setDescubierto(array[3]);
				     cuentasCorrientes.add(cc);
				}
				
			} catch (Exception e) {
				e.printStackTrace();
			}
			return cuentasCorrientes;
		}	
		
		
	}
}
