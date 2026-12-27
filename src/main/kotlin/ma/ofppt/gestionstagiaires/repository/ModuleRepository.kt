package ma.ofppt.gestionstagiaires.repository

import ma.ofppt.gestionstagiaires.entity.Module
import org.springframework.data.jpa.repository.JpaRepository

interface ModuleRepository : JpaRepository<Module, Long> {

    fun existsByFiliere_Id(filiereId: Long): Boolean
}
