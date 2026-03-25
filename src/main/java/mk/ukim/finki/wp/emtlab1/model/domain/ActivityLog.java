package mk.ukim.finki.wp.emtlab1.model.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Getter
@NoArgsConstructor
@Table(name = "activity_log")
public class ActivityLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String bookName;

    private LocalDateTime eventTime;

    private String eventType;

    public ActivityLog(String bookName, String eventType) {
        this.bookName = bookName;
        this.eventTime = LocalDateTime.now();
        this.eventType = eventType;
    }
}