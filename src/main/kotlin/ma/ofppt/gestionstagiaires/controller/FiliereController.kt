package ma.ofppt.gestionstagiaires.controller

import ma.ofppt.gestionstagiaires.entity.Filiere
import ma.ofppt.gestionstagiaires.service.FiliereService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/filieres")
class FiliereController(
    private val filiereService: FiliereService
) {

    @GetMapping
    fun lister(): ResponseEntity<List<Filiere>> {
        return ResponseEntity.ok(filiereService.lister())
    }

    @GetMapping("/{id}")
    fun chercherParId(@PathVariable id: Long): ResponseEntity<Filiere> {
        val filiere = filiereService.chercherParId(id)

        return if (filiere != null) {
            ResponseEntity.ok(filiere)
        } else {
            ResponseEntity.notFound().build()
        }
    }

    @PostMapping
    fun creer(@RequestBody filiere: Filiere): ResponseEntity<Filiere> {
        val nouvelleFiliere = filiereService.creer(filiere)

        return ResponseEntity.status(HttpStatus.CREATED).body(nouvelleFiliere)
    }

    @PutMapping("/{id}")
    fun modifier(
        @PathVariable id: Long,
        @RequestBody filiere: Filiere
    ): ResponseEntity<Filiere> {
        val filiereModifiee = filiereService.modifier(id, filiere)

        return if (filiereModifiee != null) {
            ResponseEntity.ok(filiereModifiee)
        } else {
            ResponseEntity.notFound().build()
        }
    }

    @DeleteMapping("/{id}")
    fun supprimer(@PathVariable id: Long): ResponseEntity<Void> {
        val filiere = filiereService.chercherParId(id)

        return if (filiere != null) {
            filiereService.supprimer(id)
            ResponseEntity.noContent().build()
        } else {
            ResponseEntity.notFound().build()
        }
    }
}