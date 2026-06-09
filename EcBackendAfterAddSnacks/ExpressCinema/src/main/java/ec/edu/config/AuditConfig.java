package ec.edu.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;

@Configuration
@EnableJpaAuditing
@EnableScheduling
public class AuditConfig {

    // Scheduled cleanup of old audit records
    @Scheduled(cron = "${audit.cleanup.cron:0 0 2 * * ?}") // Default: 2 AM daily
    public void cleanupOldAuditRecords() {
        // This will be implemented in AuditService
        // The actual cleanup logic will be called from AuditService
    }
}
