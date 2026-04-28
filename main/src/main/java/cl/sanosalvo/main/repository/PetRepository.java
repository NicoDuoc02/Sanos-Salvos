package cl.sanosalvo.main.repository;

import cl.sanosalvo.main.model.Pet;
import cl.sanosalvo.main.model.PetStatus;
import cl.sanosalvo.main.model.ReportStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PetRepository extends JpaRepository<Pet, Long> {
    List<Pet> findByStatus(PetStatus status);
    List<Pet> findByStatusAndReportStatus(PetStatus status, ReportStatus reportStatus);
    List<Pet> findByUserId(Long userId);
    List<Pet> findByUserIdAndReportStatus(Long userId, ReportStatus reportStatus);
    List<Pet> findAllByReportStatus(ReportStatus reportStatus);
}
