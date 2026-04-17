package com.maxwell.helloworld.controllers;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.maxwell.helloworld.entities.Produto;
import com.maxwell.helloworld.exceptions.InvalidParamsException;
import com.maxwell.helloworld.exceptions.ResourceNotFoundException;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

	private ArrayList<Produto> database;

	public ProdutoController() {
		database = new ArrayList<>() {{
				add(new Produto(1, "Computador", 1500.0));
				add(new Produto(2, "Mouse", 50.0));
				add(new Produto(3, "Teclado", 100.0));
				add(new Produto(4, "Monitor", 500.0));
				add(new Produto(5, "Impressora", 350.0));
				}};
			}
	
	@GetMapping
	public ResponseEntity<List<Produto>> findAll(){
		return ResponseEntity.ok().body(database);
	}

	@GetMapping("/sort")
	public ResponseEntity<List<Produto>> sortByPrice(@RequestParam(required = false) String order) {
		if (order == null) {
			return ResponseEntity.ok().body(database);
		} else if (order.equals("asc")) {
			List<Produto> resultado = database.stream()
											.sorted(Comparator.comparing(Produto::getPreco))
											.toList();
			return ResponseEntity.ok().body(resultado);
		} else if (order.equals("desc")) {
			List<Produto> resultado = database.stream()
											.sorted(Comparator.comparing(Produto::getPreco)
											.reversed())
											.toList();
			return ResponseEntity.ok().body(resultado);
		}else {
			throw new InvalidParamsException("Parâmetros inválidos. Consulte a documentação.");
		}
	}

	@GetMapping("/{id}")
	public ResponseEntity<Produto> findById(@PathVariable int id){
		Produto produto = database.stream()
						.filter(p -> p.getId() == id)
						.findFirst()
						.orElseThrow(() -> new ResourceNotFoundException("id não existente"));
		return ResponseEntity.ok(produto);
	}

	@PostMapping
	public ResponseEntity<Produto>insertProduct(@RequestBody Produto p) {
		database.add(p);
		System.out.println("Produto adicionado com sucesso!");
		return ResponseEntity.ok(p);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Produto> updateProduct(@PathVariable Integer id, @RequestBody Produto atualizado) {
		Produto produto = database.stream().filter(p -> p.getId() == id).findFirst().orElse(null);
		produto.setNome(atualizado.getNome());
		produto.setPreco(atualizado.getPreco());
		return ResponseEntity.ok().body(produto);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteById(@PathVariable Integer id) {
		Produto produto = database.stream().filter(p -> p.getId() == id).findFirst().orElse(null);
		database.remove(produto);
		return ResponseEntity.noContent().build();
	}
}
