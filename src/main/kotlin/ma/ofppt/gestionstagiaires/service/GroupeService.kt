package ma.ofppt.gestionstagiaires.service

import ma.ofppt.gestionstagiaires.entity.Groupe
import ma.ofppt.gestionstagiaires.repository.GroupeRepository
import org.springframework.stereotype.Service

@Service
class GroupeService(
    private val groupeRepository: GroupeRepository
) {
    fun lister(): List<Groupe> {
        return groupeRepository.findAll()
    }
    fun chercherParId(id: Long): Groupe? {
        return groupeRepository.findById(id).orElse(null)
    }
    fun creer(groupe: Groupe): Groupe {
        return groupeRepository.save(groupe)
    }
    fun modifier(id: Long, nouveauGroupe: Groupe): Groupe? {
        val groupeExistant = chercherParId(id)

        if (groupeExistant != null) {
            groupeExistant.nom = nouveauGroupe.nom
            groupeExistant.anneeFormation = nouveauGroupe.anneeFormation
            groupeExistant.filiere = nouveauGroupe.filiere

            return groupeRepository.save(groupeExistant)
        }
        return null
    }
    fun supprimer(id: Long) {
        groupeRepository.deleteById(id)
    }
}