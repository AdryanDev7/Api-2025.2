package br.com.serratec.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import br.com.serratec.entity.Procedimentos;
import br.com.serratec.repository.ProcedimentosRepository;

@RestController
@RequestMapping("/procedimentos")
public class ProcedimentosController {

    @Autowired
    private ProcedimentosRepository repository;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Procedimentos inserir(@RequestBody Procedimentos procedimentos) {
        return repository.save(procedimentos);
    }

    @GetMapping
    public List<Procedimentos> listar() {
        return repository.findAll();
    }
}