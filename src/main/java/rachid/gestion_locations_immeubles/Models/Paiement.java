package rachid.gestion_locations_immeubles.Models;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "paiements")
@Data
public class Paiement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate datePaiement;
    private double montant;

    @Enumerated(EnumType.STRING)
    private StatutPaiement statut;


    @ManyToOne
    @JoinColumn(name = "contrat_id")
    private ContratLocation contrat;

}
