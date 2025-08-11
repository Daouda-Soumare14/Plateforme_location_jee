package rachid.gestion_locations_immeubles.Models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "unites_location")
@Data
public class UniteLocation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String numero;
    private int pieces;
    private double superficie;
    private double loyer;

    @ManyToOne
    @JoinColumn(name = "immeuble_id")
    private Immeuble immeuble;


}
