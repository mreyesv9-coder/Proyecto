package umg.edu.proyectofinal1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ContratoRepository<Contrato> extends JpaRepository<Contrato, Long> {

    // Encuentra un contrato por su número único
    Optional<Contrato> findByNumeroContrato(String numeroContrato);

    // Encuentra contratos activos (donde la fechaFinReal es NULL y el estado es 'ACTIVO')
    List<Contrato> findByEstado(String estado);
}