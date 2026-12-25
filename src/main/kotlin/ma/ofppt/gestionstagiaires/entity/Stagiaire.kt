package ma.ofppt.gestionstagiaires.entity

import jakarta.persistence.*
import com.fasterxml.jackson.annotation.JsonIgnore

@Entity
class Stagiaire(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,
    var nom: String = "",
    var prenom: String = "",
    var email: String = "",
    var telephone: String = "",
    var dateNaissance: String = "",

    @ManyToOne
    @JoinColumn(name = "groupe_id")
    @JsonIgnore
    var groupe: Groupe? = null,

    @OneToMany(mappedBy = "stagiaire")
    var notes: MutableList<Note> = mutableListOf()
)
