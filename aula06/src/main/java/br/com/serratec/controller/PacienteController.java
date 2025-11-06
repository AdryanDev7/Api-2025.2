package br.com.serratec.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import br.com.serratec.entity.Paciente;
import br.com.serratec.repository.PacienteRepository;

@RestController
@RequestMapping("/pacientes")
public class PacienteController {

    @Autowired
    private PacienteRepository repository;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Paciente inserir(@RequestBody Paciente paciente) {
        return repository.save(paciente);
    }

    @GetMapping
    public List<Paciente> listar() {
        return repository.findAll();
    }
}