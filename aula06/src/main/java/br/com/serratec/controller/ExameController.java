package br.com.serratec.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import br.com.serratec.entity.Exame;
import br.com.serratec.repository.ExameRepository;

@RestController
@RequestMapping("/exames")
public class ExameController {

    @Autowired
    private ExameRepository repository;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Exame inserir(@RequestBody Exame exame) {
        return repository.save(exame);
    }

    @GetMapping
    public List<Exame> listar() {
        return repository.findAll();
    }
}