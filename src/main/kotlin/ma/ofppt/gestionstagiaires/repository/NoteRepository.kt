package ma.ofppt.gestionstagiaires.repository

import ma.ofppt.gestionstagiaires.entity.Note
import org.springframework.data.jpa.repository.JpaRepository

interface NoteRepository : JpaRepository<Note, Long>
