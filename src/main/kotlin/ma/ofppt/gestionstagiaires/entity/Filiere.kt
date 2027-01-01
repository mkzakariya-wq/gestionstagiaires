package ma.ofppt.gestionstagiaires.entity

import jakarta.persistence.*
import com.fasterxml.jackson.annotation.JsonIgnore

@Entity
class Filiere(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,
    var nom: String = "",
    var description: String = "",

    @OneToMany(mappedBy = "filiere")
    @JsonIgnore
    var groupes: MutableList<Groupe> = mutableListOf(),
    @OneToMany(mappedBy = "filiere")
    @JsonIgnore
    var modules: MutableList<Module> = mutableListOf()
)
