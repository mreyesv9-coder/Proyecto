package umg.edu.proyectofinal1.service;

import umg.edu.proyectofinal1.repository.PagoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class PagoService<Pago> {

    private final PagoRepository pagoRepository;

    // ✅ CORRECTO: Usar constructor injection en lugar de field injection
    @Autowired
    public PagoService(PagoRepository pagoRepository) {
        this.pagoRepository = pagoRepository;
    }

    public List<Pago> findAll() {
        return pagoRepository.findAll();
    }

    public Optional<Pago> findById(Long id) {
        return pagoRepository.findById(id);
    }

    public Pago save(Pago pago) {
        return (Pago) pagoRepository.save(pago);
    }

    public void deleteById(Long id) {
        pagoRepository.deleteById(id);
    }

    public Double getReporteIngresos(LocalDate inicio, LocalDate fin) {
        // ✅ Asegúrate que este método EXISTA en PagoRepository
        Double total = pagoRepository.sumMontoByFechaBetween(inicio, fin);
        return total != null ? total : 0.0;
    }
}