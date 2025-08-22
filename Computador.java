package aula04;

public class Computador {
	
	  
	    private String marca;
	    private String processador;
	    private int memoriaRAM;
	    private boolean ligado;
	    
	   
	    public Computador(String marca, String processador, int memoriaRAM) {
	        this.marca = marca;
	        this.processador = processador;
	        this.memoriaRAM = memoriaRAM;
	        this.ligado = false;
	    }
	    
	    // Getters e Setters
	    public String getMarca() { return marca; }
	    public void setMarca(String marca) { this.marca = marca; }
	    
	    public String getProcessador() { return processador; }
	    public void setProcessador(String processador) { this.processador = processador; }
	    
	    public int getMemoriaRAM() { return memoriaRAM; }
	    public void setMemoriaRAM(int memoriaRAM) { this.memoriaRAM = memoriaRAM; }
	    
	    public boolean isLigado() { return ligado; }
	    
	
	    public void ligar() {
	        ligado = true;
	        System.out.println("Computador " + marca + " ligado!");
	    }
	    
	    public void desligar() {
	        ligado = false;
	        System.out.println("Computador " + marca + " desligado!");
	    }
	    
	    public void mostrarInfo() {
	        System.out.println("PC: " + marca + ", " + processador + ", " + memoriaRAM + "GB RAM, Status: " + (ligado ? "Ligado" : "Desligado"));
	    }
	    
	    public void executarPrograma() {
	        if (ligado) {
	            System.out.println("Executando programa no " + marca);
	        } else {
	            System.out.println("Ligue o computador primeiro!");
	        }
	    }
	}


