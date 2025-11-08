package umg.edu.proyectofinal1.controller;

import umg.edu.proyectofinal1.Model.Contrato;
import umg.edu.proyectofinal1.service.ContratoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/contratos")
public class ContratoController {

    @Autowired
    public ContratoService contratoService;

    @GetMapping
    public ResponseEntity<List<Contrato>> getAllContratos() {
        List<Contrato> contratos = contratoService.findAll();
        return new ResponseEntity<>(contratos, HttpStatus.OK);
    }

    @GetMapping("/activos")
    public ResponseEntity<List<Contrato>> getActiveContracts() {
        List<Contrato> contratos = contratoService.findActiveContracts();
        return new ResponseEntity<>(contratos, HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Contrato> getContratoById(@PathVariable Long id) {
        return contratoService.findById(id)
                .map(contrato -> new ResponseEntity<>(contrato, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PostMapping
    public ResponseEntity<Contrato> createContrato(@RequestBody Contrato contrato) {
        Contrato nuevoContrato = contratoService.save(contrato);
        return new ResponseEntity<>(nuevoContrato, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Contrato> updateContrato(@PathVariable Long id, @RequestBody Contrato contratoDetails) {
        return contratoService.findById(id)
                .map(contratoExistente -> {
                    contratoExistente.setFechaFinReal(contratoDetails.getFechaFinReal());
                    contratoExistente.setCostoFinal(contratoDetails.getCostoFinal());
                    contratoExistente.setEstado(contratoDetails.getEstado());

                    Contrato actualizado = contratoService.save(contratoExistente);
                    return new ResponseEntity<>(actualizado, HttpStatus.OK);
                })
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteContrato(@PathVariable Long id) {
        if (contratoService.findById(id).isPresent()) {
            contratoService.deleteById(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
}
}