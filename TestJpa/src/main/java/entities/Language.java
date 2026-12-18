package entities;

import jakarta.persistence.*;
import java.sql.Timestamp;

@Entity
@Table(name = "language", catalog = "stock")
public class Language {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "language_id")
    private Short languageId;
    @Column(name = "name", nullable = false, length = 20)
    private String name;
    @Column(name = "last_update", nullable = false, insertable = false, updatable = false)
    private Timestamp lastUpdate;

    public Short getLanguageId() { return languageId; }
    public void setLanguageId(Short languageId) { this.languageId = languageId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Timestamp getLastUpdate() { return lastUpdate; }
}
