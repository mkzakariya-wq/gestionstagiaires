package ma.ofppt.gestionstagiaires.entity

import jakarta.persistence.*
import com.fasterxml.jackson.annotation.JsonIgnore

@Entity
class Groupe(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,
    var nom: String = "",
    var anneeFormation: String = "",

    @ManyToOne
    @JoinColumn(name = "filiere_id")
    @JsonIgnore
    var filiere: Filiere? = null,

    @OneToMany(mappedBy = "groupe")
    var stagiaires: MutableList<Stagiaire> = mutableListOf()
)
