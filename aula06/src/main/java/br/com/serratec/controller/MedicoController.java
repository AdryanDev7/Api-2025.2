package br.com.serratec.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import br.com.serratec.entity.Medico;
import br.com.serratec.repository.MedicoRepository;

@RestController
@RequestMapping("/medicos")
public class MedicoController {

    @Autowired
    private MedicoRepository repository;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Medico inserir(@RequestBody Medico medico) {
        return repository.save(medico);
    }

    @GetMapping
    public List<Medico> listar() {
        return repository.findAll();
    }
}