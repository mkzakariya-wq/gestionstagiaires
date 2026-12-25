package ma.ofppt.gestionstagiaires.controller

import ma.ofppt.gestionstagiaires.entity.Module
import ma.ofppt.gestionstagiaires.service.ModuleService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/modules")
class ModuleController(
    private val moduleService: ModuleService
) {

    @GetMapping
    fun lister(): ResponseEntity<List<Module>> {
        return ResponseEntity.ok(moduleService.lister())
    }

    @GetMapping("/{id}")
    fun chercherParId(@PathVariable id: Long): ResponseEntity<Module> {
        val module = moduleService.chercherParId(id)

        return if (module != null) {
            ResponseEntity.ok(module)
        } else {
            ResponseEntity.notFound().build()
        }
    }

    @PostMapping
    fun creer(@RequestBody module: Module): ResponseEntity<Module> {
        val nouveauModule = moduleService.creer(module)

        return ResponseEntity.status(HttpStatus.CREATED).body(nouveauModule)
    }

    @PutMapping("/{id}")
    fun modifier(
        @PathVariable id: Long,
        @RequestBody module: Module
    ): ResponseEntity<Module> {

        val moduleModifie = moduleService.modifier(id, module)

        return if (moduleModifie != null) {
            ResponseEntity.ok(moduleModifie)
        } else {
            ResponseEntity.notFound().build()
        }
    }

    @DeleteMapping("/{id}")
    fun supprimer(@PathVariable id: Long): ResponseEntity<Void> {
        val module = moduleService.chercherParId(id)

        return if (module != null) {
            moduleService.supprimer(id)
            ResponseEntity.noContent().build()
        } else {
            ResponseEntity.notFound().build()
        }
    }
}
