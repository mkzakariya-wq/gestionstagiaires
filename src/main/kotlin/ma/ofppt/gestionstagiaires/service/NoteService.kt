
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
        nouvelleNote: Note,
        noteId: Long? = null
    ): Note {

        // Verifier la valeur
        require(nouvelleNote.valeur.isFinite()) {
            "La valeur doit être un nombre valide."
        }

        require(nouvelleNote.valeur >= 0.0) {
            "La note ne peut pas être négative."
        }

        val valeur = BigDecimal.valueOf(nouvelleNote.valeur)
            .stripTrailingZeros()

        require(valeur.scale() <= 2) {
            "La note accepte au maximum deux chiffres après la virgule."
        }

        // Verifier Stagiaire
        val stagiaireId = nouvelleNote.stagiaire?.id
            ?: throw IllegalArgumentException("Stagiaire obligatoire.")

        val stagiaire = stagiaireRepository.findById(stagiaireId)
            .orElseThrow {
                IllegalArgumentException("Stagiaire introuvable.")
            }

        // Verifier Evaluation
        val evaluationId = nouvelleNote.evaluation?.id
            ?: throw IllegalArgumentException("Evaluation obligatoire.")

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

        require(nouvelleNote.valeur <= maximum) {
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

        nouvelleNote.stagiaire = stagiaire
        nouvelleNote.evaluation = evaluation

        return nouvelleNote
    }

    fun creer(note: Note): Note {
        validerEtPreparer(note)
        return noteRepository.save(note)
    }

    fun modifier(id: Long, nouvelleNote: Note): Note? {

        val noteExistante = chercherParId(id)

        if (noteExistante != null) {

            validerEtPreparer(nouvelleNote, id)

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
