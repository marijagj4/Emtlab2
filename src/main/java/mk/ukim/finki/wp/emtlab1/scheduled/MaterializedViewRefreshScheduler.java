package mk.ukim.finki.wp.emtlab1.scheduled;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Component
public class MaterializedViewRefreshScheduler {

    @PersistenceContext
    private EntityManager entityManager;

    @Scheduled(fixedRateString = "${app.scheduler.refresh-interval}")
    @Transactional
    public void refreshMaterializedView() {
        log.info("Starting refresh of mv_book_category_stats...");
        entityManager.createNativeQuery(
                "REFRESH MATERIALIZED VIEW mv_book_category_stats"
        ).executeUpdate();
        log.info("Finished refresh of mv_book_category_stats.");
    }
}