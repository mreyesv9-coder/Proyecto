package umg.edu.proyectofinal1.Model;
import jakarta.persistence.*;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDate;

@Entity
@Data
@Table(name = "contratos")
public class Contrato implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(nullable = false, unique = true)
    public String numeroContrato; // Un identificador único del contrato

    // Relación Uno a Uno: Un contrato formaliza una única Reserva
    // Usamos EAGER para cargar la reserva inmediatamente, ya que es clave.
    @OneToOne
    @JoinColumn(name = "reserva_id", nullable = false)
    public umg.edu.proyectofinal1.Model.Reserva reserva;

    // Relación Muchos a Uno: El cliente principal del Contrato
    @ManyToOne
    @JoinColumn(name = "cliente_id", nullable = false)
    public Cliente cliente;

    @Column(nullable = false)
    public LocalDate fechaInicioReal; // Fecha en que se entregó el vehículo

    @Column(nullable = false)
    public LocalDate fechaFinPrevista; // La fecha de devolución original

    public LocalDate fechaFinReal; // Fecha real de devolución (puede ser NULL)

    @Column(nullable = false)
    public Double costoTotalEstimado;

    public Double costoFinal; // Costo final ajustado por retrasos, etc. (puede ser NULL)

    @Column(length = 20)
    public String estado = "ACTIVO"; // ACTIVO, FINALIZADO, CANCELADO
// Nota: La relación con Vehículo viene a través de la entidad Reserva
}