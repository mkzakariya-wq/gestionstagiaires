package ma.ofppt.gestionstagiaires.controller

import ma.ofppt.gestionstagiaires.entity.Stagiaire
import ma.ofppt.gestionstagiaires.service.StagiaireService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/stagiaires")
class StagiaireController(
    private val stagiaireService: StagiaireService
) {

    @GetMapping
    fun lister(): ResponseEntity<List<Stagiaire>> {
        return ResponseEntity.ok(stagiaireService.lister())
    }

    @GetMapping("/{id}")
    fun chercherParId(@PathVariable id: Long): ResponseEntity<Stagiaire> {
        val stagiaire = stagiaireService.chercherParId(id)

        return if (stagiaire != null) {
            ResponseEntity.ok(stagiaire)
        } else {
            ResponseEntity.notFound().build()
        }
    }

    @PostMapping
    fun creer(@RequestBody stagiaire: Stagiaire): ResponseEntity<Stagiaire> {
        val nouveauStagiaire = stagiaireService.creer(stagiaire)

        return ResponseEntity.status(HttpStatus.CREATED).body(nouveauStagiaire)
    }

    @PutMapping("/{id}")
    fun modifier(
        @PathVariable id: Long,
        @RequestBody stagiaire: Stagiaire
    ): ResponseEntity<Stagiaire> {

        val stagiaireModifie = stagiaireService.modifier(id, stagiaire)

        return if (stagiaireModifie != null) {
            ResponseEntity.ok(stagiaireModifie)
        } else {
            ResponseEntity.notFound().build()
        }
    }

    @DeleteMapping("/{id}")
    fun supprimer(@PathVariable id: Long): ResponseEntity<Void> {
        val stagiaire = stagiaireService.chercherParId(id)

        return if (stagiaire != null) {
            stagiaireService.supprimer(id)
            ResponseEntity.noContent().build()
        } else {
            ResponseEntity.notFound().build()
        }
    }
}
