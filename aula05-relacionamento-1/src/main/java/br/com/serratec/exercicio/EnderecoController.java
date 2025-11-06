package br.com.serratec.exercicio;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/enderecos")
public class EnderecoController {
	
	@Autowired
	private EnderecoRepository repository;
	
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED) // precisa do valid pq valida o que vem do postman
	public @Valid Endereco inserir(@Valid @RequestBody Endereco Endereco) {
		return repository.save(Endereco);
	}
	
	@GetMapping
	public List<Endereco> listar(){ //não precisa pq ele envia o que possui
		return repository.findAll();
	}
}
