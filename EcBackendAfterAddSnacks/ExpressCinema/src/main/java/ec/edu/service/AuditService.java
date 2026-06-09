package ec.edu.service;

import ec.edu.model.AuditTrail;
import ec.edu.repository.AuditTrailRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class AuditService {

    private final AuditTrailRepository auditTrailRepository;

    public AuditTrail createAudit(AuditTrail auditTrail) {
        try {
            AuditTrail saved = auditTrailRepository.save(auditTrail);
            log.debug("Audit trail created: {}", saved.getId());
            return saved;
        } catch (Exception e) {
            log.error("Failed to create audit trail: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to create audit trail", e);
        }
    }


    public AuditTrail logUserAction(String userEmail, String action, String description, AuditTrail.AuditStatus status) {
        try {
            AuditTrail auditTrail = new AuditTrail();
            auditTrail.setUserEmail(userEmail);
            auditTrail.setAction(action);
            auditTrail.setDescription(description);
            auditTrail.setStatus(status);
            auditTrail.setCreatedAt(LocalDateTime.now());

            return createAudit(auditTrail);
        } catch (Exception e) {
            log.error("Failed to log user action: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to log user action", e);
        }
    }

    public List<AuditTrail> getAuditsByAction(String action) {
        return auditTrailRepository.findByActionOrderByCreatedAtDesc(action);
    }


    public List<AuditTrail> getAllAudits() {
        return auditTrailRepository.findAll();
    }
}
