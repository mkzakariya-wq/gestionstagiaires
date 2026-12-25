package ma.ofppt.gestionstagiaires.repository

import ma.ofppt.gestionstagiaires.entity.Evaluation
import org.springframework.data.jpa.repository.JpaRepository

interface EvaluationRepository : JpaRepository<Evaluation, Long>