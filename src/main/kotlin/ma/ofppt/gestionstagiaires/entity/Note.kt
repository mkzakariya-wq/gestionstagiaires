package ma.ofppt.gestionstagiaires.entity

import jakarta.persistence.*
import com.fasterxml.jackson.annotation.JsonIgnore

@Entity
class Note(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,
    var valeur: Double = 0.0,

    @ManyToOne
    @JoinColumn(name = "stagiaire_id")
    var stagiaire: Stagiaire? = null,

    @ManyToOne
    @JoinColumn(name = "evaluation_id")
    var evaluation: Evaluation? = null
)
