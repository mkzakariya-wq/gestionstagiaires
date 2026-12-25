package ma.ofppt.gestionstagiaires.service

import ma.ofppt.gestionstagiaires.entity.Filiere
import ma.ofppt.gestionstagiaires.repository.FiliereRepository
import org.springframework.stereotype.Service

@Service
class FiliereService(
    private val filiereRepository: FiliereRepository
) {
    fun lister(): List<Filiere> {
        return filiereRepository.findAll()
    }
    fun chercherParId(id: Long): Filiere? {
        return filiereRepository.findById(id).orElse(null)
    }
    fun creer(filiere: Filiere): Filiere {
        return filiereRepository.save(filiere)
    }
    fun modifier(id: Long, nouvelleFiliere: Filiere): Filiere? {
        val filiereExistante = chercherParId(id)

        if (filiereExistante != null) {
            filiereExistante.nom = nouvelleFiliere.nom
            filiereExistante.description = nouvelleFiliere.description

            return filiereRepository.save(filiereExistante)
        }
        return null
    }
    fun supprimer(id: Long) {
        filiereRepository.deleteById(id)
    }
}