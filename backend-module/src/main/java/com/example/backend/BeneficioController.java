package com.example.backend;

import com.example.ejb.Beneficio;
import com.example.ejb.BeneficioEjbService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/beneficios")
@CrossOrigin(origins = "*")
@Tag(name = "Benefícios", description = "API para gestão de benefícios e operações de transferência")
public class BeneficioController {

    private final BeneficioRepository repository;
    private final BeneficioEjbService ejbService;

    public BeneficioController(BeneficioRepository repository, BeneficioEjbService ejbService) {
        this.repository = repository;
        this.ejbService = ejbService;
    }

    @GetMapping
    @Operation(summary = "Lista todos os benefícios", description = "Retorna a lista completa de benefícios cadastrados no banco H2")
    public List<Beneficio> listarTodos() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca um benefício por ID")
    public ResponseEntity<Beneficio> buscarPorId(@PathVariable Long id) {
        return repository.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Cria um novo benefício")
    public Beneficio criar(@RequestBody Beneficio beneficio) {
        beneficio.setId(null); 
        return repository.save(beneficio);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza um benefício existente")
    public ResponseEntity<Beneficio> atualizar(@PathVariable Long id, @RequestBody Beneficio beneficio) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        beneficio.setId(id);
        return ResponseEntity.ok(repository.save(beneficio));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Remove um benefício")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/transferencia")
    @Transactional
    @Operation(summary = "Realiza transferência entre benefícios", 
               description = "Executa a lógica de negócio no EJB com validação de saldo e controle de concorrência")
    public ResponseEntity<String> transferir(@RequestBody TransferenciaDTO dto) {
        try {
            ejbService.transfer(dto.fromId(), dto.toId(), dto.amount());
            return ResponseEntity.ok("Transferência realizada com sucesso.");
        } catch (IllegalArgumentException | IllegalStateException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Erro ao processar a transferência.");
        }
    }
}