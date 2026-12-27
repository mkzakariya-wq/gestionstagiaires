package ma.ofppt.gestionstagiaires.repository

import ma.ofppt.gestionstagiaires.entity.Filiere
import org.springframework.data.jpa.repository.JpaRepository

interface FiliereRepository : JpaRepository<Filiere, Long> {

    fun existsByNomIgnoreCase(nom: String): Boolean

    fun existsByNomIgnoreCaseAndIdNot(nom: String, id: Long): Boolean
}