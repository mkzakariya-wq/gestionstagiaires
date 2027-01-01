package ma.ofppt.gestionstagiaires.entity

import jakarta.persistence.*
import com.fasterxml.jackson.annotation.JsonIgnore

@Entity
class Module(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,
    var nom: String = "",
    var coefficient: Double = 1.0,
    var volumeHoraire: Int = 0,

    @ManyToOne
    @JoinColumn(name = "filiere_id")
    var filiere: Filiere? = null,

    @OneToMany(mappedBy = "module")
    @JsonIgnore
    var evaluations: MutableList<Evaluation> = mutableListOf()
)
