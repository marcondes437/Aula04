package aula04;

public class Usuario {
	 private int id;
	    private String nome;
	    private int password;
	    private String permissao;
	    private String usuario;

	    
	    public Usuario(int id, String nome, int password, String permissao, String usuario) {
	        this.id = id;
	        this.nome = nome;
	        this.password = password;
	        this.permissao = permissao;
	        this.usuario = usuario;
	    }

	    // Getters
	    public int getId() {
	        return id;
	    }

	    public String getNome() {
	        return nome;
	    }

	    public int getPassword() {
	        return password;
	    }

	    public String getPermissao() {
	        return permissao;
	    }

	    public String getUsuario() {
	        return usuario;
	    }

	    // Setters
	    public void setId(int id) {
	        this.id = id;
	    }

	    public void setNome(String nome) {
	        this.nome = nome;
	    }

	    public void setPassword(int password) {
	        this.password = password;
	    }

	    public void setPermissao(String permissao) {
	        this.permissao = permissao;
	    }

	    public void setUsuario(String usuario) {
	        this.usuario = usuario;
	    }

	  
	    public void mostrarInfo() {
	        System.out.println("ID: " + id);
	        System.out.println("Nome: " + nome);
	        System.out.println("Usuario: " + usuario);
	        System.out.println("Permissao: " + permissao);
	    }
	}


