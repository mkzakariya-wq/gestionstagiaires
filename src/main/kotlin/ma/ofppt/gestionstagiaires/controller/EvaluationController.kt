package ma.ofppt.gestionstagiaires.controller

import ma.ofppt.gestionstagiaires.entity.Evaluation
import ma.ofppt.gestionstagiaires.service.EvaluationService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/evaluations")
class EvaluationController(
    private val evaluationService: EvaluationService
) {

    @GetMapping
    fun lister(): ResponseEntity<List<Evaluation>> {
        return ResponseEntity.ok(evaluationService.lister())
    }

    @GetMapping("/{id}")
    fun chercherParId(@PathVariable id: Long): ResponseEntity<Evaluation> {
        val evaluation = evaluationService.chercherParId(id)

        return if (evaluation != null) {
            ResponseEntity.ok(evaluation)
        } else {
            ResponseEntity.notFound().build()
        }
    }

    @PostMapping
    fun creer(@RequestBody evaluation: Evaluation): ResponseEntity<Evaluation> {
        val nouvelleEvaluation = evaluationService.creer(evaluation)

        return ResponseEntity.status(HttpStatus.CREATED).body(nouvelleEvaluation)
    }

    @PutMapping("/{id}")
    fun modifier(
        @PathVariable id: Long,
        @RequestBody evaluation: Evaluation
    ): ResponseEntity<Evaluation> {

        val evaluationModifiee = evaluationService.modifier(id, evaluation)

        return if (evaluationModifiee != null) {
            ResponseEntity.ok(evaluationModifiee)
        } else {
            ResponseEntity.notFound().build()
        }
    }

    @DeleteMapping("/{id}")
    fun supprimer(@PathVariable id: Long): ResponseEntity<Void> {
        val evaluation = evaluationService.chercherParId(id)

        return if (evaluation != null) {
            evaluationService.supprimer(id)
            ResponseEntity.noContent().build()
        } else {
            ResponseEntity.notFound().build()
        }
    }
}
