package umg.edu.proyectofinal1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VehiculoRepository<Vehiculo> extends JpaRepository<Vehiculo, Long> {

    // Método para el Reporte: Utilización por Vehículo
    // Cuenta cuántas veces se ha reservado un vehículo, ordenado del más reservado al menos.
    @Query("SELECT v.placa, v.marca, v.modelo, COUNT(r) FROM Vehiculo v JOIN Reserva r ON v.id = r.vehiculo.id GROUP BY v.id, v.placa, v.marca, v.modelo ORDER BY COUNT(r) DESC")
    List<Object[]> getUtilizacionVehiculos();

    // Método para encontrar vehículos disponibles (útil para la lógica de negocio)
    List<Vehiculo> findByDisponibleTrue();
}