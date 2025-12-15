package com.livros.estudos.service.impl;
import java.util.List;
import org.springframework.stereotype.Service;
import com.livros.estudos.entity.Livro;
import com.livros.estudos.repository.LivroRepository;
import com.livros.estudos.service.LivroService;

@Service
public class Service_impl implements LivroService{
private LivroRepository livroRepo;
	public Service_impl(LivroRepository livroRepo) {
		super();
		this.livroRepo = livroRepo;
	}
	public List<Livro> listralivro(){
		return livroRepo.findAll();	
		}
	public Livro listaLivroUnico(long id) {
		return livroRepo.findById(id);
	}
	public Livro salvaLivro(Livro livro) {
		return livroRepo.save(livro);
	}
	public Livro atualizarLivro(long id,Livro livroatualizado) {
		Livro livro = this.listaLivroUnico(id);
		livro.setTitulo(livroatualizado.getTitulo());
		return livroRepo.save(livro);
	}
	public void excluirLivro(long id) {
		livroRepo.deleteById(id);
	}
	
}
