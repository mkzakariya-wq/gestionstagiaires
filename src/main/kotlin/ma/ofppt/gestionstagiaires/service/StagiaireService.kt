package ma.ofppt.gestionstagiaires.service

import ma.ofppt.gestionstagiaires.entity.Stagiaire
import ma.ofppt.gestionstagiaires.repository.StagiaireRepository
import ma.ofppt.gestionstagiaires.repository.GroupeRepository
import org.springframework.stereotype.Service
import java.time.LocalDate

@Service
class StagiaireService(
    private val stagiaireRepository: StagiaireRepository,
    private val groupeRepository: GroupeRepository
) {

    fun lister(): List<Stagiaire> {
        return stagiaireRepository.findAll()
    }

    fun chercherParId(id: Long): Stagiaire? {
        return stagiaireRepository.findById(id).orElse(null)
    }

    fun creer(stagiaire: Stagiaire): Stagiaire {

        require(stagiaire.nom.isNotBlank()) {
            "Le nom est obligatoire"
        }

        require(stagiaire.prenom.isNotBlank()) {
            "Le prénom est obligatoire"
        }

        require(stagiaire.email.isNotBlank() &&
                stagiaire.email.matches(Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"))) {
            "Email invalide"
        }

        require(!stagiaireRepository.existsByEmail(stagiaire.email)) {
            "Cet email existe déjà"
        }

        require(stagiaire.telephone.isNotBlank()) {
            "Le téléphone est obligatoire"
        }

        require(stagiaire.dateNaissance.isBefore(LocalDate.now())) {
            "La date de naissance doit être dans le passé"
        }

        val groupeId = stagiaire.groupe?.id

        val groupe = groupeRepository.findById(groupeId ?: 0L).orElse(null)

        require(groupe != null) {
            "Le groupe n'existe pas"
        }

        stagiaire.groupe = groupe

        return stagiaireRepository.save(stagiaire)
    }

    fun modifier(id: Long, nouveauStagiaire: Stagiaire): Stagiaire? {

        val stagiaireExistant = chercherParId(id)

        if (stagiaireExistant != null) {

            require(nouveauStagiaire.nom.isNotBlank()) {
                "Le nom est obligatoire"
            }

            require(nouveauStagiaire.prenom.isNotBlank()) {
                "Le prénom est obligatoire"
            }

            require(nouveauStagiaire.email.isNotBlank() &&
                    nouveauStagiaire.email.matches(Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"))) {
                "Email invalide"
            }

            require(!stagiaireRepository.existsByEmailAndIdNot(nouveauStagiaire.email, id)) {
                "Cet email existe déjà"
            }

            require(nouveauStagiaire.telephone.isNotBlank()) {
                "Le téléphone est obligatoire"
            }

            require(nouveauStagiaire.dateNaissance.isBefore(LocalDate.now())) {
                "La date de naissance doit être dans le passé"
            }

            val groupeId = nouveauStagiaire.groupe?.id

            require(groupeId != null && groupeRepository.existsById(groupeId)) {
                "Le groupe n'existe pas"
            }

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