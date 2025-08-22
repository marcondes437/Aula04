package aula04;

public class Cadeira {
	
	    
	 private String material;
	    private String cor;

	    
	    public Cadeira(String material, String cor) {
	        this.material = material;
	        this.cor = cor;
	    }

	    
	    public String getMaterial() { 
	        return material; 
	    }
	    
	    public String getCor() { 
	        return cor; 
	    }

	 
	    public void setMaterial(String material) { 
	        this.material = material; 
	    }
	    
	    public void setCor(String cor) { 
	        this.cor = cor; 
	    }

	
	    public void sentar() {
	        System.out.println("Sentando na cadeira.");
	    }

	    public void levantar() {
	        System.out.println("Levantando da cadeira.");
	    }

	    public void mostrarInfo() {
	        System.out.println("Cadeira " + material + " " + cor);
	    }
	}