package ma.ofppt.gestionstagiaires.service

import ma.ofppt.gestionstagiaires.entity.Module
import ma.ofppt.gestionstagiaires.repository.ModuleRepository
import org.springframework.stereotype.Service

@Service
class ModuleService(
    private val moduleRepository: ModuleRepository
) {
    fun lister(): List<Module> {
        return moduleRepository.findAll()
    }
    fun chercherParId(id: Long): Module? {
        return moduleRepository.findById(id).orElse(null)
    }
    fun creer(module: Module): Module {
        return moduleRepository.save(module)
    }
    fun modifier(id: Long, nouveauModule: Module): Module? {
        val moduleExistant = chercherParId(id)

        if (moduleExistant != null) {
            moduleExistant.nom = nouveauModule.nom
            moduleExistant.coefficient = nouveauModule.coefficient
            moduleExistant.volumeHoraire = nouveauModule.volumeHoraire
            moduleExistant.filiere = nouveauModule.filiere

            return moduleRepository.save(moduleExistant)
        }
        return null
    }
    fun supprimer(id: Long) {
        moduleRepository.deleteById(id)
    }
}