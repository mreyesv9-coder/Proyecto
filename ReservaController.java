package umg.edu.proyectofinal1.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/reservas")
public class ReservaController<Reserva> {

    @Autowired
    public ReservaController reservaService;

    // 1. GET: Obtener todas las reservas
    @GetMapping // GET /api/v1/reservas
    public ResponseEntity<List<Reserva>> getAllReservas() {
        List<Reserva> reservas = reservaService.findAll();
        return new ResponseEntity<>(reservas, HttpStatus.OK);
    }
    // 2. GET: Obtener reservas pendientes
    @GetMapping("/pendientes") // GET /api/v1/reservas/pendientes
    public ResponseEntity<List<Reserva>> getPendingReservas() {
        List<Reserva> reservas = reservaService.findPendingReservas();
        return new ResponseEntity<>(reservas, HttpStatus.OK);
    }

    // 3. GET: Obtener reserva por ID
    @GetMapping("/{id}") // GET /api/v1/reservas/{id}
    public ResponseEntity<Reserva> getReservaById(@PathVariable Long id) {
        return reservaService.findById(id)
                .map(reserva -> new ResponseEntity<>(reserva, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // 4. POST: Crear una nueva reserva
    @PostMapping // POST /api/v1/reservas
    public ResponseEntity<Reserva> createReserva(@RequestBody Reserva reserva) {
        // En un escenario real, aquí se verifica disponibilidad antes de guardar.
        Reserva nuevaReserva = reservaService.save(reserva);
        return new ResponseEntity<>(nuevaReserva, HttpStatus.CREATED);
    }

    // 5. PUT: Actualizar una reserva existente (ej. cambiar fechas)
    @PutMapping("/{id}") // PUT /api/v1/reservas/{id}
    public ResponseEntity<Reserva> updateReserva(@PathVariable Long id, @RequestBody Reserva reservaDetails) {
        return reservaService.findById(id)
                .map(reservaExistente -> {
                    reservaExistente.setFechaInicio(reservaDetails.getFechaInicio());
                    reservaExistente.setFechaFin(reservaDetails.getFechaFin());
                    reservaExistente.setEstado(reservaDetails.getEstado());

                    Reserva actualizado = reservaService.save(reservaExistente);
                    return new ResponseEntity<>(actualizado, HttpStatus.OK);
                })
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // 6. DELETE: Eliminar una reserva
    @DeleteMapping("/{id}") // DELETE /api/v1/reservas/{id}
    public ResponseEntity<Void> deleteReserva(@PathVariable Long id) {
        if (reservaService.findById(id).isPresent()) {
            reservaService.deleteById(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
}

    private static class ReservaService {
    }
}