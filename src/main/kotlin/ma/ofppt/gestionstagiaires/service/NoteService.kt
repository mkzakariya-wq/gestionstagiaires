
package ma.ofppt.gestionstagiaires.service

import ma.ofppt.gestionstagiaires.entity.Note
import ma.ofppt.gestionstagiaires.repository.NoteRepository
import ma.ofppt.gestionstagiaires.repository.StagiaireRepository
import ma.ofppt.gestionstagiaires.repository.EvaluationRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.math.BigDecimal

@Service
@Transactional
class NoteService(
    private val noteRepository: NoteRepository,
    private val stagiaireRepository: StagiaireRepository,
    private val evaluationRepository: EvaluationRepository
) {

    fun lister(): List<Note> {
        return noteRepository.findAll()
    }

    fun chercherParId(id: Long): Note? {
        return noteRepository.findById(id).orElse(null)
    }

    private fun validerEtPreparer(
        valeur: Double,
        stagiaireId: Long,
        evaluationId: Long,
        noteId: Long? = null
    ): Note {

        // Vérifier la valeur
        require(valeur.isFinite()) {
            "La valeur doit être un nombre valide."
        }

        require(valeur >= 0.0) {
            "La note ne peut pas être négative."
        }

        val valeurDecimal = BigDecimal.valueOf(valeur)
            .stripTrailingZeros()

        require(valeurDecimal.scale() <= 2) {
            "La note accepte au maximum deux chiffres après la virgule."
        }

        // Vérifier Stagiaire
        val stagiaire = stagiaireRepository.findById(stagiaireId)
            .orElseThrow {
                IllegalArgumentException("Stagiaire introuvable.")
            }

        // Vérifier Evaluation
        val evaluation = evaluationRepository.findById(evaluationId)
            .orElseThrow {
                IllegalArgumentException("Evaluation introuvable.")
            }

        // Vérifier le type et le maximum
        val maximum = when (evaluation.type) {
            "CC1", "CC2" -> 20.0
            "EFM" -> 40.0
            else -> throw IllegalArgumentException(
                "Type d'évaluation invalide."
            )
        }

        require(valeur <= maximum) {
            "La note ne peut pas dépasser $maximum."
        }

        // Vérifier la filière
        val filiereStagiaire = stagiaire.groupe?.filiere?.id
            ?: throw IllegalArgumentException(
                "La filière du stagiaire est introuvable."
            )

        val filiereModule = evaluation.module?.filiere?.id
            ?: throw IllegalArgumentException(
                "La filière du module est introuvable."
            )

        require(filiereStagiaire == filiereModule) {
            "Le stagiaire ne peut pas recevoir une note dans un module d'une autre filière."
        }

        // Vérifier les doublons
        val existeDeja = if (noteId == null) {
            noteRepository.existsByStagiaire_IdAndEvaluation_Id(
                stagiaireId,
                evaluationId
            )
        } else {
            noteRepository.existsByStagiaire_IdAndEvaluation_IdAndIdNot(
                stagiaireId,
                evaluationId,
                noteId
            )
        }

        require(!existeDeja) {
            "Ce stagiaire possède déjà une note pour cette évaluation."
        }

        // Préparer la Note
        return Note(
            valeur = valeur,
            stagiaire = stagiaire,
            evaluation = evaluation
        )
    }

    fun creer(
        valeur: Double,
        stagiaireId: Long,
        evaluationId: Long
    ): Note {

        val nouvelleNote = validerEtPreparer(
            valeur,
            stagiaireId,
            evaluationId
        )

        return noteRepository.save(nouvelleNote)
    }

    fun modifier(
        id: Long,
        valeur: Double,
        stagiaireId: Long,
        evaluationId: Long
    ): Note? {

        val noteExistante = chercherParId(id)

        if (noteExistante != null) {

            val nouvelleNote = validerEtPreparer(
                valeur,
                stagiaireId,
                evaluationId,
                id
            )

            noteExistante.valeur = nouvelleNote.valeur
            noteExistante.stagiaire = nouvelleNote.stagiaire
            noteExistante.evaluation = nouvelleNote.evaluation

            return noteRepository.save(noteExistante)
        }

        return null
    }

    fun supprimer(id: Long) {
        noteRepository.deleteById(id)
    }
}
