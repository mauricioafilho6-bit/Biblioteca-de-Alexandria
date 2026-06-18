import java.util.ArrayList;

public class Biblioteca {

   private ArrayList<Livro> livros;
   private ArrayList<Usuario> usuarios;
   private ArrayList<Emprestimo> emprestimos;
   private int proxCodigoEmprestimo;

   public Biblioteca() {
       livros = new ArrayList<>();
       usuarios = new ArrayList<>();
       emprestimos = new ArrayList<>();
       proxCodigoEmprestimo = 1;
   }

   public void adicionarLivro(Livro livro) {
       livros.add(livro);
   }

   public boolean removerLivro(int codigo) {
       return livros.removeIf(l -> l.getCodigo() == codigo);
   }

   public ArrayList<Livro> getLivros() {
       return livros;
   }

   public ArrayList<Livro> pesquisarPorTitulo(String titulo) {
       ArrayList<Livro> resultado = new ArrayList<>();
       for (Livro l : livros) {
           if (l.getTitulo().toLowerCase().contains(titulo.toLowerCase())) {
               resultado.add(l);
           }
       }
       return resultado;
   }

   public int getQuantidadeLivros() {
       return livros.size();
   }

   public void adicionarUsuario(Usuario usuario) {
       usuarios.add(usuario);
   }

   public ArrayList<Usuario> getUsuarios() {
       return usuarios;
   }

   public int getQuantidadeUsuarios() {
       return usuarios.size();
   }

   public String emprestarLivro(Livro livro, Usuario usuario) {
       for (Emprestimo e : emprestimos) {
           if (e.getLivro().getCodigo() == livro.getCodigo()) {
               return "Livro ja esta emprestado.";
           }
       }
       emprestimos.add(new Emprestimo(proxCodigoEmprestimo++, livro, usuario));
       return "Emprestimo realizado com sucesso!";
   }

   public boolean devolverLivro(int codigoLivro) {
       return emprestimos.removeIf(e -> e.getLivro().getCodigo() == codigoLivro);
   }

   public ArrayList<Emprestimo> getEmprestimos() {
       return emprestimos;
   }

   public Livro buscarLivroPorCodigo(int codigo) {
       for (Livro l : livros) {
           if (l.getCodigo() == codigo) return l;
       }
       return null;
   }

   public Usuario buscarUsuarioPorCodigo(int codigo) {
       for (Usuario u : usuarios) {
           if (u.getCodigo() == codigo) return u;
       }
       return null;
   }

   public boolean isLivroEmprestado(int codigoLivro) {
       for (Emprestimo e : emprestimos) {
           if (e.getLivro().getCodigo() == codigoLivro) return true;
       }
       return false;
   }
}
