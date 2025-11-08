package umg.edu.proyectofinal1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface PagoRepository<Pago> extends JpaRepository<Pago, Long> {

    // ✅ MÉTODO CORREGIDO
    @Query("SELECT SUM(p.monto) FROM Pago p WHERE p.fecha BETWEEN :fechaInicio AND :fechaFin")
    Double sumMontoByFechaBetween(@Param("fechaInicio") LocalDate fechaInicio,
                                  @Param("fechaFin") LocalDate fechaFin);

    // Métodos adicionales si los necesitas
    List<Pago> findByContratoId(Long contratoId);
}