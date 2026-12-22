package com.example.fitness.repository;

import com.example.fitness.entity.ClassSession;
import org.springframework.data.jpa.repository.*;
import jakarta.persistence.LockModeType;
import java.util.Optional;

public interface ClassSessionRepository extends JpaRepository<ClassSession, Long> {
    boolean existsByClassId(Long classId);

    /** Блокировка строки: два запроса не займут одно последнее место. */
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select s from ClassSession s where s.id = :id")
    Optional<ClassSession> findForUpdate(Long id);

    /** Только дата, без загрузки сущности: иначе после блокировки остались бы старые данные. */
    @Query("select s.date from ClassSession s where s.id = :id")
    Optional<java.time.LocalDate> findDateById(Long id);
}
