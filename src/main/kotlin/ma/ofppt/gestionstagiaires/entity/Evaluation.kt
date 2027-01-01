package ma.ofppt.gestionstagiaires.entity

import jakarta.persistence.*
import java.time.LocalDate
import com.fasterxml.jackson.annotation.JsonIgnore

@Entity
class Evaluation(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,
    var type: String = "",
    var date: LocalDate ,

    @ManyToOne
    @JoinColumn(name = "module_id")
    var module: Module? = null,

    @OneToMany(mappedBy = "evaluation")
    @JsonIgnore
    var notes: MutableList<Note> = mutableListOf()
)
