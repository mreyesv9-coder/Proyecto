package umg.edu.proyectofinal1.Model;
import jakarta.persistence.*;
import lombok.Data;
import java.io.Serializable;

@Entity
@Data // Genera Getters, Setters, toString, equals, hashCode (Si usas Lombok)
@Table(name = "clientes")
public class Cliente implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(nullable = false, unique = true, length = 20)
    private String nit; // O DNI/CUI/Identificación

    @Column(length = 255)
    private String direccion;

    @Column(length = 20)
    private String telefono;

    @Column(nullable = false, unique = true, length = 100)
    private String email;

    // Constructor, Getters y Setters se generan con @Data (o se escriben manualmente)
}