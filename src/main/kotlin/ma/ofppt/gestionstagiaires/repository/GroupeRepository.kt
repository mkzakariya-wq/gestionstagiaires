package ma.ofppt.gestionstagiaires.repository

import ma.ofppt.gestionstagiaires.entity.Groupe
import org.springframework.data.jpa.repository.JpaRepository

interface GroupeRepository : JpaRepository<Groupe, Long> {

    fun existsByFiliere_Id(filiereId: Long): Boolean
}