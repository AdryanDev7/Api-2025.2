package br.com.serratec.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.serratec.entity.Consulta;
import br.com.serratec.repository.ConsultaRepository;

@RestController
@RequestMapping("/consultas")
public class ConsultaController {

    @Autowired
    private ConsultaRepository repository;

    @GetMapping("/{id}")
    public ResponseEntity<Consulta> buscarConsultaComProcedimentos(@PathVariable Long id) {
        Optional<Consulta> consulta = repository.findById(id);

        if (consulta.isPresent()) {
            return ResponseEntity.ok(consulta.get());
        }
        return ResponseEntity.notFound().build();
    }
}