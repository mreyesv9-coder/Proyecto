package umg.edu.proyectofinal1.service;

import umg.edu.proyectofinal1.Model.Vehiculo;
import umg.edu.proyectofinal1.repository.VehiculoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VehiculoService {

    @Autowired
    private VehiculoRepository vehiculoRepository;

    public List<Vehiculo> findAll() {
        return vehiculoRepository.findAll();
    }

    public Optional<Vehiculo> findById(Long id) {
        return vehiculoRepository.findById(id);
    }

    public Vehiculo save(Vehiculo vehiculo) {
        return (Vehiculo) vehiculoRepository.save(vehiculo);
    }

    public void deleteById(Long id) {
        vehiculoRepository.deleteById(id);
    }
    public List<Vehiculo> findAvailableVehicles() {
        return vehiculoRepository.findByDisponibleTrue();
    }

    public List<Object[]> getReporteUtilizacion() {
        return vehiculoRepository.getUtilizacionVehiculos();
}
}