package controller;

import model.OrdemServico;
import repository.OrdemServicoRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ordens-servico")
public class OrdemServicoController {

    @Autowired
    private OrdemServicoRepository repository;

    @GetMapping
    public List<OrdemServico> listar() {
        return repository.findAll();
    }

    @PostMapping
    public OrdemServico salvar(@Valid @RequestBody OrdemServico ordemServico) {
        return repository.save(ordemServico);
    }
}