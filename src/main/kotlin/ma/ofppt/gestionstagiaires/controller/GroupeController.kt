package ma.ofppt.gestionstagiaires.controller

import ma.ofppt.gestionstagiaires.entity.Groupe
import ma.ofppt.gestionstagiaires.service.GroupeService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/groupes")
class GroupeController(
    private val groupeService: GroupeService
) {

    @GetMapping
    fun lister(): ResponseEntity<List<Groupe>> {
        return ResponseEntity.ok(groupeService.lister())
    }

    @GetMapping("/{id}")
    fun chercherParId(@PathVariable id: Long): ResponseEntity<Groupe> {
        val groupe = groupeService.chercherParId(id)

        return if (groupe != null) {
            ResponseEntity.ok(groupe)
        } else {
            ResponseEntity.notFound().build()
        }
    }

    @PostMapping
    fun creer(@RequestBody groupe: Groupe): ResponseEntity<Groupe> {
        val nouveauGroupe = groupeService.creer(groupe)

        return ResponseEntity.status(HttpStatus.CREATED).body(nouveauGroupe)
    }

    @PutMapping("/{id}")
    fun modifier(
        @PathVariable id: Long,
        @RequestBody groupe: Groupe
    ): ResponseEntity<Groupe> {

        val groupeModifie = groupeService.modifier(id, groupe)

        return if (groupeModifie != null) {
            ResponseEntity.ok(groupeModifie)
        } else {
            ResponseEntity.notFound().build()
        }
    }

    @DeleteMapping("/{id}")
    fun supprimer(@PathVariable id: Long): ResponseEntity<Void> {
        val groupe = groupeService.chercherParId(id)

        return if (groupe != null) {
            groupeService.supprimer(id)
            ResponseEntity.noContent().build()
        } else {
            ResponseEntity.notFound().build()
        }
    }
}
