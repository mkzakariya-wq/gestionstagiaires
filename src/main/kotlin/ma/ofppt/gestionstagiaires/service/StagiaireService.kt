
package ma.ofppt.gestionstagiaires.service

import ma.ofppt.gestionstagiaires.entity.Stagiaire
import ma.ofppt.gestionstagiaires.repository.StagiaireRepository
import org.springframework.stereotype.Service

@Service
class StagiaireService(
    private val stagiaireRepository: StagiaireRepository
) {

    fun lister(): List<Stagiaire> {
        return stagiaireRepository.findAll()
    }

    fun chercherParId(id: Long): Stagiaire? {
        return stagiaireRepository.findById(id).orElse(null)
    }

    fun creer(stagiaire: Stagiaire): Stagiaire {
        return stagiaireRepository.save(stagiaire)
    }

    fun modifier(id: Long, nouveauStagiaire: Stagiaire): Stagiaire? {
        val stagiaireExistant = chercherParId(id)

        if (stagiaireExistant != null) {
            stagiaireExistant.nom = nouveauStagiaire.nom
            stagiaireExistant.prenom = nouveauStagiaire.prenom
            stagiaireExistant.email = nouveauStagiaire.email
            stagiaireExistant.telephone = nouveauStagiaire.telephone
            stagiaireExistant.dateNaissance = nouveauStagiaire.dateNaissance
            stagiaireExistant.groupe = nouveauStagiaire.groupe

            return stagiaireRepository.save(stagiaireExistant)
        }

        return null
    }

    fun supprimer(id: Long) {
        stagiaireRepository.deleteById(id)
    }
}
