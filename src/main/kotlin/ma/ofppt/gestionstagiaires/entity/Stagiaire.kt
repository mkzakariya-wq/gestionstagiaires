package ma.ofppt.gestionstagiaires.entity

import jakarta.persistence.*
import com.fasterxml.jackson.annotation.JsonIgnore
import java.time.LocalDate

@Entity
class Stagiaire(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,
    var nom: String = "",
    var prenom: String = "",
    var email: String = "",
    var telephone: String = "",
    var dateNaissance: LocalDate,

    @ManyToOne
    @JoinColumn(name = "groupe_id")
    var groupe: Groupe? = null,

    @OneToMany(mappedBy = "stagiaire")
    @JsonIgnore
    var notes: MutableList<Note> = mutableListOf()
)
