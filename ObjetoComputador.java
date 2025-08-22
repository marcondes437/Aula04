package aula04;

public class ObjetoComputador {

	    public static void main(String[] args) {
	        Computador pc1 = new Computador("Dell", "Intel i7", 16);
	        Computador pc2 = new Computador("HP", "AMD Ryzen", 8);
	        
	        pc1.mostrarInfo();
	        pc1.ligar();
	        pc1.executarPrograma();
	        pc1.desligar();
	        
	        System.out.println();
	        
	        pc2.mostrarInfo();
	        pc2.executarPrograma(); 
	        pc2.ligar();
	        pc2.executarPrograma();
	    }
	}

