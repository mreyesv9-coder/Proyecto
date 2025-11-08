package umg.edu.proyectofinal1.Model;

import jakarta.persistence.*;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDate;

@Entity
@Data
@Table(name = "pagos")
public class Pago implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    // Relación Muchos a Uno: Varios pagos pueden pertenecer a un mismo Contrato
    @ManyToOne
    @JoinColumn(name = "contrato_id", nullable = false)
    public Pago contrato;

    @Column(nullable = false)
    public LocalDate fechaPago;

    @Column(nullable = false)
    public Double monto;

    @Column(nullable = false, length = 50)
    public String metodoPago; // EJ: TARJETA, EFECTIVO, TRANSFERENCIA

    @Column(length = 100)
    public String referenciaTransaccion; // Número de cheque, autorización de tarjeta, etc.

}