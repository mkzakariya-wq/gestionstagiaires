
package ma.ofppt.gestionstagiaires.controller

import ma.ofppt.gestionstagiaires.service.NoteService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

data class RelationId(
    val id: Long
)

data class NoteRequest(
    val valeur: Double,
    val stagiaire: RelationId,
    val evaluation: RelationId
)

@RestController
@RequestMapping("/api/notes")
class NoteController(
    private val noteService: NoteService
) {

    @GetMapping
    fun lister() =
        ResponseEntity.ok(noteService.lister())

    @GetMapping("/{id}")
    fun chercherParId(@PathVariable id: Long) =
        noteService.chercherParId(id)?.let {
            ResponseEntity.ok(it)
        } ?: ResponseEntity.notFound().build()

    @PostMapping
    fun creer(@RequestBody request: NoteRequest) =

        ResponseEntity.status(HttpStatus.CREATED)
            .body(
                noteService.creer(
                    request.valeur,
                    request.stagiaire.id,
                    request.evaluation.id
                )
            )

    @PutMapping("/{id}")
    fun modifier(
        @PathVariable id: Long,
        @RequestBody request: NoteRequest
    ) =
        noteService.modifier(
            id,
            request.valeur,
            request.stagiaire.id,
            request.evaluation.id
        )?.let {
            ResponseEntity.ok(it)
        } ?: ResponseEntity.notFound().build()

    @DeleteMapping("/{id}")
    fun supprimer(@PathVariable id: Long): ResponseEntity<Void> {

        val note = noteService.chercherParId(id)

        return if (note != null) {
            noteService.supprimer(id)
            ResponseEntity.noContent().build()
        } else {
            ResponseEntity.notFound().build()
        }
    }
}
