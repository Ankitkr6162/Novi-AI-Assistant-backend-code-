package ai.report.chatbot.ai.report.chatbot.repository;

import ai.report.chatbot.ai.report.chatbot.entity.EmployeeDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EmployeeDetailsRepository extends JpaRepository<EmployeeDetails, Long> {
    Optional<EmployeeDetails> findByUsernameIgnoreCase(String username);
}
