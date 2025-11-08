package umg.edu.proyectofinal1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReservaRepository<Reserva> extends JpaRepository<Reserva, Long> {

    // Encuentra reservas por el estado (ej: PENDIENTE, CONFIRMADA)
    List<Reserva> findByEstado(String estado);

    // Encuentra reservas hechas por un cliente específico
    List<Reserva> findByClienteId(Long clienteId);
}