
package ma.ofppt.gestionstagiaires.service

import ma.ofppt.gestionstagiaires.entity.Groupe
import ma.ofppt.gestionstagiaires.repository.GroupeRepository
import ma.ofppt.gestionstagiaires.repository.FiliereRepository
import ma.ofppt.gestionstagiaires.repository.StagiaireRepository
import org.springframework.stereotype.Service

@Service
class GroupeService(
    private val groupeRepository: GroupeRepository,
    private val filiereRepository: FiliereRepository,
    private val stagiaireRepository: StagiaireRepository
) {

    fun lister(): List<Groupe> {
        return groupeRepository.findAll()
    }

    fun chercherParId(id: Long): Groupe? {
        return groupeRepository.findById(id).orElse(null)
    }

    fun creer(groupe: Groupe): Groupe {

        // Validation du nom
        if (groupe.nom.isBlank()) {
            throw IllegalArgumentException("Le nom du groupe est obligatoire")
        }

        // Validation de l'année de formation
        if (groupe.anneeFormation.isBlank()) {
            throw IllegalArgumentException("L'année de formation est obligatoire")
        }

        // Vérifier l'existence de la filière
        val filiereId = groupe.filiere?.id
            ?: throw IllegalArgumentException("La filière est obligatoire")

        if (!filiereRepository.existsById(filiereId)) {
            throw IllegalArgumentException("La filière n'existe pas")
        }

        // Vérifier les doublons
        val existe = groupeRepository.findAll().any {
            it.nom.trim().equals(groupe.nom.trim(), ignoreCase = true) &&
                    it.anneeFormation.trim() == groupe.anneeFormation.trim() &&
                    it.filiere?.id == filiereId
        }

        if (existe) {
            throw IllegalArgumentException(
                "Ce groupe existe déjà dans cette filière pour cette année"
            )
        }

        return groupeRepository.save(groupe)
    }

    fun modifier(id: Long, nouveauGroupe: Groupe): Groupe? {

        val groupeExistant = chercherParId(id)

        if (groupeExistant != null) {

            // Validation du nom
            if (nouveauGroupe.nom.isBlank()) {
                throw IllegalArgumentException("Le nom du groupe est obligatoire")
            }

            // Validation de l'année
            if (nouveauGroupe.anneeFormation.isBlank()) {
                throw IllegalArgumentException("L'année de formation est obligatoire")
            }

            // Vérifier l'existence de la filière
            val filiereId = nouveauGroupe.filiere?.id
                ?: throw IllegalArgumentException("La filière est obligatoire")

            if (!filiereRepository.existsById(filiereId)) {
                throw IllegalArgumentException("La filière n'existe pas")
            }

            // Vérifier les doublons en excluant le groupe actuel
            val existe = groupeRepository.findAll().any {
                it.id != id &&
                        it.nom.trim().equals(nouveauGroupe.nom.trim(), ignoreCase = true) &&
                        it.anneeFormation.trim() == nouveauGroupe.anneeFormation.trim() &&
                        it.filiere?.id == filiereId
            }

            if (existe) {
                throw IllegalArgumentException(
                    "Ce groupe existe déjà dans cette filière pour cette année"
                )
            }

            groupeExistant.nom = nouveauGroupe.nom.trim()
            groupeExistant.anneeFormation = nouveauGroupe.anneeFormation.trim()
            groupeExistant.filiere = nouveauGroupe.filiere

            return groupeRepository.save(groupeExistant)
        }

        return null
    }

    fun supprimer(id: Long) {

        if (stagiaireRepository.existsByGroupe_Id(id)) {
            throw IllegalArgumentException(
                "Impossible de supprimer ce groupe car il contient des stagiaires"
            )
        }

        groupeRepository.deleteById(id)
    }
}
