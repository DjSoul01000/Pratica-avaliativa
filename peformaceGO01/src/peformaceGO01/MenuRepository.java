package peformaceGO01;

public interface MenuRepository {
	
	public void listarProdutosTodos();
	public void listarProdutoID(int produto);
	public void cadastrar(Produto produto);
	public void atualizar(Produto produto);
	public void deletar(int numero);


	

}
