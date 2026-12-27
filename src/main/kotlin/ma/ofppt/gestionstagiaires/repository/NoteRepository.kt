
package ma.ofppt.gestionstagiaires.repository

import ma.ofppt.gestionstagiaires.entity.Note
import org.springframework.data.jpa.repository.JpaRepository

interface NoteRepository : JpaRepository<Note, Long> {

    fun existsByStagiaire_IdAndEvaluation_Id(
        stagiaireId: Long,
        evaluationId: Long
    ): Boolean

    fun existsByStagiaire_IdAndEvaluation_IdAndIdNot(
        stagiaireId: Long,
        evaluationId: Long,
        noteId: Long
    ): Boolean
}
