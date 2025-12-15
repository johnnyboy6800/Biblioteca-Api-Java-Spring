package com.livros.estudos.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.livros.estudos.entity.Livro;
import com.livros.estudos.service.LivroService;


@RestController

public class Controller {
	@Autowired
	LivroService livroService;
	public Controller(LivroService livroService) {
		super();
		this.livroService = livroService;
	}
	@GetMapping("/livros")
	public List<Livro> listaLivros(){
		return livroService.listralivro();
	}
	
	@GetMapping("/livros/{id}")
	public Livro getLivroId(@PathVariable(value = "id")long id) {
		return livroService.listaLivroUnico(id);
	}
	@PostMapping("/livros")
	public Livro salvarLivro(@RequestBody @Validated Livro livro) {
		return livroService.salvaLivro(livro);
	}
	@PutMapping("/livros/{id}")
	public Livro atualizarLivro(@PathVariable(value = "id") long id, @RequestBody @Validated Livro livro) {
		return livroService.atualizarLivro(id, livro);
	}
	@DeleteMapping("/livros/{id}")
	public void removerLivro(@PathVariable(value = "id") long id) {
		livroService.excluirLivro(id);
	}
}
