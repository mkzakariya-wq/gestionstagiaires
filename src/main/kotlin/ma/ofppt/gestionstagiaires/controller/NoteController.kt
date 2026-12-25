package ma.ofppt.gestionstagiaires.controller

import ma.ofppt.gestionstagiaires.entity.Note
import ma.ofppt.gestionstagiaires.service.NoteService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/notes")
class NoteController(
    private val noteService: NoteService
) {

    @GetMapping
    fun lister(): ResponseEntity<List<Note>> =
        ResponseEntity.ok(noteService.lister())

    @GetMapping("/{id}")
    fun chercherParId(@PathVariable id: Long): ResponseEntity<Note> {
        val note = noteService.chercherParId(id)

        return if (note != null)
            ResponseEntity.ok(note)
        else
            ResponseEntity.notFound().build()
    }

    @PostMapping
    fun creer(@RequestBody note: Note): ResponseEntity<Note> {
        val nouvelleNote = noteService.creer(note)

        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(nouvelleNote)
    }

    @PutMapping("/{id}")
    fun modifier(
        @PathVariable id: Long,
        @RequestBody note: Note
    ): ResponseEntity<Note> {

        val noteModifiee = noteService.modifier(id, note)

        return if (noteModifiee != null)
            ResponseEntity.ok(noteModifiee)
        else
            ResponseEntity.notFound().build()
    }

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