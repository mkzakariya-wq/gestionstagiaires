
package ma.ofppt.gestionstagiaires.service

import ma.ofppt.gestionstagiaires.entity.Module
import ma.ofppt.gestionstagiaires.repository.ModuleRepository
import ma.ofppt.gestionstagiaires.repository.FiliereRepository
import org.springframework.stereotype.Service

@Service
class ModuleService(
    private val moduleRepository: ModuleRepository,
    private val filiereRepository: FiliereRepository
) {

    fun lister(): List<Module> {
        return moduleRepository.findAll()
    }

    fun chercherParId(id: Long): Module? {
        return moduleRepository.findById(id).orElse(null)
    }

    fun creer(module: Module): Module {

        // Validation du nom
        if (module.nom.isBlank()) {
            throw IllegalArgumentException("Le nom du module est obligatoire")
        }

        // Validation du coefficient
        if (!module.coefficient.isFinite() || module.coefficient !in 1.0..3.0) {
            throw IllegalArgumentException("Le coefficient doit être entre 1 et 3")
        }

        // Validation du volume horaire
        if (module.volumeHoraire <= 0) {
            throw IllegalArgumentException("Le volume horaire doit être supérieur à 0")
        }

        // Vérifier l'existence de la filière
        val filiereId = module.filiere?.id
            ?: throw IllegalArgumentException("La filière est obligatoire")

        if (!filiereRepository.existsById(filiereId)) {
            throw IllegalArgumentException("La filière n'existe pas")
        }

        // Vérifier les doublons
        val existe = moduleRepository.findAll().any {
            it.nom.trim().equals(module.nom.trim(), ignoreCase = true) &&
                    it.filiere?.id == filiereId
        }

        if (existe) {
            throw IllegalArgumentException(
                "Ce module existe déjà dans cette filière"
            )
        }

        module.nom = module.nom.trim()

        return moduleRepository.save(module)
    }

    fun modifier(id: Long, nouveauModule: Module): Module? {

        val moduleExistant = chercherParId(id)

        if (moduleExistant != null) {

            // Validation du nom
            if (nouveauModule.nom.isBlank()) {
                throw IllegalArgumentException("Le nom du module est obligatoire")
            }

            // Validation du coefficient
            if (!nouveauModule.coefficient.isFinite() ||
                nouveauModule.coefficient !in 1.0..3.0
            ) {
                throw IllegalArgumentException("Le coefficient doit être entre 1 et 3")
            }

            // Validation du volume horaire
            if (nouveauModule.volumeHoraire <= 0) {
                throw IllegalArgumentException("Le volume horaire doit être supérieur à 0")
            }

            // Vérifier l'existence de la filière
            val filiereId = nouveauModule.filiere?.id
                ?: throw IllegalArgumentException("La filière est obligatoire")

            if (!filiereRepository.existsById(filiereId)) {
                throw IllegalArgumentException("La filière n'existe pas")
            }

            // Vérifier les doublons en excluant le module actuel
            val existe = moduleRepository.findAll().any {
                it.id != id &&
                        it.nom.trim().equals(nouveauModule.nom.trim(), ignoreCase = true) &&
                        it.filiere?.id == filiereId
            }

            if (existe) {
                throw IllegalArgumentException(
                    "Ce module existe déjà dans cette filière"
                )
            }

            moduleExistant.nom = nouveauModule.nom.trim()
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
