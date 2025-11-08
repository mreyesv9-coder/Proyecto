package umg.edu.proyectofinal1.controller;

import umg.edu.proyectofinal1.Model.Vehiculo;
import umg.edu.proyectofinal1.service.VehiculoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/vehiculos")
public class VehiculoController {

    @Autowired
    private VehiculoService vehiculoService;

    @GetMapping
    public ResponseEntity<List<Vehiculo>> getAllVehiculos() {
        List<Vehiculo> vehiculos = vehiculoService.findAll();
        return new ResponseEntity<>(vehiculos, HttpStatus.OK);
    }
    @GetMapping("/disponibles")
    public ResponseEntity<List<Vehiculo>> getAvailableVehiculos() {
        List<Vehiculo> vehiculos = vehiculoService.findAvailableVehicles();
        return new ResponseEntity<>(vehiculos, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Vehiculo> getVehiculoById(@PathVariable Long id) {
        return (ResponseEntity<Vehiculo>) vehiculoService.findById(id)
                .map(vehiculo -> new ResponseEntity<>(vehiculo, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PostMapping
    public ResponseEntity<Vehiculo> createVehiculo(@RequestBody Vehiculo vehiculo) {
        Vehiculo nuevoVehiculo = (Vehiculo) vehiculoService.save(vehiculo);
        return new ResponseEntity<>(nuevoVehiculo, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Vehiculo> updateVehiculo(@PathVariable Long id, @RequestBody Vehiculo vehiculoDetails) {
        return vehiculoService.findById(id)
                .map(vehiculoExistente -> {
                    vehiculoExistente.setMarca(vehiculoDetails.getMarca());
                    vehiculoExistente.setModelo(vehiculoDetails.getModelo());
                    vehiculoExistente.setTarifaDiaria(vehiculoDetails.getTarifaDiaria());
                    vehiculoExistente.setDisponible(vehiculoDetails.getDisponible());

                    Vehiculo actualizado = (Vehiculo) vehiculoService.save(vehiculoExistente);
                    return new ResponseEntity<>(actualizado, HttpStatus.OK);}).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVehiculo(@PathVariable Long id) {
        if (vehiculoService.findById(id).isPresent()) {
            vehiculoService.deleteById(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping("/reportes/utilizacion")
    public ResponseEntity<List<Object[]>> getReporteUtilizacion() {
        List<Object[]> reporte = vehiculoService.getReporteUtilizacion();
        return new ResponseEntity<>(reporte, HttpStatus.OK);
}
}