package aula04;

public class CadeiraObjeto {
	 public static void main(String[] args) {
	        Cadeira cadeira = new Cadeira("Madeira", "Marrom");
	        
	        cadeira.mostrarInfo();
	        cadeira.sentar();
	        cadeira.levantar();
	    }
	}