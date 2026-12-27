
package ma.ofppt.gestionstagiaires.service

import ma.ofppt.gestionstagiaires.entity.Evaluation
import ma.ofppt.gestionstagiaires.repository.EvaluationRepository
import org.springframework.stereotype.Service

@Service
class EvaluationService(
    private val evaluationRepository: EvaluationRepository
) {
    private val typesAutorises = setOf("CC1", "CC2", "EFM")

    fun lister(): List<Evaluation> {
        return evaluationRepository.findAll()
    }

    fun chercherParId(id: Long): Evaluation? {
        return evaluationRepository.findById(id).orElse(null)
    }

    private fun valider(evaluation: Evaluation) {
        require(evaluation.type in typesAutorises) {
            "Type invalide. Les types autorisés sont CC1, CC2 et EFM."
        }

        require(evaluation.module != null) {
            "Une évaluation doit appartenir à un module."
        }
    }

    fun creer(evaluation: Evaluation): Evaluation {
        valider(evaluation)
        return evaluationRepository.save(evaluation)
    }

    fun modifier(id: Long, nouvelleEvaluation: Evaluation): Evaluation? {
        val evaluationExistante = chercherParId(id)

        if (evaluationExistante != null) {
            valider(nouvelleEvaluation)

            evaluationExistante.type = nouvelleEvaluation.type
            evaluationExistante.date = nouvelleEvaluation.date
            evaluationExistante.module = nouvelleEvaluation.module

            return evaluationRepository.save(evaluationExistante)
        }

        return null
    }

    fun supprimer(id: Long) {
        evaluationRepository.deleteById(id)
    }
}
