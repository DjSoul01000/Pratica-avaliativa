package peformaceGO01;

public class ProdutoTipo extends Produto {

	
	private String produtoTipo;
	
	public ProdutoTipo( int id,String nome, String produtoTipo) {
		super(id,nome);
		this.produtoTipo = produtoTipo;
	}

	public String getProdutoTipo() {
		return produtoTipo;
	}

	public void setProdutoTipo(String produtoTipo) {
		this.produtoTipo = produtoTipo;
	}
	public void visualizar() {
		
		System.out.printf("\nID: "+getId());
		System.out.printf("\nNome: "+getNome());		
		System.out.printf("\nTipo: "+getProdutoTipo());


	}
	
	
}
