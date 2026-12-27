package ma.ofppt.gestionstagiaires.repository

import ma.ofppt.gestionstagiaires.entity.Stagiaire
import org.springframework.data.jpa.repository.JpaRepository

interface StagiaireRepository : JpaRepository<Stagiaire, Long> {

    fun existsByGroupe_Id(groupeId: Long): Boolean

    fun existsByEmail(email: String): Boolean

    fun existsByEmailAndIdNot(email: String, id: Long): Boolean
}