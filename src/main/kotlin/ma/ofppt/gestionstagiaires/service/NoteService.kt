package ma.ofppt.gestionstagiaires.service

import ma.ofppt.gestionstagiaires.entity.Note
import ma.ofppt.gestionstagiaires.repository.NoteRepository
import org.springframework.stereotype.Service

@Service
class NoteService(
    private val noteRepository: NoteRepository
) {
    fun lister(): List<Note> {
        return noteRepository.findAll()
    }
    fun chercherParId(id: Long): Note? {
        return noteRepository.findById(id).orElse(null)
    }
    fun creer(note: Note): Note {
        return noteRepository.save(note)
    }
    fun modifier(id: Long, nouvelleNote: Note): Note? {
        val noteExistante = chercherParId(id)

        if (noteExistante != null) {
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