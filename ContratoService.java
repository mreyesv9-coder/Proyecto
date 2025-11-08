package umg.edu.proyectofinal1.service;
import umg.edu.proyectofinal1.Model.Contrato;
import umg.edu.proyectofinal1.repository.ContratoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ContratoService {

    @Autowired
    private ContratoRepository contratoRepository;

    public List<Contrato> findAll() {
        return contratoRepository.findAll();
    }

    public Optional<Contrato> findById(Long id) {
        return contratoRepository.findById(id);
    }

    public Contrato save(Contrato contrato) {
        return (Contrato) contratoRepository.save(contrato);
    }

    public void deleteById(Long id) {
        contratoRepository.deleteById(id);
    }

    public List<Contrato> findActiveContracts() {
        return contratoRepository.findByEstado("ACTIVO");
}
}