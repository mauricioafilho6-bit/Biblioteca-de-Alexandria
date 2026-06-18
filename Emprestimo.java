public class Emprestimo {

    private int codigo;
    private Livro livro;
    private Usuario usuario;

    public Emprestimo(int codigo, Livro livro, Usuario usuario) {
        this.codigo = codigo;
        this.livro = livro;
        this.usuario = usuario;
    }

    public int getCodigo() { return codigo; }

    public Livro getLivro() { return livro; }

    public Usuario getUsuario() { return usuario; }

    @Override
    public String toString() {
        return codigo + " - Livro: " + livro.getTitulo() +
               " | Usuario: " + usuario.getNome();
    }
}
