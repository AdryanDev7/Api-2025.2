package br.com.serratec.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import br.com.serratec.entity.Servico;
import br.com.serratec.repository.ServicoRepository;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/servicos")
public class ServicoController {

	@Autowired // da acesso ao repositorio
	private ServicoRepository repository;

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public @Valid Servico inserir(@Valid @RequestBody Servico servico) {
		return repository.save(servico);
	}

	@GetMapping
	public List<Servico> listar() {
		return repository.findAll();
	}
	
	@GetMapping("{id}")
	public ResponseEntity<Servico> buscar(@PathVariable Long id){
		Optional<Servico> manutencao = repository.findById(id);
		if(manutencao.isPresent()) {
			return ResponseEntity.ok(manutencao.get());
		}
		return ResponseEntity.notFound().build();
	}
}
