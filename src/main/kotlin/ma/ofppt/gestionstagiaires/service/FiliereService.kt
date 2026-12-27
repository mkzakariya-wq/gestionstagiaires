
package ma.ofppt.gestionstagiaires.service

import ma.ofppt.gestionstagiaires.entity.Filiere
import ma.ofppt.gestionstagiaires.repository.FiliereRepository
import ma.ofppt.gestionstagiaires.repository.GroupeRepository
import ma.ofppt.gestionstagiaires.repository.ModuleRepository
import org.springframework.stereotype.Service

@Service
class FiliereService(
    private val filiereRepository: FiliereRepository,
    private val groupeRepository: GroupeRepository,
    private val moduleRepository: ModuleRepository
) {

    fun lister(): List<Filiere> {
        return filiereRepository.findAll()
    }

    fun chercherParId(id: Long): Filiere? {
        return filiereRepository.findById(id).orElse(null)
    }

    fun creer(filiere: Filiere): Filiere {

        val nom = filiere.nom.trim()

        require(nom.length in 3..100) {
            "Le nom doit contenir entre 3 et 100 caractères"
        }

        require(!filiereRepository.existsByNomIgnoreCase(nom)) {
            "Cette filière existe déjà"
        }

        val description = filiere.description.trim()

        filiere.nom = nom
        filiere.description = description

        return filiereRepository.save(filiere)
    }

    fun modifier(id: Long, nouvelleFiliere: Filiere): Filiere? {

        val filiereExistante = chercherParId(id)

        if (filiereExistante != null) {

            val nom = nouvelleFiliere.nom.trim()

            require(nom.length in 3..100) {
                "Le nom doit contenir entre 3 et 100 caractères"
            }

            require(
                !filiereRepository.existsByNomIgnoreCaseAndIdNot(nom, id)
            ) {
                "Cette filière existe déjà"
            }

            val description = nouvelleFiliere.description.trim()

            filiereExistante.nom = nom
            filiereExistante.description = description

            return filiereRepository.save(filiereExistante)
        }

        return null
    }

    fun supprimer(id: Long) {

        require(!groupeRepository.existsByFiliere_Id(id)) {
            "Impossible de supprimer : cette filière contient des groupes"
        }

        require(!moduleRepository.existsByFiliere_Id(id)) {
            "Impossible de supprimer : cette filière contient des modules"
        }

        filiereRepository.deleteById(id)
    }
}
